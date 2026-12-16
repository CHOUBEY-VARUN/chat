package com.varun.chat.dto;

public record HealthResponse(
  String status,
  String application,
  String version
) {}
