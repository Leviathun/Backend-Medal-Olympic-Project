package se331.lab.rest.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Country {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;
    private String name;
    private String flagUrl;

    private Integer gold = 0;
    private Integer silver = 0;
    private Integer bronze = 0;
    private Integer ranking = 0;

    private String capital;
    private Long population;
    private String area;
    private String continent;
    private String nationalLanguage;
    private Integer totalMedals = 0;

    @OneToMany(mappedBy = "country", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CountrySport> countrySports;
}
