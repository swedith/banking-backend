package com.bank.account_service.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.bank.account_service.model.Account;
import com.bank.account_service.repository.AccountRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import com.bank.account_service.dto.AccountRequestDto;
import com.bank.account_service.dto.AccountResponseDto;
import com.bank.account_service.model.Account;
import com.bank.account_service.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bank.account_service.dto.AccountRequestDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.client.RestTemplate;


@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepository;

    public Account create(Account account) {
        return accountRepository.save(account);
    }

    public List<Account> getAll() {
        return accountRepository.findAll();
    }

    public Optional<Account> getById(Long id) {
        return accountRepository.findById(id);
    }

    public List<Account> getByCustomerId(Long customerId) {
        return accountRepository.findByCustomerId(customerId);
    }

    public void delete(Long id) {
        accountRepository.deleteById(id);
    }

    public static class CustomerResponseDto {
        private Long customerId;
        private String name;
        private String email;
        private String mobile;

        public Long getCustomerId() {
            return customerId;
        }

        public void setCustomerId(Long customerId) {
            this.customerId = customerId;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }

    public AccountResponseDto createAccount(AccountRequestDto dto) {
        Account account = new Account();
        account.setCustomerId(dto.getCustomerId());
        account.setBalance(dto.getBalance());
        account.setAccountType(dto.getAccountType());

        Account saved = accountRepository.save(account);
        return toResponseDto(saved);
    }

    public AccountResponseDto getAccount(Long id) {
        Optional<Account> optional = accountRepository.findById(id);
        return optional.map(this::toResponseDto).orElse(null);
    }

    private AccountResponseDto toResponseDto(Account account) {
        AccountResponseDto dto = new AccountResponseDto();
        dto.setId(account.getId());
        dto.setCustomerId(account.getCustomerId());
        dto.setBalance(account.getBalance());
        dto.setAccountType(account.getAccountType());
        return dto;
    }

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

//    @KafkaListener(topics = "customer-created", groupId = "account-service")
//    public void handleCustomerCreated(AccountRequestDto event) {
//        // Create Account entity and save to DB
//        Account account = new Account();
//        account.setCustomerId(event.getCustomerId());
//        account.setAccountNumber(generateAccountNumber());
//        account.setAccountType("SAVINGS"); // or event.getAccountType() if desired
//        account.setBalance(BigDecimal.ZERO);
//        Account savedAccount = accountRepository.save(account);
//
////        // Build AccountRequestDto for downstream event
////        AccountRequestDto accountDto = new AccountRequestDto();
////        accountDto.setCustomerId(savedAccount.getCustomerId());
////        accountDto.setBalance(savedAccount.getBalance());
////        accountDto.setAccountType(savedAccount.getAccountType());
//
//        // Publish AccountRequestDto to "account-created" topic
////        kafkaTemplate.send("account-created", accountDto);
//        System.out.println("Received customer creation event for email: " + customer.getEmail());
//        String email = fetchCustomerEmail(customerId);
//
//
//
//        SimpleMailMessage mail = new SimpleMailMessage();
//        mail.setFrom(senderMail);
//        mail.setTo(email);
//        mail.setSubject("Your Account Has Been Created");
//        mail.setText("Dear Customer, your new account has been created");
//    }

    private String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis();
    }

    @Autowired
    private RestTemplate restTemplate;




    @Autowired
    ObjectMapper objectMapper;

    private final JavaMailSender mailSender;

    public AccountService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }



//    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String senderMail;
    @KafkaListener(topics = "customer-created", groupId = "email-service")
    public void sendAccountCreationEmail(String eventJson) {

        System.out.println("msg recived : "+eventJson);


        try {
            // Deserialize the event JSON string to your DTO
            CustomerResponseDto customer = objectMapper.readValue(eventJson, CustomerResponseDto.class);
            Account account = new Account();
            account.setCustomerId(customer.getCustomerId());
            account.setAccountNumber(generateAccountNumber());
            account.setAccountType("SAVINGS"); // or event.getAccountType() if desired
            account.setBalance(BigDecimal.ZERO);
            Account savedAccount = accountRepository.save(account);
            Long customerId = customer.getCustomerId();
            // Process the customer, for example:
            System.out.println("Received customer creation event for email: " + customer.getEmail());
            String email = customer.getEmail();



            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setFrom(senderMail);
            mail.setTo(email);
            mail.setSubject("Your Account Has Been Created");
            mail.setText("Dear Customer, your new account has been created");
            mailSender.send(mail);


            // Add your business logic here...

        } catch (Exception e) {
            // Proper error handling/logging
            e.printStackTrace();
        }

        // You can also include account number or balance in your email as needed

    }



}
