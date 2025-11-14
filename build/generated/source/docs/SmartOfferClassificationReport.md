

# SmartOfferClassificationReport


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**classification** | [**SmartOfferClassificationReportClassification**](SmartOfferClassificationReportClassification.md) |  |  [optional] |
|**scheduledForReclassification** | **Boolean** | Indicates whether that particular offer is set to be reclassified in the next 24 hours |  [optional] |
|**smartDeliveryMethods** | [**List&lt;SmartDeliveryMethod&gt;**](SmartDeliveryMethod.md) | Delivery methods marked with Smart! label |  [optional] |
|**conditions** | [**List&lt;SmartOfferClassificationReportConditionsInner&gt;**](SmartOfferClassificationReportConditionsInner.md) | Set of conditions to be met in order for that particular offer to be Smart!. Each condition filters out improperly configured delivery methods or checks some offer attributes. Order of conditions matters. Please keep in mind that this is a **PREVIEW** of an offer classification if being conducted right now - actual classification is triggered only by attribute changes and as of now it cannot be manually done on demand. |  [optional] |



