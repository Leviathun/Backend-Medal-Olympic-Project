package se331.lab.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CountrySportDTO {
    private Long id;
    private String countryName;
    private String sportName;
    private Long countryId;
    private Long sportId;
    private int gold;
    private int silver;
    private int bronze;
}
