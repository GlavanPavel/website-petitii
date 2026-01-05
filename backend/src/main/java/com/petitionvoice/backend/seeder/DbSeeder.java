package com.petitionvoice.backend.seeder;

import com.petitionvoice.backend.enums.PetitionState;
import com.petitionvoice.backend.enums.PetitionCategory;
import com.petitionvoice.backend.enums.Role;
import com.petitionvoice.backend.model.AddedPetition;
import com.petitionvoice.backend.model.User;
import com.petitionvoice.backend.model.UserDetails;
import com.petitionvoice.backend.repository.PetitionRepository;
import com.petitionvoice.backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Component
public class DbSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PetitionRepository petitionRepository;
    private final PasswordEncoder passwordEncoder;

    public DbSeeder(UserRepository userRepository, PetitionRepository petitionRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.petitionRepository = petitionRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        //Seeder user
        if(userRepository.count() == 0) {
            List<User> users = new ArrayList<>();

            User u1 = new User();
            u1.setFirst_name("Larisa");
            u1.setLast_name("Lisei");
            u1.setRole(Role.REGISTERED_USER);

            User u2 = new User();
            u2.setFirst_name("Sorin");
            u2.setLast_name("Albu");
            u2.setRole(Role.REGISTERED_USER);

            User u3 = new User();
            u3.setFirst_name("Andrei");
            u3.setLast_name("Duda");
            u3.setRole(Role.REGISTERED_USER);

            User u4 = new User();
            u4.setFirst_name("Pavel");
            u4.setLast_name("Glavan");
            u4.setRole(Role.REGISTERED_USER);

            users.add(u1);
            users.add(u2);
            users.add(u3);
            users.add(u4);

            //user details
            UserDetails ud1 = new UserDetails();
            ud1.setUser(u1);
            ud1.setEmail("larisa_lisei@gmail.com");
            ud1.setTelephone("0759373029");
            ud1.setPassword_hash(passwordEncoder.encode("larisa"));

            u1.setUserDetails(ud1);

            UserDetails ud2 = new UserDetails();
            ud2.setUser(u2);
            ud2.setEmail("sorin_albu@gmail.com");
            ud2.setTelephone("0758271345");
            ud2.setPassword_hash(passwordEncoder.encode("sorin"));

            u2.setUserDetails(ud2);

            UserDetails ud3 = new UserDetails();
            ud3.setUser(u3);
            ud3.setEmail("andrei_duda@gmail.com");
            ud3.setTelephone("0759028167");
            ud3.setPassword_hash(passwordEncoder.encode("andrei"));

            u3.setUserDetails(ud3);

            UserDetails ud4 = new UserDetails();
            ud4.setUser(u4);
            ud4.setEmail("pavel_glavan@gmail.com");
            ud4.setTelephone("0757232019");
            ud4.setPassword_hash(passwordEncoder.encode("pavel"));

            u4.setUserDetails(ud4);

            userRepository.saveAll(users);

        }

        //seeder petition
        if (petitionRepository.count() == 0) {

            List<User> users = userRepository.findAll();
            List<AddedPetition> petitions = new ArrayList<>();
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

            String[][] petitionData = new String[][]{
                    {"Save the local park", PetitionCategory.ENVIRONMENT.toString(), "Protect the park from construction.", "01-01-2025", "01-03-2026", "1000", "4"},
                    {"Support animal shelter", PetitionCategory.ANIMALS.toString(), "Help fund our local animal shelter.", "02-01-2025", "01-04-2026", "500", "2"},
                    {"Improve school libraries", PetitionCategory.EDUCATION.toString(), "Request better resources for school libraries.", "03-01-2025", "01-05-2026", "300", "3"},
                    {"Healthcare funding increase", PetitionCategory.HEALTHCARE.toString() , "Increase funding for public hospitals.", "04-01-2025", "01-06-2025", "1500", "1"},
                    {"Protect cultural heritage", PetitionCategory.CULTURE.toString(), "Preserve historical buildings.", "05-01-2025", "15-06-2026", "800", "2"},
                    {"Human Rights Awareness", PetitionCategory.HUMAN_RIGHTS.toString(), "Promote human rights education.", "06-01-2025", "01-07-2026", "600", "4"},
                    {"Clean the river", PetitionCategory.ENVIRONMENT.toString(), "Stop pollution in our local river.", "07-01-2025", "15-07-2026", "700", "1"},
                    {"Reduce plastic usage", PetitionCategory.ENVIRONMENT.toString(), "Encourage local businesses to reduce plastics.", "08-01-2025", "01-08-2026", "900", "2"},
                    {"Support local artists", PetitionCategory.CULTURE.toString(), "Funding for local art programs.", "09-01-2025", "15-08-2026", "400", "3"},
                    {"Protect endangered species", PetitionCategory.ANIMALS.toString(), "Save endangered animals from extinction.", "10-01-2025", "01-09-2026", "1200", "1"},
                    {"Equal pay campaign", PetitionCategory.HUMAN_RIGHTS.toString(), "Promote gender pay equality.", "11-01-2025", "15-09-2026", "1000", "2"},
                    {"Improve public transport", PetitionCategory.ENVIRONMENT.toString(), "Make public transport more efficient.", "12-01-2025", "01-10-2026", "1100", "3"},
                    {"Plant 1000 trees", PetitionCategory.ENVIRONMENT.toString(), "Increase green cover in city.", "13-01-2025", "15-10-2025", "1000", "1"},
                    {"Support mental health", PetitionCategory.HEALTHCARE.toString(), "Funding for mental health programs.", "14-01-2025", "01-11-2026", "800", "4"},
                    {"Reduce noise pollution", PetitionCategory.ENVIRONMENT.toString(), "Limit noise in residential areas.", "15-01-2025", "15-11-2026", "600", "3"},
                    {"Promote recycling", PetitionCategory.ENVIRONMENT.toString(), "Encourage household recycling.", "16-01-2025", "01-12-2026", "900", "1"},
                    {"Save local library", PetitionCategory.EDUCATION.toString(), "Prevent closure of local library.", "17-01-2025", "15-12-2026", "400", "2"},
                    {"Healthcare accessibility", PetitionCategory.HEALTHCARE.toString(), "Make healthcare more accessible.", "18-01-2025", "01-01-2026", "1200", "3"},
                    {"Protect wetlands", PetitionCategory.ENVIRONMENT.toString(), "Preserve wetlands near the city.", "19-01-2025", "15-01-2026", "700", "4"},
                    {"Animal adoption campaign", PetitionCategory.ANIMALS.toString(), "Encourage adoption of shelter pets.", "20-01-2025", "01-02-2026", "500", "2"},
                    {"Promote STEM education", PetitionCategory.EDUCATION.toString(), "Encourage STEM learning in schools.", "21-01-2025", "15-02-2026", "600", "3"},
                    {"Food for the homeless", PetitionCategory.HUMAN_RIGHTS.toString(), "Provide meals to homeless people.", "22-01-2025", "01-03-2026", "800", "1"},
                    {"Clean the beach", PetitionCategory.ENVIRONMENT.toString(), "Organize a beach cleanup campaign.", "23-01-2025", "15-03-2026", "400", "2"},
                    {"Protect rainforest", PetitionCategory.ENVIRONMENT.toString(), "Save local rainforest areas.", "24-01-2025", "01-04-2026", "1000", "3"},
                    {"Art in public spaces", PetitionCategory.CULTURE.toString(), "Install murals and art in public areas.", "24-01-2025", "15-04-2026", "300", "1"},
                    {"Vaccination awareness", PetitionCategory.HEALTHCARE.toString(), "Promote vaccination campaigns.", "26-01-2025", "01-05-2026", "1200", "4"},
                    {"Save endangered birds", PetitionCategory.ANIMALS.toString(), "Protect endangered bird species.", "27-01-2025", "15-05-2026", "600", "3"},
                    {"Promote reading habits", PetitionCategory.EDUCATION.toString(), "Encourage children to read more.", "28-01-2025", "01-06-2026", "500", "1"},
                    {"Clean the city park", PetitionCategory.ENVIRONMENT.toString(), "Remove litter and trash from park.", "29-01-2025", "15-06-2026", "400", "4"},
                    {"Support local musicians", PetitionCategory.CULTURE.toString(), "Funding for music events.", "30-01-2025", "01-07-2026", "300", "3"},
                    {"Protect rivers", PetitionCategory.ENVIRONMENT.toString(), "Prevent pollution in rivers.", "31-01-2025", "15-07-2026", "700", "1"},
                    {"Mental health for students", PetitionCategory.HEALTHCARE.toString(), "Provide counseling in schools.", "01-02-2025", "01-08-2026", "500", "2"},
                    {"Solar panels in schools", PetitionCategory.ENVIRONMENT.toString(), "Install solar panels in public schools.", "01-02-2025", "15-08-2026", "1000", "3"},
                    {"Support animal rights", PetitionCategory.ANIMALS.toString(), "Campaign against animal cruelty.", "03-02-2025", "01-09-2026", "600", "1"},
                    {"Cultural festival", PetitionCategory.CULTURE.toString(), "Organize annual cultural festival.", "04-02-2025", "15-09-2026", "300", "2"},
                    {"Education for all", PetitionCategory.EDUCATION.toString(), "Promote access to education.", "05-02-2025", "01-10-2026", "1200", "4"},
                    {"Clean air initiative", PetitionCategory.ENVIRONMENT.toString(), "Reduce air pollution in city.", "06-02-2025", "15-10-2026", "800", "1"},
                    {"Support local theater", PetitionCategory.CULTURE.toString(), "Funding for theater programs.", "07-02-2025", "01-11-2026", "400", "2"},
                    {"Healthcare for elderly", PetitionCategory.HEALTHCARE.toString(), "Improve healthcare for seniors.", "08-02-2025", "15-11-2026", "1000", "3"},
                    {"Animal rescue program", PetitionCategory.ANIMALS.toString(), "Support animal rescue operations.", "09-02-2025", "01-12-2026", "500", "4"},
                    {"School lunch improvements", PetitionCategory.EDUCATION.toString(), "Provide healthy meals for students.", "10-02-2025", "15-12-2026", "700", "2"},
                    {"Protect national parks", PetitionCategory.ENVIRONMENT.toString(), "Preserve natural parks.", "11-02-2025", "01-01-2027", "900", "3"},
                    {"Promote public libraries", PetitionCategory.EDUCATION.toString(), "Increase funding for public libraries.", "12-02-2025", "15-01-2027", "400", "1"},
                    {"Clean neighborhood streets", PetitionCategory.ENVIRONMENT.toString(), "Organize street cleaning events.", "13-02-2025", "01-02-2027", "300", "4"},
                    {"Support local museums", PetitionCategory.CULTURE.toString(), "Funding for museum programs.", "14-02-2025", "15-02-2027", "200", "3"},
                    {"Environmental awareness campaign", PetitionCategory.ENVIRONMENT.toString(), "Educate public about sustainability.", "15-02-2025", "01-03-2027", "500", "1"},
                    {"Reduce traffic congestion", PetitionCategory.ENVIRONMENT.toString(), "Implement traffic control measures.", "16-02-2025", "15-03-2027", "600", "4"},
                    {"Promote local crafts", PetitionCategory.CULTURE.toString(), "Support local handmade products.", "17-02-2025", "01-04-2027", "300", "3"},
                    {"Food safety awareness", PetitionCategory.HEALTHCARE.toString(), "Educate public about food safety.", "18-02-2025", "15-04-2027", "400", "1"},
                    {"Animal welfare week", PetitionCategory.ANIMALS.toString(), "Promote animal welfare campaigns.", "19-02-2025", "01-05-2027", "500", "2"},
                    {"School renovation program", PetitionCategory.EDUCATION.toString(), "Renovate old schools.", "20-02-2025", "15-05-2027", "1000", "3"},
                    {"Community garden initiative", PetitionCategory.ENVIRONMENT.toString(), "Create community gardens.", "21-02-2025", "01-06-2027", "300", "4"},
                    {"Support cultural exchange", PetitionCategory.CULTURE.toString(), "Organize cultural exchange programs.", "22-02-2025", "15-06-2027", "200", "2"},
                    {"Improve hospital facilities", PetitionCategory.HEALTHCARE.toString(), "Upgrade hospital equipment.", "23-02-2025", "01-07-2027", "1200", "3"},
                    {"Protect endangered forests", PetitionCategory.ENVIRONMENT.toString(), "Preserve forests from deforestation.", "04-02-2025", "15-07-2027", "1000", "1"},
                    {"Promote clean energy", PetitionCategory.ENVIRONMENT.toString(), "Support clean energy initiatives.", "25-02-2025", "01-08-2027", "900", "4"},
                    {"Support arts education", PetitionCategory.EDUCATION.toString(), "Funding for arts in schools.", "26-02-2025", "15-08-2027", "400", "3"},
                    {"Mental health awareness", PetitionCategory.HEALTHCARE.toString(), "Raise awareness about mental health.", "27-02-2025", "01-09-2027", "600", "1"},
                    {"Animal protection laws", PetitionCategory.ANIMALS.toString(), "Advocate for stricter animal laws.", "28-02-2025", "15-09-2027", "700", "2"},
                    {"Promote reading programs", PetitionCategory.EDUCATION.toString(), "Support reading clubs for children.", "01-03-2025", "01-10-2027", "500", "3"},
                    {"Clean rivers initiative", PetitionCategory.ENVIRONMENT.toString(), "Reduce river pollution.", "02-03-2025", "15-10-2027", "800", "1"},
                    {"Support local writers", PetitionCategory.CULTURE.toString(), "Funding for literary programs.", "03-03-2025", "01-11-2027", "200", "2"},
                    {"Healthcare awareness campaign", PetitionCategory.HEALTHCARE.toString(), "Educate about preventive care.", "04-03-2025", "15-11-2027", "500", "3"},
                    {"Protect endangered reptiles", PetitionCategory.ANIMALS.toString(), "Conservation for reptiles.", "05-03-2025", "01-12-2027", "400", "1"},
                    {"Support education for girls", PetitionCategory.EDUCATION.toString(), "Promote education access for girls.", "06-03-2025", "15-12-2027", "700", "2"},
                    {"Clean city parks initiative", PetitionCategory.ENVIRONMENT.toString(), "Organize clean-up events in parks.", "07-03-2025", "01-01-2028", "600", "4"},
                    {"Promote local music", PetitionCategory.CULTURE.toString(), "Support music events in the city.", "08-03-2025", "15-01-2028", "300", "1"},
                    {"Healthcare funding for children", PetitionCategory.HEALTHCARE.toString(), "Improve child healthcare funding.", "09-03-2025", "01-02-2028", "900", "4"},
                    {"Animal rescue volunteers", PetitionCategory.ANIMALS.toString(), "Encourage volunteering for rescues.", "10-03-2025", "15-02-2028", "500", "3"}
            };

            for (String[] row : petitionData) {
                AddedPetition petition = new AddedPetition();
                petition.setTitle(row[0]);
                petition.setCategory(row[1]);
                petition.setDescription(row[2]);
                petition.setCreation_date(sdf.parse(row[3]));
                petition.setExpiration_date(sdf.parse(row[4]));
                petition.setGoal(Integer.parseInt(row[5]));
                petition.setCount(0);
                petition.setFeedback("");
                petition.setState(PetitionState.APPROVED);
                int userIndex = Integer.parseInt(row[6]) - 1; //index in list starts from 0
                petition.setCreator(users.get(userIndex));

                petitions.add(petition);
            }

            petitionRepository.saveAll(petitions);
        }
    }
}
