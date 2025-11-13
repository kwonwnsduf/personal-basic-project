package com.example.note.application.service;


import org.springframework.beans.factory.annotation.Value;

public class VersionService {
    @Value("${app.name")
    private String appName;
    @Value("${app.version}")
    private String version;
    public String info(){
        return appName + ":" + version;
    }

}
