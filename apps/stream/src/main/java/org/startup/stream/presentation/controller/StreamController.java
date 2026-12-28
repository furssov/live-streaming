package org.startup.stream.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.startup.stream.application.CreateStreamUseCase;
import org.startup.stream.application.command.CreateStreamCommand;
import org.startup.stream.application.result.CreateStreamResult;
import org.startup.stream.presentation.controller.request.CreateStreamRequest;
import org.startup.stream.presentation.controller.response.CreateStreamResponse;

@RestController
@RequestMapping("/streams")
public class StreamController {
    private final CreateStreamUseCase createStreamUseCase;

    public StreamController(CreateStreamUseCase createStreamUseCase) {
        this.createStreamUseCase = createStreamUseCase;
    }

    @PostMapping
    public ResponseEntity<CreateStreamResponse> create(@RequestBody CreateStreamRequest request) {
        CreateStreamResult result = createStreamUseCase.execute(new CreateStreamCommand(request.name(), request.description()));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CreateStreamResponse(result.id()));
    }
}
