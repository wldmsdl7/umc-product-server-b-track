package com.umc.product.organization.application.query.port.in;

import com.umc.product.organization.application.query.dto.GenerationInfo;
import java.util.List;

public interface GetGenerationUseCase {

    // 현재 기수 조회
    GenerationInfo getCurrentGeneration();

    // 전체 기수 목록 조회
    List<GenerationInfo> getAllGenerations();

}