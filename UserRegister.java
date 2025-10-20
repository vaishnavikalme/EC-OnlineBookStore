package com.nt.Entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="OnlineBookStore2")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegister {
 @Id
 @GeneratedValue(strategy = GenerationType.AUTO)
 private long id;

 @Column(name="FirstName")
 private String FirstName;
 @Column(name="LastName")
 private String LastName;
 @Column(name="Password")
 private String Password;
 @Column(name="email")
 private String email;
 @Column(name="ContactId")
 private long ContactId;

}
