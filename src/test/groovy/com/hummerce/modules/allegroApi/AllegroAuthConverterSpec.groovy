package com.hummerce.modules.allegroApi


import spock.lang.Specification

/**
 *
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
class AllegroAuthConverterSpec extends Specification {
	def "GetDeviceResponse"() {
		given:
		def json = """
			{
				"device_code": "device_code",
				"user_code": "user_code",
				"verification_uri": "verification_uri",
				"expires_in": 100,
				"interval": 5
			}
			"""
			def converter = new AllegroAuthConverter()
		when:
			def response = converter.getDeviceResponse(json)
		then:
			response.deviceCode == "device_code"
			response.userCode == "user_code"
			response.verificationUri == "verification_uri"
			response.expiresIn == 100
			response.interval == 5
	}
}
