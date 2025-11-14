

# ListingResponseFiltersValues


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | Name of the option; for NUMERIC parameters - word indicating start or end of range (i.e. *from*, *to*). |  [optional] |
|**value** | **String** | Filter value. Should be used as query parameter value in the request. This can be:   - for MULTI and SINGLE parameters - a value identifier (e.g. KUJAWSKO_POMORSKIE option in location.province  filter),  - for other types - a value entered by user. |  [optional] |
|**idSuffix** | **String** | Suffix used as a second part of query parameter name to be used in the request (the first part is the filter ID). Applicable for NUMERIC values only. |  [optional] |
|**count** | **Integer** | Number of search results matching this filter value. |  [optional] |
|**selected** | **Boolean** | Indicates whether this filter value was used in the current request. |  [optional] |



