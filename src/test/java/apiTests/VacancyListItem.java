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
public class VacancyListItem{

	@JsonProperty("isOwn")
	private boolean isOwn;

	@JsonProperty("salaryType")
	private String salaryType;

	@JsonProperty("employmentType")
	private String employmentType;

	@JsonProperty("workPeriodEnd")
	private String workPeriodEnd;

	@JsonProperty("isArchived")
	private boolean isArchived;

	@JsonProperty("isActive")
	private boolean isActive;

	@JsonProperty("uuid")
	private String uuid;

	@JsonProperty("categoryName")
	private String categoryName;

	@JsonProperty("createdAt")
	private String createdAt;

	@JsonProperty("realEstateUUID")
	private String realEstateUUID;

	@JsonProperty("isActiveBySubscription")
	private boolean isActiveBySubscription;

	@JsonProperty("workPeriodStart")
	private String workPeriodStart;

	@JsonProperty("realEstate")
	private RealEstate realEstate;

	@JsonProperty("position")
	private String position;

	@JsonProperty("updatedAt")
	private String updatedAt;

	@JsonProperty("salaryFrom")
	private int salaryFrom;
}