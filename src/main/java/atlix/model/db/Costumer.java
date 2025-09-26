package atlix.model.db;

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
@Table(name = "costumers")
public class Costumer {
    @Id
    private int id;
    private String name;
    private String email;
    private String password;
    private String address;
    private String phone;
    private String birthDate;
}
