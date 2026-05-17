package com.umc.product.organization.application.query.port.in;

import com.umc.product.organization.application.query.dto.SchoolDetailInfo;
import com.umc.product.organization.application.query.dto.SchoolInfo;
import java.util.List;

public interface GetSchoolUseCase {
    List<SchoolInfo> getSchoolsByChapter(Long chapterId);
    SchoolDetailInfo getSchoolById(Long schoolId);
}
