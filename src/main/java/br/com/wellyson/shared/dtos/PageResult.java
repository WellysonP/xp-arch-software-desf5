package br.com.wellyson.shared.dtos;

import java.util.List;

public record PageResult<T>(List<T> content, long total) {}
