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
@Table(name = "method_of_payment")
public class MethodOfPayment {
    @Id
    private int id;
    private int costumerId;
    private String type;
    private String number;
    private String expirationDate;
    private String cvv;
    private String name;
    private String bank;
}
