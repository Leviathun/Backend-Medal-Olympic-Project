package se331.lab.rest.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import se331.lab.rest.dto.*;
import se331.lab.rest.entity.*;
import se331.lab.rest.security.user.User;
import se331.lab.rest.security.user.UserDTO;

import java.util.List;
import java.util.Optional;

@Mapper
public interface LabMapper {
    LabMapper INSTANCE = Mappers.getMapper(LabMapper.class);

    // Country Mappings
    CountryDTO toCountryDTO(Country country);
    List<CountryDTO> toCountryDTOList(List<Country> countries);

    // Sport Mappings
    SportDTO toSportDTO(Sport sport);
    List<SportDTO> toSportDTOList(List<Sport> sports);

    // CountrySport Mappings
    @Mapping(source = "country.name", target = "countryName")
    @Mapping(source = "sport.sportName", target = "sportName")
    @Mapping(source = "country.id", target = "countryId")
    @Mapping(source = "sport.id", target = "sportId")
    CountrySportDTO toCountrySportDTO(CountrySport countrySport);
    List<CountrySportDTO> toCountrySportDTOList(List<CountrySport> countrySports);

    // USER
    UserDTO getUser(User user);
    List<UserDTO> getUser(List<User> users);
    UserDTO getUser(Optional<User> user);

//    CommentDTO getCommentDTO(Comment comment);
//    List<CommentDTO> getCommentDTO(List<Comment> comments);

}