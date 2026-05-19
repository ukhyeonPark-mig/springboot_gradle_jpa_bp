package com.bp.demo.config;

import com.bp.demo.domain.entity.Sample;
import com.bp.demo.domain.repository.SampleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.stream.IntStream;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final SampleRepository sampleRepository;

    @Override
    public void run(String... args) {
        if (sampleRepository.count() == 0) {
            IntStream.rangeClosed(1, 25).forEach(i ->
                    sampleRepository.save(Sample.builder()
                            .title("샘플 제목 " + i)
                            .content("샘플 내용 " + i + "번입니다.")
                            .build())
            );
        }
    }
}
