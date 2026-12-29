package org.startup.stream.presentation.controller.response;

import java.util.UUID;

public record GetStreamResponse(UUID id, String name, String description, String status) {
}
