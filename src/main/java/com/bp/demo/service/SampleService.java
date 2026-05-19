package com.bp.demo.service;

import com.bp.demo.domain.entity.Sample;
import com.bp.demo.domain.repository.SampleRepository;
import com.bp.demo.dto.SampleRequestDto;
import com.bp.demo.dto.SampleResponseDto;
import com.bp.demo.dto.SampleSearchCondition;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SampleService {

    private final SampleRepository sampleRepository;

    public Page<SampleResponseDto> search(SampleSearchCondition condition, Pageable pageable) {
        return sampleRepository.searchByCondition(condition, pageable);
    }

    public SampleResponseDto findById(Long id) {
        Sample sample = sampleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 데이터가 없습니다. id=" + id));
        return SampleResponseDto.from(sample);
    }

    @Transactional
    public Long save(SampleRequestDto dto) {
        Sample sample = dto.toEntity();
        return sampleRepository.save(sample).getId();
    }

    @Transactional
    public void update(Long id, SampleRequestDto dto) {
        Sample sample = sampleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 데이터가 없습니다. id=" + id));
        sample.update(dto.getTitle(), dto.getContent());
    }

    @Transactional
    public void delete(Long id) {
        sampleRepository.deleteById(id);
    }
}
