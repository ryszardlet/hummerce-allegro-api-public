

# ProductOfferResponsePublication


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) | The publication status of the product assigned to the offer:  - &#x60;PROPOSED&#x60; - a new product proposal was created or an existing product in the review process was selected and assigned to the offer  - &#x60;LISTED&#x60; - a reviewed product from our database was identified and assigned to the offer  - &#x60;NOT_LISTED&#x60; - no new product proposal was created nor an existing product from database was assigned to the offer  - &#x60;REMOVED&#x60; - the product review was negative or the product was merged with another product. This means that the product will soon be removed from the offer and you can assign a correct product. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| PROPOSED | &quot;PROPOSED&quot; |
| LISTED | &quot;LISTED&quot; |
| NOT_LISTED | &quot;NOT_LISTED&quot; |
| REMOVED | &quot;REMOVED&quot; |



