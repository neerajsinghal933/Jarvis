package com.ai.jarvis.service;

import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;

@Service
public class CommandService {

    public String execute(
            String command
    ) {

        try {

            Process process =
                    Runtime.getRuntime()
                            .exec(command);

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    process.getInputStream()
                            )
                    );

            StringBuilder output =
                    new StringBuilder();

            String line;

            while ((line = reader.readLine())
                    != null) {

                output.append(line)
                        .append("\n");
            }

            return output.toString();

        } catch (Exception e) {

            return e.getMessage();
        }
    }
}