package ams.cms.services;

import java.util.List;

import org.springframework.stereotype.Service;

import ams.cms.model.MscMaster;


@Service
public interface MscService
{

	public List<String> getAllMscTypeMaster();

	public MscMaster addMscTypelist(MscMaster mascMaster);
	
}
