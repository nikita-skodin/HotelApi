package by.skodin.hotel.persistence.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import static by.skodin.hotel.persistence.model.EntityConstants.ColumnDefinitions;

@Entity
@Table(
        name = "brand",
        indexes = {
                @Index(name = "idx_brand_name", columnList = "name")
        }
)
@Getter
@Setter
public class Brand extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, columnDefinition = ColumnDefinitions.VARCHAR_255_TYPE)
    private String name;
}