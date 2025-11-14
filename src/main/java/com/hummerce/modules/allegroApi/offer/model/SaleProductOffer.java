package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Map;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SaleProductOffer {
	@JsonProperty("productSet")
	private List<ProductSetItem> productSet;

	@JsonProperty("b2b")
	private B2B b2b;

	@JsonProperty("attachments")
	private List<Attachment> attachments;

	@JsonProperty("fundraisingCampaign")
	private NamedEntity fundraisingCampaign;

	@JsonProperty("additionalServices")
	private NamedEntity additionalServices;

	@JsonProperty("stock")
	@NotNull
	private Stock stock;

	@JsonProperty("delivery")
	private Delivery delivery;

	@JsonProperty("publication")
	private Publication publication;

	@JsonProperty("additionalMarketplaces")
	private Map<String, AdditionalMarketplace> additionalMarketplaces;

	@JsonProperty("compatibilityList")
	private CompatibilityList compatibilityList;

	@JsonProperty("language")
	private String language;

	@JsonProperty("category")
	private Category category;

	@JsonProperty("parameters")
	private List<Parameter> parameters;

	@JsonProperty("afterSalesServices")
	private AfterSalesServices afterSalesServices;

	@JsonProperty("sizeTable")
	private NamedEntity sizeTable;

	@JsonProperty("contact")
	private NamedEntity contact;

	@JsonProperty("discounts")
	private Discounts discounts;

	@JsonProperty("name")
	private String name;

	@JsonProperty("payments")
	private Payments payments;

	@JsonProperty("sellingMode")
	private SellingMode sellingMode;

	@JsonProperty("location")
	private Location location;

	@JsonProperty("images")
	private List<String> images;

	@JsonProperty("description")
	private Description description;

	@JsonProperty("external")
	private External external;

	@JsonProperty("taxSettings")
	private TaxSettings taxSettings;

	@JsonProperty("messageToSellerSettings")
	private MessageToSellerSettings messageToSellerSettings;

	public List<ProductSetItem> getProductSet() {
		return productSet;
	}

	public void setProductSet(List<ProductSetItem> productSet) {
		this.productSet = productSet;
	}

	public B2B getB2b() {
		return b2b;
	}

	public void setB2b(B2B b2b) {
		this.b2b = b2b;
	}

	public List<Attachment> getAttachments() {
		return attachments;
	}

	public void setAttachments(List<Attachment> attachments) {
		this.attachments = attachments;
	}

	public NamedEntity getFundraisingCampaign() {
		return fundraisingCampaign;
	}

	public void setFundraisingCampaign(NamedEntity fundraisingCampaign) {
		this.fundraisingCampaign = fundraisingCampaign;
	}

	public NamedEntity getAdditionalServices() {
		return additionalServices;
	}

	public void setAdditionalServices(NamedEntity additionalServices) {
		this.additionalServices = additionalServices;
	}

	public Stock getStock() {
		return stock;
	}

	public void setStock(Stock stock) {
		this.stock = stock;
	}

	public Delivery getDelivery() {
		return delivery;
	}

	public void setDelivery(Delivery delivery) {
		this.delivery = delivery;
	}

	public Publication getPublication() {
		return publication;
	}

	public void setPublication(Publication publication) {
		this.publication = publication;
	}

	public Map<String, AdditionalMarketplace> getAdditionalMarketplaces() {
		return additionalMarketplaces;
	}

	public void setAdditionalMarketplaces(Map<String, AdditionalMarketplace> additionalMarketplaces) {
		this.additionalMarketplaces = additionalMarketplaces;
	}

	public CompatibilityList getCompatibilityList() {
		return compatibilityList;
	}

	public void setCompatibilityList(CompatibilityList compatibilityList) {
		this.compatibilityList = compatibilityList;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public List<Parameter> getParameters() {
		return parameters;
	}

	public void setParameters(List<Parameter> parameters) {
		this.parameters = parameters;
	}

	public AfterSalesServices getAfterSalesServices() {
		return afterSalesServices;
	}

	public void setAfterSalesServices(AfterSalesServices afterSalesServices) {
		this.afterSalesServices = afterSalesServices;
	}

	public NamedEntity getSizeTable() {
		return sizeTable;
	}

	public void setSizeTable(NamedEntity sizeTable) {
		this.sizeTable = sizeTable;
	}

	public NamedEntity getContact() {
		return contact;
	}

	public void setContact(NamedEntity contact) {
		this.contact = contact;
	}

	public Discounts getDiscounts() {
		return discounts;
	}

	public void setDiscounts(Discounts discounts) {
		this.discounts = discounts;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Payments getPayments() {
		return payments;
	}

	public void setPayments(Payments payments) {
		this.payments = payments;
	}

	public SellingMode getSellingMode() {
		return sellingMode;
	}

	public void setSellingMode(SellingMode sellingMode) {
		this.sellingMode = sellingMode;
	}

	public Location getLocation() {
		return location;
	}

	public void setLocation(Location location) {
		this.location = location;
	}

	public List<String> getImages() {
		return images;
	}

	public void setImages(List<String> images) {
		this.images = images;
	}

	public Description getDescription() {
		return description;
	}

	public void setDescription(Description description) {
		this.description = description;
	}

	public External getExternal() {
		return external;
	}

	public void setExternal(External external) {
		this.external = external;
	}

	public TaxSettings getTaxSettings() {
		return taxSettings;
	}

	public void setTaxSettings(TaxSettings taxSettings) {
		this.taxSettings = taxSettings;
	}

	public MessageToSellerSettings getMessageToSellerSettings() {
		return messageToSellerSettings;
	}

	public void setMessageToSellerSettings(MessageToSellerSettings messageToSellerSettings) {
		this.messageToSellerSettings = messageToSellerSettings;
	}
}
