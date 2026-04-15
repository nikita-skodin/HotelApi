package by.skodin.hotel.persistence.model.embedded;

import by.skodin.hotel.persistence.model.EntityConstants.ColumnDefinitions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Embeddable
@Getter
@Setter
public class ArrivalTime {

    @Column(name = "check_in", columnDefinition = ColumnDefinitions.TIME_TYPE)
    private LocalTime checkIn;

    @Column(name = "check_out", columnDefinition = ColumnDefinitions.TIME_TYPE)
    private LocalTime checkOut;
}