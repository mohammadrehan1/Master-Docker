package com.rehan.job_service.util;

import com.rehan.job_service.dto.JobDto;
import com.rehan.job_service.entity.Job;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;

@Slf4j
public class EntityDtoUtil {

    public static JobDto toDto(Job job){
        log.info("job from database: {}", job.getCompany());
        JobDto dto = new JobDto();
        BeanUtils.copyProperties(job, dto);
        return dto;
    }

    public static Job toEntity(JobDto dto){
        Job entity = new Job();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }
}
