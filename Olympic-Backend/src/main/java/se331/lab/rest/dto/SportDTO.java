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
public class SportDTO {
    private Long id;
    private String sportName;

    private List<CountrySportDTO> countrySports;  // No reference back to Sport

}