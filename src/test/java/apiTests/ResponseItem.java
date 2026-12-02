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
public class ResponseItem{

	@JsonProperty("createdAt")
	private String createdAt;

	@JsonProperty("name")
	private String name;

	@JsonProperty("uuid")
	private String uuid;

	@JsonProperty("parentUUID")
	private String parentUUID;

	@JsonProperty("updatedAt")
	private String updatedAt;
}