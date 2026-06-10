package com.ai.jarvis.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

@Service
public class FileSystemService {

    public String readFile(String path)
            throws IOException {

        return Files.readString(
                Path.of(path)
        );
    }

    public List<String> listDirectory(
            String path
    ) throws IOException {

        try (Stream<Path> stream =
                     Files.list(Path.of(path))) {

            return stream
                    .map(Path::toString)
                    .toList();
        }
    }

    public List<String> searchText(
            String rootFolder,
            String keyword
    ) throws IOException {

        try (Stream<Path> stream =
                     Files.walk(Path.of(rootFolder))) {

            return stream
                    .filter(Files::isRegularFile)
                    .filter(path -> {

                        try {

                            String content =
                                    Files.readString(path);

                            return content
                                    .toLowerCase()
                                    .contains(
                                            keyword.toLowerCase()
                                    );

                        } catch (Exception e) {

                            return false;
                        }

                    })
                    .map(Path::toString)
                    .toList();
        }
    }
}