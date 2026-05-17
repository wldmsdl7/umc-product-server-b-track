package com.umc.product.organization.adapter.in.web;

import com.umc.product.global.response.ApiResponse;
import com.umc.product.global.security.UserPrincipal;
import com.umc.product.global.security.annotation.CurrentUser;
import com.umc.product.organization.adapter.in.web.dto.response.*;
import com.umc.product.organization.application.query.dto.*;
import com.umc.product.organization.application.query.port.in.GetChapterUseCase;
import com.umc.product.organization.application.query.port.in.GetGenerationUseCase;
import com.umc.product.organization.application.query.port.in.GetSchoolUseCase;
import com.umc.product.organization.application.query.port.in.GetStudyGroupUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/organization")

public class OrganizationQueryController {
    private final GetGenerationUseCase getGenerationUseCase;
    private final GetChapterUseCase getChapterUseCase;
    private final GetSchoolUseCase getSchoolUseCase;
    private final GetStudyGroupUseCase getStudyGroupUseCase;

    // 현재 기수 조회
    @GetMapping("/current-generation")
    public ApiResponse<GenerationResponse> getCurrentGeneration(
            @CurrentUser UserPrincipal user
    ) {
        GenerationInfo result = getGenerationUseCase.getCurrentGeneration();

        return ApiResponse.onSuccess(
                GenerationResponse.from(result)
        );
    }

    // 전체 기수 목록 조회
    @GetMapping("/generations")
    public ApiResponse<List<GenerationResponse>> getAllGenerations(
            @CurrentUser UserPrincipal user
    ) {
        List<GenerationInfo> result = getGenerationUseCase.getAllGenerations();

        return ApiResponse.onSuccess(
                result.stream()
                        .map(GenerationResponse::from)
                        .toList()
        );
    }

    // 특정 기수의 지부 목록 조회
    @GetMapping("/generations/{generationId}/chapters")
    public ApiResponse<List<ChapterResponse>> getChaptersByGeneration(
            @PathVariable Long generationId,
            @CurrentUser UserPrincipal user
    ) {
        List<ChapterInfo> result =
                getChapterUseCase.getChaptersByGeneration(generationId);

        return ApiResponse.onSuccess(
                result.stream()
                        .map(ChapterResponse::from)
                        .toList()
        );
    }

    // 특정 지부에 소속된 학교 목록 조회
    @GetMapping("/chapters/{chapterId}/schools")
    public ApiResponse<List<SchoolResponse>> getSchoolsByChapter(
            @PathVariable Long chapterId,
            @CurrentUser UserPrincipal user
    ) {
        List<SchoolInfo> result =
                getSchoolUseCase.getSchoolsByChapter(chapterId);

        return ApiResponse.onSuccess(
                result.stream()
                        .map(SchoolResponse::from)
                        .toList()
        );
    }

    // 특정 학교에 대한 정보 조회
    @GetMapping("/schools/{schoolId}")
    public ApiResponse<SchoolDetailResponse> getSchoolById(
            @PathVariable Long schoolId,
            @CurrentUser UserPrincipal user
    ) {
        SchoolDetailInfo result =
                getSchoolUseCase.getSchoolById(schoolId);

        return ApiResponse.onSuccess(
                SchoolDetailResponse.from(result)
        );
    }

    // 내가 속한 스터디 그룹 정보 조회
    @GetMapping("/study-groups/me")
    public ApiResponse<List<StudyGroupResponse>> getMyStudyGroups(
            @CurrentUser UserPrincipal user
    ) {
        List<StudyGroupInfo> result =
                getStudyGroupUseCase.getMyStudyGroups(user.userId());
        return ApiResponse.onSuccess(
                result.stream()
                        .map(StudyGroupResponse::from)
                        .toList()
        );
    }

    // 내가 관리 가능한 스터디 그룹 조회 (회장 / 파트장)
    @GetMapping("/study-groups/managed")
    public ApiResponse<List<StudyGroupResponse>> getManagedStudyGroups(
            @CurrentUser UserPrincipal user
    ) {
        List<StudyGroupInfo> result =
                getStudyGroupUseCase.getManagedStudyGroups(user.userId());

        return ApiResponse.onSuccess(
                result.stream()
                        .map(StudyGroupResponse::from)
                        .toList()
        );
    }

    // 특정 스터디 그룹의 정보 조회
    @GetMapping("/study-groups/{studyGroupId}")
    public ApiResponse<StudyGroupDetailResponse> getStudyGroupDetail(
            @PathVariable Long studyGroupId,
            @CurrentUser UserPrincipal user
    ) {

        StudyGroupDetailInfo result =
                getStudyGroupUseCase.getStudyGroupDetail(studyGroupId);

        return ApiResponse.onSuccess(
                StudyGroupDetailResponse.from(result)

        );
    }
}