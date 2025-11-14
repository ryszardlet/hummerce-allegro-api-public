

# TurnoverDiscountDefinitionDto

Turnover discount definition.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**cumulatingFromDate** | **LocalDate** | First day of cumulating turnover against definition. |  [optional] |
|**cumulatingToDate** | **LocalDate** | First day when cumulating turnover against definition is no longer happening. If empty - cumulating turnover will be continued indefinitely. |  [optional] |
|**spendingFromDate** | **LocalDate** | First day of applying discount from this definition based on cumulated turnover. |  [optional] |
|**spendingToDate** | **LocalDate** | First day when applying discount from definition is no longer happening. If empty - applying discount will be continued indefinitely. |  [optional] |
|**createdAt** | **OffsetDateTime** | Creation date of the definition. |  [optional] |
|**updatedAt** | **OffsetDateTime** | Last update date of the definition. |  [optional] |
|**thresholds** | [**List&lt;TurnoverDiscountThresholdDto&gt;**](TurnoverDiscountThresholdDto.md) | Turnover discount thresholds. |  [optional] |



