package atlix.model.db;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "consumers")
public class Consumer {
    @Id
    private int id;
    @Column(length = 40)
    private String name;
    @Column(length = 60, unique = true)
    private String email;
    @Column(length = 256)
    private String password;
}
