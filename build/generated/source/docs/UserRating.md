

# UserRating


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**answer** | [**Answer**](Answer.md) |  |  [optional] |
|**buyer** | [**User**](User.md) |  |  |
|**comment** | **String** | Buyer&#39;s text comment |  [optional] |
|**createdAt** | **String** | Creation datetime in ISO 8601 format |  |
|**editedAt** | **String** | Edition datetime in ISO 8601 format |  [optional] |
|**excludedFromAverageRates** | **Boolean** | If true this rating was not included in calculating average user rates |  [optional] |
|**excludedFromAverageRatesReason** | **String** | The reason why the rating was excluded from calculating average user rates. The message is translated based on the value of the \&quot;Accept-Language\&quot; header and exists only when the rating was excluded. |  [optional] |
|**id** | **String** | Rating id |  |
|**lastChangedAt** | **String** | Last change (creation or latest edition) datetime in ISO 8601 format |  [optional] |
|**order** | [**Order**](Order.md) |  |  [optional] |
|**rates** | [**Rates**](Rates.md) |  |  [optional] |
|**recommended** | **Boolean** | Whether buyer recommends the order |  |
|**removal** | [**Removal**](Removal.md) |  |  [optional] |



