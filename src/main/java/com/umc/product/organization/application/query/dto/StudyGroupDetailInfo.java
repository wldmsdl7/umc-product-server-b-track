package com.umc.product.organization.application.query.dto;


import com.umc.product.member.domain.enums.Part;

import java.util.List;

public record StudyGroupDetailInfo(
        Long studyGroupId,
        String name,
        String description,
        Part part,
        Long generationId,
        String generationName,
        List<StudyMemberInfo> members
) {}