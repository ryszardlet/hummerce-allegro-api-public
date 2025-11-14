

# ProductSetElementResponsiblePersonRequestResponsiblePerson

Reference to the responsible person configured using <a href=\"https://developer.allegro.pl/documentation#tag/Responsible-persons\">Responsible Persons API</a>. Provide either id or name - id will be used if both are provided. Setting this object to null will result in no responsible person assigned to this product.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Identifier of a responsible person. |  [optional] |
|**name** | **String** | Name of a responsible person. Note that this references name of the person object, not the name in their personal data section. |  [optional] |



