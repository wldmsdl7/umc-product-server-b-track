package com.umc.product.organization.adapter.in.web.dto.response;

import com.umc.product.member.adapter.in.web.dto.response.MemberResponse;
import com.umc.product.member.adapter.in.web.dto.response.StudyMemberResponse;
import com.umc.product.member.domain.enums.Part;
import com.umc.product.organization.application.query.dto.StudyGroupDetailInfo;

import java.util.List;

public record StudyGroupDetailResponse(
        Long studyGroupId,
        String name,
        String description,
        Part part,
        Long generationId,
        String generationName,
        List<StudyMemberResponse> members
) {

    public static StudyGroupDetailResponse from(StudyGroupDetailInfo info) {
        return new StudyGroupDetailResponse(
                info.studyGroupId(),
                info.name(),
                info.description(),
                info.part(),
                info.generationId(),
                info.generationName(),
                info.members().stream()
                        .map(StudyMemberResponse::from)
                        .toList()
        );
    }
}