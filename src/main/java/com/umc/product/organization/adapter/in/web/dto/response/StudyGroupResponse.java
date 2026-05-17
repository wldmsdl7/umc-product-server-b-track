package com.umc.product.organization.adapter.in.web.dto.response;

import com.umc.product.member.domain.enums.Part;
import com.umc.product.organization.application.query.dto.StudyGroupInfo;

public record StudyGroupResponse(
        Long studyGroupId,
        String name,
        String description,
        Part part,
        Boolean isLeader
) {

    public static StudyGroupResponse from(StudyGroupInfo info) {
        return new StudyGroupResponse(
                info.studyGroupId(),
                info.name(),
                info.description(),
                info.part(),
                info.isLeader()

        );

    }

}