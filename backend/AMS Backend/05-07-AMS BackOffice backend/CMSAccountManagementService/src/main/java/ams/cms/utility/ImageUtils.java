package ams.cms.utility;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Component
public class ImageUtils {

	String pdfUrl = "/downloadEmailStatement/{pdfName}"; 
	
	public static String generatePdfUrl(String pdfName) {
		String pdfUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/emailStatement/downloadEmailStatement/")
                .path(pdfName)
                .toUriString();
		return pdfUrl;
	}
	
	public static String generateImageUrl(String filename) {
		String imageUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/image/")
                .path(filename)
                .toUriString();
		return imageUrl;
	}
	
}
