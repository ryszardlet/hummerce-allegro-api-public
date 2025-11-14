package com.hummerce.modules.allegroApi.marketplace;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class Language {
	private String code;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	@Override
	public String toString() {
		return "Language{" +
				"code='" + code + '\'' +
				'}';
	}
}
