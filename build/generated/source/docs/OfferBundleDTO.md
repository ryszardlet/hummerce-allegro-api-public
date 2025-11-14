

# OfferBundleDTO


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Bundle ID. |  |
|**offers** | [**List&lt;BundledOfferDTO&gt;**](BundledOfferDTO.md) | Offers included in bundle. |  |
|**publication** | [**OfferBundleDTOPublication**](OfferBundleDTOPublication.md) |  |  |
|**discounts** | [**List&lt;BundleDiscountDTO&gt;**](BundleDiscountDTO.md) | Discounts on marketplaces. |  |
|**createdAt** | **OffsetDateTime** | When this bundle was created in &lt;a href&#x3D;\&quot;https://en.wikipedia.org/wiki/ISO_8601\&quot; target&#x3D;\&quot;_blank\&quot;&gt;ISO_8601&lt;/a&gt; format. |  |
|**createdBy** | [**CreatedByEnum**](#CreatedByEnum) | Who created this bundle. It is set to: &lt;ul&gt; &lt;li&gt; &#x60;USER&#x60; for all bundles created by seller on Allegro web page or via public API;&lt;/li&gt; &lt;li&gt; &#x60;ALLEGRO&#x60; when bundle was created &lt;a href&#x3D;\&quot;https://allegro.pl/dla-sprzedajacych/automatycznie-laczymy-wybrane-oferty-w-zestaw-K6VYllRgbs0\&quot; target&#x3D;\&quot;_blank\&quot;&gt;automatically&lt;/a&gt; by Allegro. &lt;/li&gt; &lt;/ul&gt; |  |



## Enum: CreatedByEnum

| Name | Value |
|---- | -----|
| USER | &quot;USER&quot; |
| ALLEGRO | &quot;ALLEGRO&quot; |



