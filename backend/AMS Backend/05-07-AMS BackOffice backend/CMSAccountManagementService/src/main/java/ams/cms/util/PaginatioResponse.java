package ams.cms.util;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class PaginatioResponse implements Serializable {
	
	long totalCount;
	long pageSize;
	

}
