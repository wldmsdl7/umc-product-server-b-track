package com.umc.product.member.adapter.in.web.dto.response;

import com.umc.product.member.domain.enums.Part;
import com.umc.product.organization.application.query.dto.StudyMemberInfo;

public record StudyMemberResponse(
        Long memberId,
        String name,
        String schoolName,
        Boolean isLeader
) {
    public static StudyMemberResponse from(StudyMemberInfo info) {
        return new StudyMemberResponse(
                info.memberId(),
                info.memberName(),
                info.schoolName(),
                info.isLeader()
        );
    }
}