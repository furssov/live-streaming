package org.startup.stream.application.result;

import java.util.UUID;

public record GetStreamResult(UUID id, String name, String description, String status) {
}
