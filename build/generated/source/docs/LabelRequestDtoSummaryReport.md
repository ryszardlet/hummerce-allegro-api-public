

# LabelRequestDtoSummaryReport

Set of parameters for creating extra labels with shipment summary report. If null then report will be omitted.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**placement** | [**PlacementEnum**](#PlacementEnum) | Selecting the generator behavior. Indicating where the reports are to be attached: all at the end of the file or separately after each label. |  |
|**fields** | [**List&lt;FieldsEnum&gt;**](#List&lt;FieldsEnum&gt;) | Not-empty list of fields printed on the report. |  |



## Enum: PlacementEnum

| Name | Value |
|---- | -----|
| LAST | &quot;LAST&quot; |
| EVERY | &quot;EVERY&quot; |



## Enum: List&lt;FieldsEnum&gt;

| Name | Value |
|---- | -----|
| WAYBILL | &quot;WAYBILL&quot; |
| ORDER_ID | &quot;ORDER_ID&quot; |
| BUYER_LOGIN | &quot;BUYER_LOGIN&quot; |
| ITEMS | &quot;ITEMS&quot; |
| DIMS_AND_WEIGHT | &quot;DIMS_AND_WEIGHT&quot; |
| ADD_LABEL_TEXT | &quot;ADD_LABEL_TEXT&quot; |
| NOTES_FOR_ORDER | &quot;NOTES_FOR_ORDER&quot; |
| REF_NUMBER | &quot;REF_NUMBER&quot; |
| COD | &quot;COD&quot; |
| INSURANCE | &quot;INSURANCE&quot; |



