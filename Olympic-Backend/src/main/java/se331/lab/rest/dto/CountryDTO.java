package se331.lab.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CountryDTO {
    private Long id;
    private String code;
    private String name;
    private String flagUrl;
    private Integer gold;
    private Integer silver;
    private Integer bronze;
    private Integer ranking;
    private String capital;
    private Long population;
    private String area;
    private String continent;
    private String nationalLanguage;
    private Integer totalMedals;

    private List<CountrySportDTO> countrySports; // No reference back to Country
}
