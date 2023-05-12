package com.example.webcrawler.service;

import com.example.webcrawler.Constants;
import com.example.webcrawler.export.ExcelExporterLongRow;
import com.example.webcrawler.export.ExportToExcel;
import com.example.webcrawler.search.engine.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

@Component
@ManagedBean
@ViewScoped
public class DataSource {
    @Autowired
    private DataService dataService;
    private List<BasicProductDataModel> dataModel;

    private String text;

    private String sodent_filter;

    private String textArea;

    private String fullPath;

    private List<String> providers;

    private String[] selectedProviders;

    @PostConstruct
    public void init() throws IOException {
        providers = new ArrayList<>();
        providers.add(Constants.DENTOTAL);
        providers.add(Constants.DENTSTORE);
        providers.add(Constants.MEDIDENTEXIM);
        providers.add(Constants.DENTEX);
        providers.add(Constants.SODENT);
        providers.add(Constants.DORITODENT);
        providers.add(Constants.DDI);
        providers.add(Constants.POKA);
        providers.add(Constants.TERRADENT);
        providers.add(Constants.TEHNICALDENT);
        providers.add(Constants.NASTIMED);
        providers.add(Constants.PLURIFARMDENT);
        providers.add(Constants.SITEA);

        dataModel = dataService.getBasicProductList(processInput(), selectedProviders);
        Util.sortByPrice(dataModel);
    }

    public boolean disableSearchFields() {
        return selectedProviders == null || selectedProviders.length == 0;
    }

    public boolean disableSearchField() {
        return (selectedProviders == null || selectedProviders.length == 0)
                || dataModel.size() > 0;
    }

    public void reload() throws IOException {
        if (selectedProviders == null || selectedProviders.length == 0) return;

        dataModel = dataService.getBasicProductList(processInput(), selectedProviders);
        Util.sortByPrice(dataModel);
    }

    public void reset() throws IOException {
        dataModel = new ArrayList<>();
        textArea = null;
        text = null;
        sodent_filter = null;
        redirect();
    }

    public void exportToExcel() {
        ExcelExporterLongRow.exportToExcel(dataModel, fullPath);
    }

    public void exportToExcelRaw() {
        ExportToExcel.exportToExcel(dataModel, fullPath);
    }

    public void exportToExcelMultiple() throws IOException {
        dataModel = dataService.getBasicProductList(processInput(), selectedProviders);
        ExcelExporterLongRow.exportToExcel(dataModel, fullPath);
    }

    private static void redirect() throws IOException {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        ec.redirect(((HttpServletRequest) ec.getRequest()).getRequestURI());
    }

    private List<String> processInput() {

        List<String> searchFor = new ArrayList<>();

        if (sodent_filter != null && !sodent_filter.equals("")) {
            searchFor.add("FILTER_" + sodent_filter);
        }

        if (textArea != null && !textArea.equals("")) {
            StringTokenizer tokenizer = new StringTokenizer(textArea, System.lineSeparator());
            while(tokenizer.hasMoreElements()) {
                searchFor.add(tokenizer.nextToken());
            }
        }

        if (text != null && !text.equals("")) {
            searchFor.add(text);
        }
        return searchFor;
    }

    public List<BasicProductDataModel> getDataModel() { return dataModel; }

    public String getText() { return text; }

    public void setText(String text) {
        this.text = text;
    }

    public String getSodent_filter() { return sodent_filter; }

    public void setSodent_filter(String sodent_filter) { this.sodent_filter = sodent_filter; }

    public String getFullPath() { return fullPath; }

    public void setFullPath(String fullPath) { this.fullPath = fullPath; }

    public List<String> getProviders() { return providers; }

    public void setProviders(List<String> providers) { this.providers = providers; }

    public String[] getSelectedProviders() { return selectedProviders; }

    public void setSelectedProviders(String[] selectedProviders) { this.selectedProviders = selectedProviders; }

    public String getTextArea() { return textArea; }

    public void setTextArea(String textArea) { this.textArea = textArea; }

}