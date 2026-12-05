package com.aceplus.config.response;

import java.util.List;

public record PageResponse<T>(
        List<T> content,
        long count,
        boolean first,
        boolean last
) {}
