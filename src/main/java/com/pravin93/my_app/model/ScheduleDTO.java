package com.pravin93.my_app.model;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;


public class ScheduleDTO {

    private Long id;

    @NotNull
    private Integer audiId;

    @NotNull
    private LocalDateTime startTime;

    @NotNull
    private LocalDateTime endTime;

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public Integer getAudiId() {
        return audiId;
    }

    public void setAudiId(final Integer audiId) {
        this.audiId = audiId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(final LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(final LocalDateTime endTime) {
        this.endTime = endTime;
    }

}
