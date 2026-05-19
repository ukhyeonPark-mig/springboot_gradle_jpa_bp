package com.bp.demo.domain.repository;

import com.bp.demo.dto.SampleSearchCondition;
import com.bp.demo.dto.SampleResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SampleRepositoryCustom {

    Page<SampleResponseDto> searchByCondition(SampleSearchCondition condition, Pageable pageable);
}
