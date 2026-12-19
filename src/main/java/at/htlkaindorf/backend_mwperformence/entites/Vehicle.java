package at.htlkaindorf.backend_mwperformence.entites;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

/**
 * Project: backend_MWPerformence
 * Created by: Dominik Ranegger
 * Date: 01.04.2026
 * Time: 21:21
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String brand;

    @Column(nullable = false, length = 100)
    private String model;

    @Column(name = "build_year")
    private Integer buildYear;

    @Column(name = "license_plate", length = 20)
    private String licensePlate;

    /** Fahrgestellnummer (FIN/VIN, 17 Zeichen, steht u. a. an der Frontscheibe) – optional. */
    @Column(name = "vin", length = 17)
    private String vin;

    @Column(columnDefinition = "TEXT")
    private String notes;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private User user;

    @OneToMany(mappedBy = "vehicle", cascade = {CascadeType.MERGE, CascadeType.PERSIST}, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Appointment> appointments;

    @PrePersist
    @PreUpdate
    private void normalizeLicensePlateBeforeSave() {
        this.licensePlate = normalize(this.licensePlate);
        this.vin = normalizeVin(this.vin);
    }

    /** Trimmt und vergrößert die Fahrgestellnummer; leere Eingaben werden zu {@code null}. */
    public static String normalizeVin(String vin) {
        if (vin == null) {
            return null;
        }
        String normalized = vin.trim().toUpperCase().replaceAll("\\s+", "");
        return normalized.isEmpty() ? null : normalized;
    }

    /** Gültig = leer (optional) oder genau 17 Zeichen aus A-Z/0-9 ohne I, O, Q. */
    public static boolean isValidVin(String vin) {
        String normalized = normalizeVin(vin);
        return normalized == null || normalized.matches("[A-HJ-NPR-Z0-9]{17}");
    }



    public static String normalize(String licensePlate) {
        if (licensePlate == null) {
            return null;
        }
        String normalized = licensePlate.trim().toUpperCase().replaceAll("\\s+", " ");
        return normalized.isEmpty() ? null : normalized;
    }
}