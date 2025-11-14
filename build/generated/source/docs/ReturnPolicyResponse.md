

# ReturnPolicyResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | The ID of the return policy definition. |  |
|**seller** | [**Seller**](Seller.md) |  |  |
|**name** | **String** | Return policy name. |  |
|**availability** | [**ReturnPolicyAvailability**](ReturnPolicyAvailability.md) |  |  |
|**withdrawalPeriod** | **String** | Period in ISO 8601 format. Can be null if availability range is &#39;DISABLED&#39;. |  [optional] |
|**returnCost** | [**ReturnPolicyReturnCost**](ReturnPolicyReturnCost.md) |  |  [optional] |
|**address** | [**ReturnPolicyAddress**](ReturnPolicyAddress.md) |  |  [optional] |
|**contact** | [**ReturnPolicyContact**](ReturnPolicyContact.md) |  |  [optional] |
|**options** | [**ReturnPolicyOptions**](ReturnPolicyOptions.md) |  |  [optional] |



