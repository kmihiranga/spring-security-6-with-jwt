package com.netwizsoft.ding_api_connection_java_app.domain.country;

import com.netwizsoft.ding_api_connection_java_app.domain.CommonEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Table(name = "countries")
@Getter
@Setter
public class Country extends CommonEntity {

    @Id
    @GeneratedValue(generator = "uuid2")
    private String id;

    @Column(nullable = false, unique = true)
    private String countryIso;

    @Column(nullable = false, unique = true)
    private String countryName;

    @OneToMany(mappedBy = "country")
    private Set<DialingInformation> dialingInformations;

    @OneToMany(mappedBy = "country")
    private Set<RegionCode> regionCodes;
}
