package com.umc.product.member.adapter.in.web.dto.response;

import com.umc.product.member.application.query.dto.MemberInfo;
import com.umc.product.member.domain.enums.Part;

public record MemberResponse(
        Long memberId,
        String name,
        Part role
) {
    public static MemberResponse from(MemberInfo info) {
        return new MemberResponse(
                info.memberId(),
                info.name(),
                info.role()
        );
    }
}