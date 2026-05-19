package squ.com.teamscoringtable.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class team {
    private Integer teamId;
    private String teamName;
    private String continent;
    private Integer won;
    private Integer drawn;
    private Integer lost;


}
