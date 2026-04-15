package by.skodin.hotel.persistence.model;

import by.skodin.hotel.persistence.model.EntityConstants.ColumnDefinitions;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "amenity",
        indexes = {
                @Index(name = "idx_amenity_name", columnList = "name")
        }
)
@Getter
@Setter
public class Amenity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, columnDefinition = ColumnDefinitions.VARCHAR_255_TYPE)
    private String name;
}