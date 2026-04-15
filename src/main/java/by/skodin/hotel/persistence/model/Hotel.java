package by.skodin.hotel.persistence.model;

import by.skodin.hotel.persistence.model.EntityConstants.ColumnDefinitions;
import by.skodin.hotel.persistence.model.EntityConstants.ColumnLength;
import by.skodin.hotel.persistence.model.embedded.Address;
import by.skodin.hotel.persistence.model.embedded.ArrivalTime;
import by.skodin.hotel.persistence.model.embedded.Contacts;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "hotel")
@Getter
@Setter
public class Hotel extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = ColumnLength.LENGTH_256, columnDefinition = ColumnDefinitions.VARCHAR_TYPE)
    private String name;

    @Column(length = ColumnLength.LENGTH_2048, columnDefinition = ColumnDefinitions.VARCHAR_TYPE)
    private String description;

    @Embedded
    private Address address;

    @Embedded
    private Contacts contacts;

    @Embedded
    private ArrivalTime arrivalTime;

    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<HotelAmenity> amenities = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    public void addAmenity(Amenity amenity) {
        HotelAmenity hotelAmenity = new HotelAmenity();
        hotelAmenity.setHotel(this);
        hotelAmenity.setAmenity(amenity);

        this.amenities.add(hotelAmenity);
    }
}