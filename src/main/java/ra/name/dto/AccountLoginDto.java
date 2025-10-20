package ra.name.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AccountLoginDto {
    @NotBlank(message = "vui long khong de trong")
    private String username;
    @NotBlank(message = "vui long khong de trong")
    private String password;
}
