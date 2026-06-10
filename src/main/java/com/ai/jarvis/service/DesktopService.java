package com.ai.jarvis.service;

import org.springframework.stereotype.Service;

@Service
public class DesktopService {

    public String openApp(
            String appName
    ) {

        try {

            Runtime.getRuntime()
                    .exec(
                            new String[]{
                                    "open",
                                    "-a",
                                    appName
                            });

            return "Opened application: "
                    + appName;

        } catch (Exception e) {

            return e.getMessage();
        }
    }

    public String openFolder(
            String path
    ) {

        try {

            Runtime.getRuntime()
                    .exec(
                            new String[]{
                                    "open",
                                    path
                            });

            return "Opened folder: "
                    + path;

        } catch (Exception e) {

            return e.getMessage();
        }
    }

    public String openUrl(
            String url
    ) {

        try {

            Runtime.getRuntime()
                    .exec(
                            new String[]{
                                    "open",
                                    url
                            });

            return "Opened URL: "
                    + url;

        } catch (Exception e) {

            return e.getMessage();
        }
    }
}