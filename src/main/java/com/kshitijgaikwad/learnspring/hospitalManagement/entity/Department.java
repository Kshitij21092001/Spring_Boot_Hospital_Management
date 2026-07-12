package com.kshitijgaikwad.learnspring.hospitalManagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true,length=30)
    private String name;

    @OneToOne//department will own this
    private Doctor headDoctor;

    @ManyToMany
    @JoinTable(
            name="my_dpt_doctors",
            joinColumns = @JoinColumn(name="dpt_id"),
            inverseJoinColumns = @JoinColumn(name="doctor_id")
    )
    private Set<Doctor> doctors = new HashSet<>();// important to define this, coz when hibernate will try
                                                    //to fill this set, it shouldn't get NULL
}
