package com.ai.jarvis.controller;

import com.ai.jarvis.dto.AgentRequest;
import com.ai.jarvis.dto.AgentResponse;
import com.ai.jarvis.dto.ToolDecision;
import com.ai.jarvis.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/agent")
@RequiredArgsConstructor
public class AgentController {

    private final AgentService agentService;
    private final PathResolverService pathResolverService;
    private final FileSystemService fileSystemService;
    private final CommandService commandService;
    private final DesktopService desktopService;
    private final MemoryService memoryService;

    @PostMapping
    public AgentResponse agent(
            @RequestBody AgentRequest request
    ) {

        try {

            ToolDecision decision =
                    agentService.decide(
                            request.message()
                    );

            String tool =
                    decision.tool();

            String argument =
                    pathResolverService.resolve(
                            decision.argument()
                    );

            System.out.println(
                    "TOOL = " + tool
            );

            System.out.println(
                    "ARGUMENT = " + argument
            );

            String rawResult;

            switch (tool) {

                case "READ_FILE" -> {

                    rawResult =
                            fileSystemService.readFile(argument);
                }

                case "LIST_DIRECTORY" -> {

                    rawResult =
                            fileSystemService
                                    .listDirectory(argument)
                                    .toString();
                }

                case "EXECUTE_COMMAND" -> {

                    rawResult =
                            commandService.execute(argument);
                }

                case "OPEN_APP" -> {

                    rawResult =
                            desktopService
                                    .openApp(argument);
                }

                case "OPEN_FOLDER" -> {

                    rawResult =
                            desktopService
                                    .openFolder(argument);
                }

                case "OPEN_URL" -> {

                    rawResult =
                            desktopService
                                    .openUrl(argument);
                }

                case "SAVE_MEMORY" -> {

                    String[] parts =
                            argument.split("=", 2);

                    memoryService.saveMemory(
                            parts[0],
                            parts[1]
                    );

                    rawResult =
                            "Memory saved";
                }

                case "GET_MEMORY" -> {

                    rawResult =
                            memoryService.getMemory(
                                    argument
                            );
                }

                case "LIST_MEMORIES" -> {

                    rawResult =
                            memoryService
                                    .getAllMemories()
                                    .toString();
                }

                case "DELETE_MEMORY" -> {

                    memoryService.deleteMemory(
                            argument
                    );

                    rawResult =
                            "Memory deleted";
                }

                default -> {

                    return new AgentResponse(
                            "CHAT",
                            agentService.chat(argument)
                    );
                }
            }

            String finalAnswer =
                    agentService.summarize(
                            request.message(),
                            tool,
                            rawResult
                    );

            return new AgentResponse(
                    tool,
                    finalAnswer
            );

        } catch (Exception e) {

            e.printStackTrace();

            return new AgentResponse(
                    "ERROR",
                    e.getMessage()
            );
        }
    }
}