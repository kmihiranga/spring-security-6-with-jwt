package com.netwizsoft.ding_api_connection_java_app.domain.common;

import com.netwizsoft.ding_api_connection_java_app.domain.CommonEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "currencies")
@Getter
@Setter
public class Currency extends CommonEntity {

    @Id
    @GeneratedValue(generator = "uuid2")
    private String id;

    @Column(nullable = false, unique = true)
    private String currencyIso;

    @Column(nullable = false, unique = true)
    private String currencyName;
}
