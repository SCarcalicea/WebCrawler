package com.example.webcrawler.service;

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

@Component
@ManagedBean
@ViewScoped
public class DataSource {
    @Autowired
    private DataService dataService;
    private List<BasicProductDataModel> dataModel;

    private String text;

    private String fullPath;

    @PostConstruct
    public void init() throws IOException {
        dataModel = dataService.getBasicProductList(getText());
        Util.sortByPrice(dataModel);
    }

    public void reload() throws IOException {
        dataModel = dataService.getBasicProductList(getText());
        Util.sortByPrice(dataModel);
        redirect();
    }

    public void reset() throws IOException {
        dataModel = new ArrayList<>();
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

    public List<BasicProductDataModel> getDataModel() {
        return dataModel;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getFullPath() { return fullPath; }

    public void setFullPath(String fullPath) { this.fullPath = fullPath; }

}