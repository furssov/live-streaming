package org.startup.stream.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.startup.stream.application.CreateStreamUseCase;
import org.startup.stream.application.GetStreamUseCase;
import org.startup.stream.application.command.CreateStreamCommand;
import org.startup.stream.application.result.CreateStreamResult;
import org.startup.stream.application.result.GetStreamResult;
import org.startup.stream.presentation.controller.request.CreateStreamRequest;
import org.startup.stream.presentation.controller.response.CreateStreamResponse;
import org.startup.stream.presentation.controller.response.GetStreamResponse;

import java.util.UUID;

@RestController
@RequestMapping("/streams")
public class StreamController {
    private final CreateStreamUseCase createStreamUseCase;
    private final GetStreamUseCase getStreamUseCase;

    public StreamController(CreateStreamUseCase createStreamUseCase, GetStreamUseCase getStreamUseCase) {
        this.createStreamUseCase = createStreamUseCase;
        this.getStreamUseCase = getStreamUseCase;
    }

    @PostMapping
    public ResponseEntity<CreateStreamResponse> create(@RequestBody CreateStreamRequest request) {
        CreateStreamResult result = createStreamUseCase.execute(new CreateStreamCommand(request.name(), request.description()));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CreateStreamResponse(result.id()));
    }

    @GetMapping("/{id}")
    public GetStreamResponse getStream(@PathVariable UUID id) {
        GetStreamResult result = getStreamUseCase.execute(id);
        return new GetStreamResponse(result.id(), result.name(), result.description(), result.status());
    }
}
