

# LabelRequestDto


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**shipmentIds** | **List&lt;String&gt;** |  |  |
|**pageSize** | [**PageSizeEnum**](#PageSizeEnum) | Label page format. Only for PDF file. |  [optional] |
|**cutLine** | **Boolean** | Put additional cut lines. Only for PDF file with A4 size. |  [optional] |
|**summaryReport** | [**LabelRequestDtoSummaryReport**](LabelRequestDtoSummaryReport.md) |  |  [optional] |



## Enum: PageSizeEnum

| Name | Value |
|---- | -----|
| A4 | &quot;A4&quot; |
| A6 | &quot;A6&quot; |



