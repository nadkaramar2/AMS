package ams.cms.services;

import java.util.List;

import ams.cms.model.ProcessorTypeMaster;

public interface ProcessorTypeMasterService {

	ProcessorTypeMaster addProcessorTypeMaster(ProcessorTypeMaster processorTypeMaster);

	List<ProcessorTypeMaster> getallProcessorTypedata(ProcessorTypeMaster processorTypeMaster);

}
