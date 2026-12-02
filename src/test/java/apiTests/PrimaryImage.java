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
public class PrimaryImage{

	@JsonProperty("data")
	private String data;

	@JsonProperty("name")
	private String name;

	@JsonProperty("width")
	private int width;

	@JsonProperty("index")
	private int index;

	@JsonProperty("contentType")
	private String contentType;

	@JsonProperty("key")
	private String key;

	@JsonProperty("height")
	private int height;
}