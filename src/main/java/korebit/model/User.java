package korebit.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "consumers")
@Table(name = "consumers")
public class User {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "name" , nullable = false, length = 50)
    private String name;
    @Column(name = "number_phone" , nullable = false, length = 11)
    private String numberPhone;
}
