package com.bp.demo.domain.repository;

import com.bp.demo.dto.SampleResponseDto;
import com.bp.demo.dto.SampleSearchCondition;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;

import java.util.List;

import static com.bp.demo.domain.entity.QSample.sample;

@RequiredArgsConstructor
public class SampleRepositoryImpl implements SampleRepositoryCustom {

    private final JPAQueryFactory queryFactory;

    @Override
    public Page<SampleResponseDto> searchByCondition(SampleSearchCondition condition, Pageable pageable) {
        List<SampleResponseDto> content = queryFactory
                .select(Projections.constructor(SampleResponseDto.class,
                        sample.id,
                        sample.title,
                        sample.content,
                        sample.createdAt,
                        sample.updatedAt
                ))
                .from(sample)
                .where(
                        titleContains(condition.getTitle()),
                        contentContains(condition.getContent())
                )
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .orderBy(sample.id.desc())
                .fetch();

        JPAQuery<Long> countQuery = queryFactory
                .select(sample.count())
                .from(sample)
                .where(
                        titleContains(condition.getTitle()),
                        contentContains(condition.getContent())
                );

        return PageableExecutionUtils.getPage(content, pageable, countQuery::fetchOne);
    }

    private BooleanExpression titleContains(String title) {
        return title != null && !title.isBlank() ? sample.title.containsIgnoreCase(title) : null;
    }

    private BooleanExpression contentContains(String content) {
        return content != null && !content.isBlank() ? sample.content.containsIgnoreCase(content) : null;
    }
}
