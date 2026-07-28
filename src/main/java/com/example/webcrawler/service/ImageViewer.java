package com.example.webcrawler.service;

import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;

@Component
@ManagedBean
@ViewScoped
public class ImageViewer {

    private StreamedContent graphicText;

    @PostConstruct
    public void init() {
        try {
            graphicText = DefaultStreamedContent.builder()
                    .contentType("image/png")
                    .stream(() -> {
                        try {
                            String imagePath = System.getProperty("user.dir") + "/images/logo.png";
                            System.out.println(imagePath);
                            File imageFile = new File(imagePath);
                            if (imageFile.canRead()) {
                                System.out.println("Can read file");
                            } else {
                                System.out.println("Cannot read file");
                            }
                            BufferedImage bufferedImg = ImageIO.read(imageFile);
                            ByteArrayOutputStream os = new ByteArrayOutputStream();
                            ImageIO.write(bufferedImg, "png", os);
                            return new ByteArrayInputStream(os.toByteArray());
                        }
                        catch (Exception e) {
                            e.printStackTrace();
                            return null;
                        }
                    })
                    .build();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public StreamedContent getGraphicText() {
        return graphicText;
    }
}