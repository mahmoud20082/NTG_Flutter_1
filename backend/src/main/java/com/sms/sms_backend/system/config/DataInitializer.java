package com.sms.sms_backend.system.config;

import com.sms.sms_backend.auth.entity.Role;
import com.sms.sms_backend.auth.entity.RoleName;
import com.sms.sms_backend.auth.entity.User;
import com.sms.sms_backend.auth.repository.RoleRepository;
import com.sms.sms_backend.auth.repository.UserRepository;
import com.sms.sms_backend.student.entity.Parent;
import com.sms.sms_backend.student.entity.Student;
import com.sms.sms_backend.student.entity.StudentParent;
import com.sms.sms_backend.student.repository.ParentRepository;
import com.sms.sms_backend.student.repository.StudentParentRepository;
import com.sms.sms_backend.student.repository.StudentRepository;
import com.sms.sms_backend.system.entity.Admin;
import com.sms.sms_backend.system.repository.AdminRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Component
public class DataInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);
    private static final String DEMO_PASSWORD = "password123";

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final AdminRepository adminRepository;
    private final StudentRepository studentRepository;
    private final ParentRepository parentRepository;
    private final StudentParentRepository studentParentRepository;
    private final DatabaseDefaults databaseDefaults;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
            UserRepository userRepository,
            RoleRepository roleRepository,
            AdminRepository adminRepository,
            StudentRepository studentRepository,
            ParentRepository parentRepository,
            StudentParentRepository studentParentRepository,
            DatabaseDefaults databaseDefaults,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.adminRepository = adminRepository;
        this.studentRepository = studentRepository;
        this.parentRepository = parentRepository;
        this.studentParentRepository = studentParentRepository;
        this.databaseDefaults = databaseDefaults;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (userRepository.count() > 0) {
            return;
        }

        log.info("Empty database detected. Seeding demo roles and accounts...");

        Role adminRole = saveRole(RoleName.ADMIN, "System Administrator");
        Role studentRole = saveRole(RoleName.STUDENT, "Student");

        User adminUser = saveUser("admin", "admin@school.com", "System", "Admin", "1234567890", adminRole);
        Admin admin = new Admin();
        admin.setUser(adminUser);
        admin.setDepartment("IT");
        adminRepository.save(admin);

        User studentUser = saveUser("student", "student@school.com", "Demo", "Student", "1112223333", studentRole);
        Student student = new Student();
        student.setUser(studentUser);
        student.setEnrollmentDate(LocalDate.now());
        student.setAcademicYear("2025-2026");
        student.setClassName("Class A");
        student.setGovernorate("Cairo");
        student.setParentPhone("1112223333");
        student.setFatherNationalId("12345678901234");
        student.setMotherNationalId("12345678901235");
        student.setDocumentsJson("{}");

        com.sms.sms_backend.academic.entity.SchoolGrade grade = new com.sms.sms_backend.academic.entity.SchoolGrade();
        grade.setId(databaseDefaults.defaultGradeId());
        student.setGrade(grade);

        com.sms.sms_backend.academic.entity.AcademicTerm term = new com.sms.sms_backend.academic.entity.AcademicTerm();
        term.setId(databaseDefaults.defaultTermId());
        student.setCurrentTerm(term);

        student = studentRepository.save(student);

        Parent parent = new Parent();
        parent.setFullName("Demo Parent");
        parent.setEmail("parent@school.com");
        parent.setPhone("1112223333");
        parent.setAddress("Cairo, Egypt");
        parent = parentRepository.save(parent);

        StudentParent link = new StudentParent();
        link.setStudent(student);
        link.setParent(parent);
        link.setRelation("FATHER");
        studentParentRepository.save(link);

        log.info("Demo accounts ready: admin / student (password: {})", DEMO_PASSWORD);
    }

    private Role saveRole(RoleName name, String description) {
        return roleRepository.findByName(name)
                .orElseGet(() -> roleRepository.save(new Role(null, name, description)));
    }

    private User saveUser(
            String username,
            String email,
            String firstName,
            String lastName,
            String phone,
            Role role) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(DEMO_PASSWORD));
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setPhone(phone);
        user.setStatus("ACTIVE");
        user.setRole(role);
        return userRepository.save(user);
    }
}
