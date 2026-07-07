package com.pravin93.my_app.model;

import jakarta.validation.constraints.NotNull;


public class ReservationDTO {

    private Long id;

    @NotNull
    private Integer userId;

    @NotNull
    private Integer movieId;

    private Integer scheduleId;

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(final Integer userId) {
        this.userId = userId;
    }

    public Integer getMovieId() {
        return movieId;
    }

    public void setMovieId(final Integer movieId) {
        this.movieId = movieId;
    }

    public Integer getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(final Integer scheduleId) {
        this.scheduleId = scheduleId;
    }

}
