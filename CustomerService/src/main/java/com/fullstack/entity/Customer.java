package com.fullstack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Range;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "CUSTOMER")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long custID;

    @Size(min = 2, message = "Customer Name must content 2 character")
    private String custName;

    @NotBlank
    private String custAddress;

    private LocalDate custDOB;

    @Column(unique = true)
    @Range(min = 1000000000, max = 9999999999L, message = "customer Contact number must content 10 digit")
    private long custContactNumber;


    @Email
    @Column(unique = true)
    private String custEmailID;

    @NotBlank
    @Size(min = 4, message = "Password content minimum 4 character")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@$!%*?&]).{8,}$",
            message = "Password must contain at least one uppercase letter, one number, and one special symbol."
    )
    private String custPass;

    private String custGender;

    private long orderID;

    private long productID;
}
