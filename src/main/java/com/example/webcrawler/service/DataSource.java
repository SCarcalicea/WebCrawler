package com.example.webcrawler.service;

import com.example.webcrawler.export.ExportToExcel;
import com.example.webcrawler.search.engine.Util;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.file.UploadedFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
@ManagedBean
@ViewScoped
public class DataSource {
    @Autowired
    private DataService dataService;
    private List<BasicProductDataModel> dataModel;

    private String text;

    private String fullPath;

    private List<String> providers;

    private String[] selectedProviders;

    private UploadedFile file;

    @PostConstruct
    public void init() throws IOException {
        providers = new ArrayList<>();
        providers.add("Dentotal");
        providers.add("Dentstore");
        providers.add("Medidentexim");
        providers.add("Dentex");
        providers.add("Sodent");
        providers.add("Doriotdent");
        providers.add("DDI");
        providers.add("Poka");

        dataModel = dataService.getBasicProductList(processFile(), selectedProviders);
        Util.sortByPrice(dataModel);
    }

    public void reload() throws IOException {
        if (selectedProviders == null || selectedProviders.length == 0) return;

        dataModel = dataService.getBasicProductList(processFile(), selectedProviders);
        Util.sortByPrice(dataModel);
        redirect();
    }

    public void reset() throws IOException {
        dataModel = new ArrayList<>();
        selectedProviders = new String[]{};
        text = null;
        fullPath = null;
        redirect();
    }

    public void exportToExcel() {
        ExportToExcel.exportToExcel(dataModel, fullPath);
    }

    private static void redirect() throws IOException {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        ec.redirect(((HttpServletRequest) ec.getRequest()).getRequestURI());
    }

    private List<String> processFile() {
        List<String> searchFor = new ArrayList<>();
        if (file != null) {
            try(
                    InputStream is = file.getInputStream();
                    InputStreamReader isr = new InputStreamReader(is);
                    LineNumberReader fileLines = new LineNumberReader(isr)
                    ) {
                searchFor.addAll(fileLines.lines().collect(Collectors.toList()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        if (text != null && !text.equals("")) {
            searchFor.add(text);
        }

        return searchFor;
    }

    public void handleFileUpload(FileUploadEvent event) {
        setFile(event.getFile());
    }

    public List<BasicProductDataModel> getDataModel() { return dataModel; }

    public String getText() { return text; }

    public void setText(String text) {
        this.text = text;
    }

    public String getFullPath() { return fullPath; }

    public void setFullPath(String fullPath) { this.fullPath = fullPath; }

    public List<String> getProviders() { return providers; }

    public void setProviders(List<String> providers) { this.providers = providers; }

    public String[] getSelectedProviders() { return selectedProviders; }

    public void setSelectedProviders(String[] selectedProviders) { this.selectedProviders = selectedProviders; }

    public UploadedFile getFile() { return file; }

    public void setFile(UploadedFile file) { this.file = file; }
}