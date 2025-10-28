package com.netwizsoft.ding_api_connection_java_app.domain;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@MappedSuperclass
@Getter
@Setter
public class CommonEntity {

    @Column(nullable = false, name = "created_date")
    private Date createdDate = new Date();

    @Column(nullable = false, name = "updated_date")
    private Date updatedDate = new Date();

    @Column(nullable = false, name = "deleted")
    private boolean deleted = false;
}
