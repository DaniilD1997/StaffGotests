package apiTests;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RealEstate{

	@JsonProperty("primaryImage")
	private PrimaryImage primaryImage;

	@JsonProperty("city")
	private String city;

	@JsonProperty("street")
	private String street;

	@JsonProperty("name")
	private String name;

	@JsonProperty("houseNumber")
	private String houseNumber;

	@JsonProperty("type")
	private Type type;

	@JsonProperty("uuid")
	private String uuid;

	@JsonProperty("primaryImageLink")
	private String primaryImageLink;
}