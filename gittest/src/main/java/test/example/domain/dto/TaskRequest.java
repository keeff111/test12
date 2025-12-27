package test.example.domain.dto;

import test.example.domain.entity.Priority;

public record TaskRequest(
        String title,
        Priority priority
)
{
}

