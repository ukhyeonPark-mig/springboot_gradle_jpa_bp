package com.bp.demo.dto;

import com.bp.demo.domain.entity.Sample;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SampleRequestDto {

    @NotBlank(message = "제목은 필수입니다.")
    @Size(max = 100, message = "제목은 100자 이내로 입력해주세요.")
    private String title;

    private String content;

    public Sample toEntity() {
        return Sample.builder()
                .title(title)
                .content(content)
                .build();
    }
}
