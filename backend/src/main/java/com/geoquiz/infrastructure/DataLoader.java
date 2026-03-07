package com.geoquiz.infrastructure;

import com.geoquiz.domain.geography.model.Country;
import com.geoquiz.domain.geography.repository.CountryRepository;
import com.geoquiz.domain.geography.valueobject.Capital;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements ApplicationRunner {

    private final CountryRepository countryRepository;

    public DataLoader(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        loadAfrica();
        loadAsia();
        loadEurope();
        loadNorthAmerica();
        loadSouthAmerica();
        loadOceania();
    }

    private void save(String code, String name, String capital, Continent continent) {
        countryRepository.save(new Country(
                new CountryCode(code),
                new GeoName(name),
                new Capital(new GeoName(capital)),
                continent
        ));
    }

    private void loadAfrica() {
        save("DZ", "Algeria", "Algiers", Continent.AFRICA);
        save("AO", "Angola", "Luanda", Continent.AFRICA);
        save("BJ", "Benin", "Porto-Novo", Continent.AFRICA);
        save("BW", "Botswana", "Gaborone", Continent.AFRICA);
        save("BF", "Burkina Faso", "Ouagadougou", Continent.AFRICA);
        save("BI", "Burundi", "Gitega", Continent.AFRICA);
        save("CM", "Cameroon", "Yaoundé", Continent.AFRICA);
        save("CF", "Central African Republic", "Bangui", Continent.AFRICA);
        save("TD", "Chad", "N'Djamena", Continent.AFRICA);
        save("KM", "Comoros", "Moroni", Continent.AFRICA);
        save("CD", "Democratic Republic of the Congo", "Kinshasa", Continent.AFRICA);
        save("CG", "Republic of the Congo", "Brazzaville", Continent.AFRICA);
        save("CI", "Côte d'Ivoire", "Yamoussoukro", Continent.AFRICA);
        save("DJ", "Djibouti", "Djibouti", Continent.AFRICA);
        save("EG", "Egypt", "Cairo", Continent.AFRICA);
        save("GQ", "Equatorial Guinea", "Malabo", Continent.AFRICA);
        save("ER", "Eritrea", "Asmara", Continent.AFRICA);
        save("SZ", "Eswatini", "Mbabane", Continent.AFRICA);
        save("ET", "Ethiopia", "Addis Ababa", Continent.AFRICA);
        save("GA", "Gabon", "Libreville", Continent.AFRICA);
        save("GM", "Gambia", "Banjul", Continent.AFRICA);
        save("GH", "Ghana", "Accra", Continent.AFRICA);
        save("GN", "Guinea", "Conakry", Continent.AFRICA);
        save("GW", "Guinea-Bissau", "Bissau", Continent.AFRICA);
        save("KE", "Kenya", "Nairobi", Continent.AFRICA);
        save("LS", "Lesotho", "Maseru", Continent.AFRICA);
        save("LR", "Liberia", "Monrovia", Continent.AFRICA);
        save("LY", "Libya", "Tripoli", Continent.AFRICA);
        save("MG", "Madagascar", "Antananarivo", Continent.AFRICA);
        save("MW", "Malawi", "Lilongwe", Continent.AFRICA);
        save("ML", "Mali", "Bamako", Continent.AFRICA);
        save("MR", "Mauritania", "Nouakchott", Continent.AFRICA);
        save("MU", "Mauritius", "Port Louis", Continent.AFRICA);
        save("MA", "Morocco", "Rabat", Continent.AFRICA);
        save("MZ", "Mozambique", "Maputo", Continent.AFRICA);
        save("NA", "Namibia", "Windhoek", Continent.AFRICA);
        save("NE", "Niger", "Niamey", Continent.AFRICA);
        save("NG", "Nigeria", "Abuja", Continent.AFRICA);
        save("RW", "Rwanda", "Kigali", Continent.AFRICA);
        save("SN", "Senegal", "Dakar", Continent.AFRICA);
        save("SC", "Seychelles", "Victoria", Continent.AFRICA);
        save("SL", "Sierra Leone", "Freetown", Continent.AFRICA);
        save("SO", "Somalia", "Mogadishu", Continent.AFRICA);
        save("ZA", "South Africa", "Pretoria", Continent.AFRICA);
        save("SS", "South Sudan", "Juba", Continent.AFRICA);
        save("SD", "Sudan", "Khartoum", Continent.AFRICA);
        save("TZ", "Tanzania", "Dodoma", Continent.AFRICA);
        save("TG", "Togo", "Lomé", Continent.AFRICA);
        save("TN", "Tunisia", "Tunis", Continent.AFRICA);
        save("UG", "Uganda", "Kampala", Continent.AFRICA);
        save("ZM", "Zambia", "Lusaka", Continent.AFRICA);
        save("ZW", "Zimbabwe", "Harare", Continent.AFRICA);
    }

    private void loadAsia() {
        save("AF", "Afghanistan", "Kabul", Continent.ASIA);
        save("AM", "Armenia", "Yerevan", Continent.ASIA);
        save("AZ", "Azerbaijan", "Baku", Continent.ASIA);
        save("BH", "Bahrain", "Manama", Continent.ASIA);
        save("BD", "Bangladesh", "Dhaka", Continent.ASIA);
        save("BT", "Bhutan", "Thimphu", Continent.ASIA);
        save("BN", "Brunei", "Bandar Seri Begawan", Continent.ASIA);
        save("KH", "Cambodia", "Phnom Penh", Continent.ASIA);
        save("CN", "China", "Beijing", Continent.ASIA);
        save("CY", "Cyprus", "Nicosia", Continent.ASIA);
        save("GE", "Georgia", "Tbilisi", Continent.ASIA);
        save("IN", "India", "New Delhi", Continent.ASIA);
        save("ID", "Indonesia", "Jakarta", Continent.ASIA);
        save("IR", "Iran", "Tehran", Continent.ASIA);
        save("IQ", "Iraq", "Baghdad", Continent.ASIA);
        save("IL", "Israel", "Jerusalem", Continent.ASIA);
        save("JP", "Japan", "Tokyo", Continent.ASIA);
        save("JO", "Jordan", "Amman", Continent.ASIA);
        save("KZ", "Kazakhstan", "Astana", Continent.ASIA);
        save("KW", "Kuwait", "Kuwait City", Continent.ASIA);
        save("KG", "Kyrgyzstan", "Bishkek", Continent.ASIA);
        save("LA", "Laos", "Vientiane", Continent.ASIA);
        save("LB", "Lebanon", "Beirut", Continent.ASIA);
        save("MY", "Malaysia", "Kuala Lumpur", Continent.ASIA);
        save("MV", "Maldives", "Malé", Continent.ASIA);
        save("MN", "Mongolia", "Ulaanbaatar", Continent.ASIA);
        save("MM", "Myanmar", "Naypyidaw", Continent.ASIA);
        save("NP", "Nepal", "Kathmandu", Continent.ASIA);
        save("KP", "North Korea", "Pyongyang", Continent.ASIA);
        save("OM", "Oman", "Muscat", Continent.ASIA);
        save("PK", "Pakistan", "Islamabad", Continent.ASIA);
        save("PH", "Philippines", "Manila", Continent.ASIA);
        save("QA", "Qatar", "Doha", Continent.ASIA);
        save("SA", "Saudi Arabia", "Riyadh", Continent.ASIA);
        save("SG", "Singapore", "Singapore", Continent.ASIA);
        save("KR", "South Korea", "Seoul", Continent.ASIA);
        save("LK", "Sri Lanka", "Sri Jayawardenepura Kotte", Continent.ASIA);
        save("SY", "Syria", "Damascus", Continent.ASIA);
        save("TJ", "Tajikistan", "Dushanbe", Continent.ASIA);
        save("TH", "Thailand", "Bangkok", Continent.ASIA);
        save("TL", "Timor-Leste", "Dili", Continent.ASIA);
        save("TR", "Turkey", "Ankara", Continent.ASIA);
        save("TM", "Turkmenistan", "Ashgabat", Continent.ASIA);
        save("AE", "United Arab Emirates", "Abu Dhabi", Continent.ASIA);
        save("UZ", "Uzbekistan", "Tashkent", Continent.ASIA);
        save("VN", "Vietnam", "Hanoi", Continent.ASIA);
        save("YE", "Yemen", "Sanaa", Continent.ASIA);
    }

    private void loadEurope() {
        save("AL", "Albania", "Tirana", Continent.EUROPE);
        save("AD", "Andorra", "Andorra la Vella", Continent.EUROPE);
        save("AT", "Austria", "Vienna", Continent.EUROPE);
        save("BY", "Belarus", "Minsk", Continent.EUROPE);
        save("BE", "Belgium", "Brussels", Continent.EUROPE);
        save("BA", "Bosnia and Herzegovina", "Sarajevo", Continent.EUROPE);
        save("BG", "Bulgaria", "Sofia", Continent.EUROPE);
        save("HR", "Croatia", "Zagreb", Continent.EUROPE);
        save("CZ", "Czech Republic", "Prague", Continent.EUROPE);
        save("DK", "Denmark", "Copenhagen", Continent.EUROPE);
        save("EE", "Estonia", "Tallinn", Continent.EUROPE);
        save("FI", "Finland", "Helsinki", Continent.EUROPE);
        save("FR", "France", "Paris", Continent.EUROPE);
        save("DE", "Germany", "Berlin", Continent.EUROPE);
        save("GR", "Greece", "Athens", Continent.EUROPE);
        save("HU", "Hungary", "Budapest", Continent.EUROPE);
        save("IS", "Iceland", "Reykjavik", Continent.EUROPE);
        save("IE", "Ireland", "Dublin", Continent.EUROPE);
        save("IT", "Italy", "Rome", Continent.EUROPE);
        save("LV", "Latvia", "Riga", Continent.EUROPE);
        save("LI", "Liechtenstein", "Vaduz", Continent.EUROPE);
        save("LT", "Lithuania", "Vilnius", Continent.EUROPE);
        save("LU", "Luxembourg", "Luxembourg City", Continent.EUROPE);
        save("MT", "Malta", "Valletta", Continent.EUROPE);
        save("MD", "Moldova", "Chisinau", Continent.EUROPE);
        save("MC", "Monaco", "Monaco", Continent.EUROPE);
        save("ME", "Montenegro", "Podgorica", Continent.EUROPE);
        save("NL", "Netherlands", "Amsterdam", Continent.EUROPE);
        save("MK", "North Macedonia", "Skopje", Continent.EUROPE);
        save("NO", "Norway", "Oslo", Continent.EUROPE);
        save("PL", "Poland", "Warsaw", Continent.EUROPE);
        save("PT", "Portugal", "Lisbon", Continent.EUROPE);
        save("RO", "Romania", "Bucharest", Continent.EUROPE);
        save("RU", "Russia", "Moscow", Continent.EUROPE);
        save("SM", "San Marino", "San Marino", Continent.EUROPE);
        save("RS", "Serbia", "Belgrade", Continent.EUROPE);
        save("SK", "Slovakia", "Bratislava", Continent.EUROPE);
        save("SI", "Slovenia", "Ljubljana", Continent.EUROPE);
        save("ES", "Spain", "Madrid", Continent.EUROPE);
        save("SE", "Sweden", "Stockholm", Continent.EUROPE);
        save("CH", "Switzerland", "Bern", Continent.EUROPE);
        save("UA", "Ukraine", "Kyiv", Continent.EUROPE);
        save("GB", "United Kingdom", "London", Continent.EUROPE);
        save("VA", "Vatican City", "Vatican City", Continent.EUROPE);
    }

    private void loadNorthAmerica() {
        save("AG", "Antigua and Barbuda", "Saint John's", Continent.NORTH_AMERICA);
        save("BS", "Bahamas", "Nassau", Continent.NORTH_AMERICA);
        save("BB", "Barbados", "Bridgetown", Continent.NORTH_AMERICA);
        save("BZ", "Belize", "Belmopan", Continent.NORTH_AMERICA);
        save("CA", "Canada", "Ottawa", Continent.NORTH_AMERICA);
        save("CR", "Costa Rica", "San José", Continent.NORTH_AMERICA);
        save("CU", "Cuba", "Havana", Continent.NORTH_AMERICA);
        save("DM", "Dominica", "Roseau", Continent.NORTH_AMERICA);
        save("DO", "Dominican Republic", "Santo Domingo", Continent.NORTH_AMERICA);
        save("SV", "El Salvador", "San Salvador", Continent.NORTH_AMERICA);
        save("GD", "Grenada", "Saint George's", Continent.NORTH_AMERICA);
        save("GT", "Guatemala", "Guatemala City", Continent.NORTH_AMERICA);
        save("HT", "Haiti", "Port-au-Prince", Continent.NORTH_AMERICA);
        save("HN", "Honduras", "Tegucigalpa", Continent.NORTH_AMERICA);
        save("JM", "Jamaica", "Kingston", Continent.NORTH_AMERICA);
        save("MX", "Mexico", "Mexico City", Continent.NORTH_AMERICA);
        save("NI", "Nicaragua", "Managua", Continent.NORTH_AMERICA);
        save("PA", "Panama", "Panama City", Continent.NORTH_AMERICA);
        save("KN", "Saint Kitts and Nevis", "Basseterre", Continent.NORTH_AMERICA);
        save("LC", "Saint Lucia", "Castries", Continent.NORTH_AMERICA);
        save("VC", "Saint Vincent and the Grenadines", "Kingstown", Continent.NORTH_AMERICA);
        save("TT", "Trinidad and Tobago", "Port of Spain", Continent.NORTH_AMERICA);
        save("US", "United States", "Washington D.C.", Continent.NORTH_AMERICA);
    }

    private void loadSouthAmerica() {
        save("AR", "Argentina", "Buenos Aires", Continent.SOUTH_AMERICA);
        save("BO", "Bolivia", "Sucre", Continent.SOUTH_AMERICA);
        save("BR", "Brazil", "Brasilia", Continent.SOUTH_AMERICA);
        save("CL", "Chile", "Santiago", Continent.SOUTH_AMERICA);
        save("CO", "Colombia", "Bogota", Continent.SOUTH_AMERICA);
        save("EC", "Ecuador", "Quito", Continent.SOUTH_AMERICA);
        save("GY", "Guyana", "Georgetown", Continent.SOUTH_AMERICA);
        save("PY", "Paraguay", "Asuncion", Continent.SOUTH_AMERICA);
        save("PE", "Peru", "Lima", Continent.SOUTH_AMERICA);
        save("SR", "Suriname", "Paramaribo", Continent.SOUTH_AMERICA);
        save("UY", "Uruguay", "Montevideo", Continent.SOUTH_AMERICA);
        save("VE", "Venezuela", "Caracas", Continent.SOUTH_AMERICA);
    }

    private void loadOceania() {
        save("AU", "Australia", "Canberra", Continent.OCEANIA);
        save("FJ", "Fiji", "Suva", Continent.OCEANIA);
        save("KI", "Kiribati", "South Tarawa", Continent.OCEANIA);
        save("MH", "Marshall Islands", "Majuro", Continent.OCEANIA);
        save("FM", "Micronesia", "Palikir", Continent.OCEANIA);
        save("NR", "Nauru", "Yaren", Continent.OCEANIA);
        save("NZ", "New Zealand", "Wellington", Continent.OCEANIA);
        save("PW", "Palau", "Ngerulmud", Continent.OCEANIA);
        save("PG", "Papua New Guinea", "Port Moresby", Continent.OCEANIA);
        save("WS", "Samoa", "Apia", Continent.OCEANIA);
        save("SB", "Solomon Islands", "Honiara", Continent.OCEANIA);
        save("TO", "Tonga", "Nukualofa", Continent.OCEANIA);
        save("TV", "Tuvalu", "Funafuti", Continent.OCEANIA);
        save("VU", "Vanuatu", "Port Vila", Continent.OCEANIA);
    }
}
