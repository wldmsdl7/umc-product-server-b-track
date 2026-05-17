package com.umc.product.organization.application.query.port.in;

import com.umc.product.organization.application.query.dto.ChapterInfo;
import java.util.List;

public interface GetChapterUseCase {
    List<ChapterInfo> getChaptersByGeneration(Long generationId);
}
