

# CustomerReturn


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**createdAt** | **OffsetDateTime** |  |  [optional] |
|**referenceNumber** | **String** |  |  [optional] |
|**orderId** | **String** |  |  [optional] |
|**buyer** | [**CustomerReturnBuyer**](CustomerReturnBuyer.md) |  |  [optional] |
|**items** | [**List&lt;CustomerReturnItem&gt;**](CustomerReturnItem.md) | List of returned items. |  [optional] |
|**refund** | [**CustomerReturnRefund**](CustomerReturnRefund.md) |  |  [optional] |
|**parcels** | [**List&lt;CustomerReturnReturnParcel&gt;**](CustomerReturnReturnParcel.md) | List of returned parcels. |  [optional] |
|**rejection** | [**CustomerReturnRejection**](CustomerReturnRejection.md) |  |  [optional] |
|**marketplaceId** | **String** | The marketplace ID where operation was made. |  [optional] |
|**status** | **String** | Current return timeline statuses. The allowed values are:   * CREATED - The return has been declared,   * DISPATCHED - The returned items have been dispatched,   * IN_TRANSIT - The returned items are in transit,   * DELIVERED - The returned items have been delivered,   * FINISHED - The payment has been refunded, return process is finished,   * FINISHED_APT - The payment has been refunded by Allegro Protect, return process is finished,   * REJECTED - The return has been rejected,   * COMMISSION_REFUND_CLAIMED - The sales commission refund (transaction rebate) application has been claimed,   * COMMISSION_REFUNDED - The sales commission was refunded,   * WAREHOUSE_DELIVERED - The returned items have been delivered to Allegro Warehouse,   * WAREHOUSE_VERIFICATION - The returned items are under verification. |  [optional] |



