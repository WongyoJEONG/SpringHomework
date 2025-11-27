package net.datasa.web3_1.dto;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class MemberDTO {
    @Id
    private String id;
    private String password;
    private String name;
    private String mobile;
}
