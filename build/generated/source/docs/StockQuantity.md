

# StockQuantity

Represents stock quantity.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**available** | **BigDecimal** | A number of items in a warehouse available for sale. The amount is taken from the current active offer, or in case there is no active offer, it shows the amount that will be available on offer after it will have been created. |  [optional] |
|**onOrder** | **BigDecimal** | A number of items already bought but not shipped. These are items in unpaid and paid orders that waiting for courier pickup. |  [optional] |
|**onHold** | **BigDecimal** | A number of items in a warehouse not available for sale (e.g. due to damage). |  [optional] |



