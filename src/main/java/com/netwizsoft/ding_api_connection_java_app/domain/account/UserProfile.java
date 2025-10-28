package com.netwizsoft.ding_api_connection_java_app.domain.account;

import com.netwizsoft.ding_api_connection_java_app.common.Languages;
import com.netwizsoft.ding_api_connection_java_app.domain.CommonEntity;
import com.netwizsoft.ding_api_connection_java_app.domain.common.Currency;
import com.netwizsoft.ding_api_connection_java_app.domain.country.Country;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

@Entity
@Table(name = "user_profiles")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserProfile extends CommonEntity {

    @Id
    @GeneratedValue
    @UuidGenerator(style = UuidGenerator.Style.AUTO)
    private String id;

    private String firstName;

    private String lastName;

    private Languages language;

    private String addressLine1;

    private String addressLine2;

    private String city;

    private String state;

    private String company;

    private String phone;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "currency_id", referencedColumnName = "id")
    private Currency currency;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "country_id", referencedColumnName = "id")
    private Country country;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;
}
