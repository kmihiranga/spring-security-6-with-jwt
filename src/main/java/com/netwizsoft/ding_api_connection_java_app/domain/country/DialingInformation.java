package com.netwizsoft.ding_api_connection_java_app.domain.country;

import com.netwizsoft.ding_api_connection_java_app.domain.CommonEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "dialing_informations")
@Getter
@Setter
public class DialingInformation extends CommonEntity {

    @Id
    @GeneratedValue(generator = "uuid2")
    private String id;

    @Column(nullable = false)
    private String prefix;

    private int minLength;

    private int maxLength;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;
}
