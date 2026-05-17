package com.umc.product.organization.application.query.dto;

import com.umc.product.member.domain.enums.Part;

public record StudyGroupInfo(
        Long studyGroupId,
        String name,
        String description,
        Part part,
        Boolean isLeader
) { }