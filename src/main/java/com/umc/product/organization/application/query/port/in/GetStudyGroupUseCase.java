package com.umc.product.organization.application.query.port.in;

import com.umc.product.organization.application.query.dto.StudyGroupDetailInfo;
import com.umc.product.organization.application.query.dto.StudyGroupInfo;

import java.util.List;

public interface GetStudyGroupUseCase {
    List<StudyGroupInfo> getMyStudyGroups(Long memberId);
    List<StudyGroupInfo> getManagedStudyGroups(Long memberId);
    StudyGroupDetailInfo getStudyGroupDetail(Long studyGroupId);

}