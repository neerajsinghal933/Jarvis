package com.ai.jarvis.service;

import org.springframework.stereotype.Service;

@Service
public class AppResolverService {

    public String resolve(
            String app
    ) {

        return switch (
                app.toLowerCase()
                ) {

            case "vscode",
                 "vs code" ->
                    "Visual Studio Code";

            case "chrome" ->
                    "Google Chrome";

            case "terminal" ->
                    "Terminal";

            default ->
                    app;
        };
    }
}