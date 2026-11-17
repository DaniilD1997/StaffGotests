package apiTests;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vacancies{

	@JsonProperty("quantity")
	private int quantity;

	@JsonProperty("vacancyList")
	private List<VacancyListItem> vacancyList;
}