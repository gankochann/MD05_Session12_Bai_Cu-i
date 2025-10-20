package ra.name.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AccountDto {
    @NotBlank(message = "vui long khong de trong")
    private String username;
    @NotBlank(message = "vui long khong de trong")
    private String password;
    @NotBlank(message = "vui long khong de trong")
    private String phoneNumber;
    @NotBlank(message = "vui long khong de trong")
    private String fullName;

}
