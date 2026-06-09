package ams.cms.api.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.CityModel;
import ams.cms.api.model.City_MasterDto;
import ams.cms.api.model.Country_MasterDto;
import ams.cms.api.model.PreAccountMaster;
import ams.cms.api.model.StateModel;
import ams.cms.api.model.State_MasterDto;
import ams.cms.api.service.CountryCodeMasterService;
import ams.cms.api.service.PreAccountMasterService;
import ams.cms.config.EncryptDecryptConfig;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.jwt.JwtUtil;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ApiSecretKeyUtility;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.PayloadReqRes;

@RestController
@RequestMapping("/address")
public class AddressApiController 
{
	@Autowired
	CountryCodeMasterService countryCodeMasterService;
	
	@Autowired 
	JwtUtil jwtUtil;
	
	@Autowired
	EncryptDecryptConfig encryptDecryptData;
	
	@Autowired
	PreAccountMasterService preAccountMasterService;
	
	@Autowired
	ApiSecretKeyUtility apiSecretKeyUtility;
	
	@Autowired
	DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	EncryptProcessResponse EncryptProcessResponse;
	
	private AMSLogger amsLogger = AMSLogger.getInstance(SignUpController.class);
	
	@RequestMapping(path = "/getCountry", method = RequestMethod.POST)
	public ResponseEntity<?> getCountrylist(HttpServletRequest request,@RequestBody PayloadReqRes req) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		//PayloadReqRes req = new PayloadReqRes();
		try 
		{
			  ProcessResponse processResps = apiSecretKeyUtility.validateApiKey(request,processResponse); 
			  amsLogger.writeInfoLog("Inside processToGetBasicInformation processResp2::"+processResps); 
			  if ("E0000".equalsIgnoreCase(processResps.getCode())) 
			  {
				  return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req,processResps)); 
			  }
			  
			  
			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
			Country_MasterDto countryMaster = new ObjectMapper().readValue(decrypt, Country_MasterDto.class);
			
			List<Country_MasterDto> countryList = countryCodeMasterService.getCountrylist(countryMaster);

			if (countryList != null && countryList.size() > 0) 
			{
				processResponse.setCountryList(countryList);;
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("Country Code fetched successfully");
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
				processResponse.setMessage("Exception while fetching the data");
			}

		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		// return ResponseEntity.ok("{}");
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
	}
	
	@RequestMapping(path = "/getState", method = RequestMethod.POST)
	public ResponseEntity<?> getStatelist(HttpServletRequest request,@RequestBody PayloadReqRes req) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
		
			ProcessResponse processResps = apiSecretKeyUtility.validateApiKey(request,processResponse); 
			  amsLogger.writeInfoLog("Inside processToGetBasicInformation processResp2::"+processResps); 
			  if ("E0000".equalsIgnoreCase(processResps.getCode())) 
			  {
				  return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req,processResps)); 
			  }


			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
			StateModel stateMaster = new ObjectMapper().readValue(decrypt, StateModel.class);
			List<State_MasterDto> stateList= countryCodeMasterService.getStatelist(stateMaster);

			if (stateList != null && stateList.size() > 0) 
			{
				processResponse.setStateList(stateList);
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("Country Code fetched successfully");
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
				processResponse.setMessage("Exception while fetching the data");
			}

		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		// return ResponseEntity.ok("{}");
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
	}
	
	@RequestMapping(path = "/getCity", method = RequestMethod.POST)
	public ResponseEntity<?> getCitylist(HttpServletRequest request,@RequestBody PayloadReqRes req) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			ProcessResponse processResps = apiSecretKeyUtility.validateApiKey(request,processResponse); 
			  amsLogger.writeInfoLog("Inside processToGetBasicInformation processResp2::"+processResps);
			  if ("E0000".equalsIgnoreCase(processResps.getCode())) 
			  {
				  return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req,processResps)); 
			  }
			
			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
			CityModel cityMaster = new ObjectMapper().readValue(decrypt, CityModel.class);
			List<City_MasterDto> cityList = countryCodeMasterService.getCitylist(cityMaster);

			if (cityList != null && cityList.size() > 0) 
			{
				processResponse.setCityList(cityList);
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("Country Code fetched successfully");
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
				processResponse.setMessage("Data");
			}

		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		// return ResponseEntity.ok("{}");
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
	}
	
	//Adding address info api [Start]
	@RequestMapping(path = "/addAddress", method = RequestMethod.POST)
	public ResponseEntity<?> addAddress(HttpServletRequest request,@RequestBody PayloadReqRes req) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			
			 ProcessResponse processResps = apiSecretKeyUtility.validateApiKey(request,processResponse); 
			  amsLogger.writeInfoLog("Inside processToGetBasicInformation processResp2::"+processResps); 
			  if ("E0000".equalsIgnoreCase(processResps.getCode())) 
			  {
				  return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req,processResps)); 
			  }
			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decrypt, PreAccountMaster.class);
			
			int count =	preAccountMasterService.addAddressOfCustomer(preAccountMaster);
			if (count > 0) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("Successfully added address info.");
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Issue while adding address.");
			}

		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		// return ResponseEntity.ok("{}");
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
	}
	//Adding address info api [End]
	
//	---------------------------------------------------------------------------------------------------------------------------------------------------------
	
	@RequestMapping(path = "/getCountrylist", method = RequestMethod.POST)
	public ResponseEntity<?> getCountrylst(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCountrylst(@RequestBody Country_MasterDto countryMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();

		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Country_MasterDto countryMaster = new ObjectMapper().readValue(decryptPayloadReq, Country_MasterDto.class);
			
			List<Country_MasterDto> countryList = countryCodeMasterService.getCountrylist(countryMaster);

			if (countryList != null && countryList.size() > 0) 
			{
				processWebResponse.setCountryList(countryList);;
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Country Code fetched successfully");
			} 
			else 
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failure");
				processWebResponse.setMessage("Exception while fetching the data");
			}

		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		// return ResponseEntity.ok("{}");
//		return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(path = "/getStatelist", method = RequestMethod.POST)
	public ResponseEntity<?> getStatelst(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getStatelst(@RequestBody StateModel stateMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			StateModel stateMaster = new ObjectMapper().readValue(decryptPayloadReq, StateModel.class);

//			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
//			StateModel stateMaster = new ObjectMapper().readValue(decrypt, StateModel.class);
			List<State_MasterDto> stateList= countryCodeMasterService.getStatelist(stateMaster);

			if (stateList != null && stateList.size() > 0) 
			{
				processWebResponse.setStateList(stateList);
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Country Code fetched successfully");
			} 
			else 
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failure");
				processWebResponse.setMessage("Exception while fetching the data");
			}

		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
		// return ResponseEntity.ok("{}");
//		return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(path = "/getCitylist", method = RequestMethod.POST)
	public ResponseEntity<?> getCitylst(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCitylst(@RequestBody CityModel cityMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CityModel cityMaster = new ObjectMapper().readValue(decryptPayloadReq, CityModel.class);
			
//			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
//			CityModel cityMaster = new ObjectMapper().readValue(decrypt, CityModel.class);
			List<City_MasterDto> cityList = countryCodeMasterService.getCitylist(cityMaster);

			if (cityList != null && cityList.size() > 0) 
			{
				processWebResponse.setCityList(cityList);
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Country Code fetched successfully");
			} 
			else 
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failure");
				processWebResponse.setMessage("Data");
			}

		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
		// return ResponseEntity.ok("{}");
//		return ResponseEntity.ok(processWebResponse);
	}
	
	//Adding address info api [Start]
	@RequestMapping(path = "/addAdress", method = RequestMethod.POST)
	public ResponseEntity<?> addAdress(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addAdress(@RequestBody PreAccountMaster preAccountMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
//			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
//			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decrypt, PreAccountMaster.class);
//			
			int count =	preAccountMasterService.addAddressOfCustomer(preAccountMaster);
			if (count > 0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully added address info.");
			} 
			else 
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Issue while adding address.");
			}

		} 
		catch (Exception e) 
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);
	}
}
	

