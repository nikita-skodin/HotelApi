package by.skodin.hotel.persistence.model.embedded;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import static by.skodin.hotel.persistence.model.EntityConstants.ColumnDefinitions;
import static by.skodin.hotel.persistence.model.EntityConstants.ColumnLength;

@Embeddable
@Getter
@Setter
public class Address {

    @Column(name = "house_number", columnDefinition = ColumnDefinitions.INT_TYPE)
    private Integer houseNumber;

    @Column(name = "street", length = ColumnLength.LENGTH_256, columnDefinition = ColumnDefinitions.VARCHAR_TYPE)
    private String street;

    @Column(name = "city", length = ColumnLength.LENGTH_256, columnDefinition = ColumnDefinitions.VARCHAR_TYPE)
    private String city;

    @Column(name = "country", length = ColumnLength.LENGTH_256, columnDefinition = ColumnDefinitions.VARCHAR_TYPE)
    private String country;

    @Column(name = "post_code", length = ColumnLength.LENGTH_64, columnDefinition = ColumnDefinitions.VARCHAR_TYPE)
    private String postCode;
}