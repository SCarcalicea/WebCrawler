package com.example.webcrawler.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;

@Component
@ManagedBean
@ViewScoped
public class DataSource {
    @Autowired
    private DataService dataService;
    private List<BasicProductDataModel> dataModel;

    private String text;

    @PostConstruct
    public void init() throws IOException {
        dataModel = dataService.getBasicProductList(getText());
    }

    public void reload() throws IOException {
        dataModel = dataService.getBasicProductList(getText());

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
}