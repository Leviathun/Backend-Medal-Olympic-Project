package se331.lab.rest.config;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import se331.lab.rest.entity.Country;
import se331.lab.rest.entity.CountrySport;
import se331.lab.rest.entity.Sport;
import se331.lab.rest.security.user.User;
import se331.lab.rest.security.user.Role;
import se331.lab.rest.repository.CountryRepository;
import se331.lab.rest.repository.CountrySportRepository;
import se331.lab.rest.repository.SportRepository;
import se331.lab.rest.security.user.UserRepository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class InitApp implements CommandLineRunner {

    final CountryRepository countryRepository;
    final SportRepository sportRepository;
    final CountrySportRepository countrySportRepository;
    final UserRepository userRepository;
    final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Initialize Countries
        List<Country> countries = List.of(
                new Country(1L, "USA", "United States of America",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/USA.png",
                        40, 45, 40, 1, "Washington D.C.", 331893745L,
                        "9,525,067 sq km", "North America", "English", 125, null),
                new Country(2L, "CHN", "People's Republic of China",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/CHN.png",
                        35, 40, 40, 2, "Beijing", 1411778724L,
                        "9,596,961 sq km", "Asia", "Mandarin", 115, null),
                new Country(3L, "JPN", "Japan",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/JPN.png",
                        35, 30, 40, 3, "Tokyo", 125507472L,
                        "377,975 sq km", "Asia", "Japanese", 105, null),
                new Country(4L, "AUS", "Australia",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/AUS.png",
                        30, 25, 30, 4, "Canberra", 25788217L,
                        "7,692,024 sq km", "Australia", "English", 85, null),

                new Country(5L, "FRA", "France",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/FRA.png",
                        30, 20, 25, 5, "Paris", 67893180L,
                        "643,801 sq km", "Europe", "French", 75, null),

                new Country(6L, "NED", "Netherlands",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/NED.png",
                        25, 30, 20, 6, "Amsterdam", 17445781L,
                        "41,543 sq km", "Europe", "Dutch", 75, null),

                new Country(7L, "GBR", "Great Britain",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/GBR.png",
                        20, 20, 15, 7, "London", 67489820L,
                        "242,495 sq km", "Europe", "English", 55, null),

                new Country(8L, "KOR", "Republic of Korea",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/KOR.png",
                        20, 15, 20, 8, "Seoul", 51780579L,
                        "100,210 sq km", "Asia", "Korean", 55, null),

                new Country(9L, "ITA", "Italy",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/ITA.png",
                        15, 20, 15, 9, "Rome", 59641588L,
                        "301,340 sq km", "Europe", "Italian", 50, null),

                new Country(10L, "GER", "Germany",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/GER.png",
                        15, 15, 10, 10, "Berlin", 83240525L,
                        "357,022 sq km", "Europe", "German", 40, null),

                new Country(11L, "NZL", "New Zealand",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/NZL.png",
                        15, 15, 5, 11, "Wellington", 5135300L,
                        "268,021 sq km", "Oceania", "English, Māori", 35, null),

                new Country(12L, "CAN", "Canada",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/CAN.png",
                        10, 10, 10, 12, "Ottawa", 38454327L,
                        "9,984,670 sq km", "North America", "English, French", 30, null),

                new Country(13L, "UZB", "Uzbekistan",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/UZB.png",
                        10, 10, 5, 13, "Tashkent", 35152701L,
                        "448,978 sq km", "Asia", "Uzbek", 25, null),

                new Country(14L, "HUN", "Hungary",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/HUN.png",
                        10, 10, 0, 14, "Budapest", 9623047L,
                        "93,028 sq km", "Europe", "Hungarian", 20, null),

                new Country(15L, "ESP", "Spain",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/ESP.png",
                        10, 5, 10, 15, "Madrid", 47351567L,
                        "505,992 sq km", "Europe", "Spanish", 25, null),

                new Country(16L, "SWE", "Sweden",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/SWE.png",
                        10, 5, 5, 16, "Stockholm", 10353442L,
                        "450,295 sq km", "Europe", "Swedish", 20, null),

                new Country(17L, "KEN", "Kenya",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/KEN.png",
                        10, 5, 0, 17, "Nairobi", 55892985L,
                        "580,367 sq km", "Africa", "Swahili, English", 15, null),

                new Country(18L, "NOR", "Norway",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/NOR.png",
                        5, 5, 5, 18, "Oslo", 5451312L,
                        "323,802 sq km", "Europe", "Norwegian", 15, null),

                new Country(19L, "IRL", "Ireland",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/IRL.png",
                        5, 5, 0, 19, "Dublin", 5023000L,
                        "70,273 sq km", "Europe", "Irish, English", 10, null),

                new Country(20L, "BRA", "Brazil",
                        "https://codante.s3.amazonaws.com/codante-apis/olympic-games/flags/BRA.png",
                        5, 0, 5, 20, "Brasilia", 214326223L,
                        "8,515,767 sq km", "South America", "Portuguese", 10, null)
        );
        countries.forEach(countryRepository::save);

        // Initialize Sports
        List<Sport> sports = List.of(
                new Sport(1L, "Swimming", null),
                new Sport(2L, "Basketball", null),
                new Sport(3L, "Table Tennis", null),
                new Sport(4L, "Weightlifting", null),
                new Sport(5L, "Judo", null),
                new Sport(6L, "Wrestling", null),
                new Sport(7L, "Cycling", null),
                new Sport(8L, "Fencing", null),
                new Sport(9L, "Rowing", null),
                new Sport(10L, "Sailing", null),
                new Sport(11L, "Athletics", null),
                new Sport(12L, "Taekwondo", null),
                new Sport(13L, "Equestrian", null),
                new Sport(14L, "Boxing", null),
                new Sport(15L, "Shooting", null),
                new Sport(16L, "Volleyball", null)
        );
        sports.forEach(sportRepository::save);

        // Fetch saved data
        List<Country> savedCountries = countryRepository.findAll();
        List<Sport> savedSports = sportRepository.findAll();

        // Initialize CountrySports
        List<CountrySport> countrySports = List.of(
                new CountrySport(null, countries.get(0), sports.get(0), 15, 25, 20), // USA - Swimming
                new CountrySport(null, countries.get(0), sports.get(1), 25, 20, 20), // USA - Basketball
                new CountrySport(null, countries.get(1), sports.get(2), 20, 15, 5),  // CHN - Table Tennis
                new CountrySport(null, countries.get(1), sports.get(3), 10, 25, 35), // CHN - Weightlifting
                new CountrySport(null, countries.get(2), sports.get(4), 25, 15, 20), // JPN - Judo
                new CountrySport(null, countries.get(2), sports.get(5), 10, 15, 20), // JPN - Wrestling
                new CountrySport(null, countries.get(3), sports.get(0), 20, 5, 15),  // AUS - Swimming
                new CountrySport(null, countries.get(3), sports.get(6), 10, 30, 15), // AUS - Cycling
                new CountrySport(null, countries.get(4), sports.get(6), 10, 10, 5),  // FRA - Cycling
                new CountrySport(null, countries.get(4), sports.get(7), 20, 10, 20), // FRA - Fencing
                new CountrySport(null, countries.get(5), sports.get(8), 20, 15, 5),  // NED - Rowing
                new CountrySport(null, countries.get(5), sports.get(9), 15, 15, 15), // NED - Sailing
                new CountrySport(null, countries.get(6), sports.get(8), 5, 10, 10),  // GBR - Rowing
                new CountrySport(null, countries.get(6), sports.get(10), 15, 10, 5), // GBR - Athletics
                new CountrySport(null, countries.get(7), sports.get(11), 15, 5, 10), // KOR - Taekwondo
                new CountrySport(null, countries.get(7), sports.get(4), 5, 10, 10),  // KOR - Judo
                new CountrySport(null, countries.get(8), sports.get(6), 10, 10, 5),  // ITA - Cycling
                new CountrySport(null, countries.get(8), sports.get(0), 5, 10, 10),  // ITA - Swimming
                new CountrySport(null, countries.get(9), sports.get(6), 10, 5, 5),   // GER - Cycling
                new CountrySport(null, countries.get(9), sports.get(12), 5, 10, 5),  // GER - Equestrian
                new CountrySport(null, countries.get(10), sports.get(8), 15, 15, 5), // NZL - Rowing
                new CountrySport(null, countries.get(11), sports.get(8), 10, 10, 10), // CAN - Rowing
                new CountrySport(null, countries.get(12), sports.get(13), 10, 10, 5), // UZB - Boxing
                new CountrySport(null, countries.get(13), sports.get(0), 10, 10, 0),  // HUN - Swimming
                new CountrySport(null, countries.get(14), sports.get(9), 10, 5, 10),  // ESP - Sailing
                new CountrySport(null, countries.get(15), sports.get(14), 10, 5, 5),  // SWE - Shooting
                new CountrySport(null, countries.get(16), sports.get(10), 10, 5, 0),  // KEN - Athletics
                new CountrySport(null, countries.get(17), sports.get(6), 5, 5, 5),    // NOR - Cycling
                new CountrySport(null, countries.get(18), sports.get(13), 5, 5, 0),   // IRL - Boxing
                new CountrySport(null, countries.get(19), sports.get(15), 5, 0, 5)    // BRA - Volleyball
        );
        countrySportRepository.saveAll(countrySports);

        addUser();
    }

    private void addUser() {
        User user1, user2, user3;

        user1 = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin"))
                .firstname("admin")
                .lastname("admin")
                .email("admin@admin.com")
                .enabled(true)
                .build();

        user2 = User.builder()
                .username("user")
                .password(passwordEncoder.encode("user"))
                .firstname("user")
                .lastname("user")
                .email("enabled@user.com")
                .enabled(true)
                .build();

        user3 = User.builder()
                .username("disableUser")
                .password(passwordEncoder.encode("disableUser"))
                .firstname("disableUser")
                .lastname("disableUser")
                .email("disableUser@user.com")
                .enabled(false)
                .build();

        user1.getRoles().add(Role.ROLE_USER);
        user1.getRoles().add(Role.ROLE_ADMIN);

        user2.getRoles().add(Role.ROLE_USER);
        user3.getRoles().add(Role.ROLE_USER);

        userRepository.save(user1);
        userRepository.save(user2);
        userRepository.save(user3);
    }
}
