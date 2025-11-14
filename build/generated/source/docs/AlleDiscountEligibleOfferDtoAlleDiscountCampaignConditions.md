

# AlleDiscountEligibleOfferDtoAlleDiscountCampaignConditions

Info if offer matches campaign requirements.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**meetsConditions** | **Boolean** | If true, offer matches campaign requirements and &#x60;violations&#x60; array will be empty. |  [optional] |
|**violations** | [**List&lt;AlleDiscountEligibleOfferDtoAlleDiscountCampaignConditionsViolationsInner&gt;**](AlleDiscountEligibleOfferDtoAlleDiscountCampaignConditionsViolationsInner.md) | Example violations:   - NOT_ENOUGH_STOCK - offer doesn’t meet the stock requirement.   - VAT_INVOICE_REQUIRED - offer doesn’t have vat invoice enabled.   - NOT_NEW_OFFER - offer’s condition is not new (e.g used).   - OFFER_PRICE_VERIFICATION_IN_PROGRESS - we are still gathering the information about the offer price. In this case the “basePrice” field should be set to null. |  [optional] |



