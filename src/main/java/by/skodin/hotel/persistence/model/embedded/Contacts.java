package by.skodin.hotel.persistence.model.embedded;

import by.skodin.hotel.persistence.model.EntityConstants;
import by.skodin.hotel.persistence.model.EntityConstants.ColumnLength;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Contacts {

    @Column(name = "phone", length = ColumnLength.LENGTH_17, columnDefinition = EntityConstants.ColumnDefinitions.VARCHAR_TYPE)
    private String phone;

    @Column(name = "email", length = ColumnLength.LENGTH_128, columnDefinition = EntityConstants.ColumnDefinitions.VARCHAR_TYPE)
    private String email;
}