package com.netwizsoft.ding_api_connection_java_app.domain.country;

import com.netwizsoft.ding_api_connection_java_app.domain.CommonEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "region_codes")
@Getter
@Setter
public class RegionCode extends CommonEntity {

    @Id
    @GeneratedValue(generator = "uuid2")
    private String id;

    private String regionCode;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;
}
