package com.ai.jarvis.service;

import org.springframework.stereotype.Service;

@Service
public class PathResolverService {

    public String resolve(String path) {

        String home =
                System.getProperty("user.home");

        if (path.equals("/Desktop")) {
            return home + "/Desktop";
        }

        if (path.equals("/Downloads")) {
            return home + "/Downloads";
        }

        if (path.equals("/Documents")) {
            return home + "/Documents";
        }

        if (path.equalsIgnoreCase("Desktop")) {
            return home + "/Desktop";
        }

        if (path.equalsIgnoreCase("Downloads")) {
            return home + "/Downloads";
        }

        if (path.equalsIgnoreCase("Documents")) {
            return home + "/Documents";
        }

        return path;
    }
}