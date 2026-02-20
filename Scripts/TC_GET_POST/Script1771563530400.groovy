import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.ResponseObject as ResponseObject

ResponseObject response = WS.sendRequest(findTestObject('TC_GET_QA'))

println('Status Code: ' + response.getStatusCode())

println('Response: ' + response.getResponseText())

WS.verifyResponseStatusCode(response, 200)

WS.verifyElementPropertyValue(response, 'id', 1)

