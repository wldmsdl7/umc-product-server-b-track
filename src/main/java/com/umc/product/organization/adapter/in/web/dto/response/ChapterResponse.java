package com.umc.product.organization.adapter.in.web.dto.response;

import com.umc.product.organization.application.query.dto.ChapterInfo;

public record ChapterResponse(
        Long chapterId,
        String name
) {
    public static ChapterResponse from(ChapterInfo info) {
        return new ChapterResponse(
                info.chapterId(),
                info.name()
        );
    }
}