package com.example.job_portal.Service;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Map;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

@Service
public class FileUploadService {
	
	@Autowired
	private Cloudinary cloudinary;
	
	public String uploadFile(MultipartFile file) throws IOException{
		try {
			Map<String,Object> uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
			return uploadResult.get("secure_url").toString();
		}catch(IOException e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to upload files",e);
		}
	}
	public String uploadImage(MultipartFile file) throws IOException {
        // Validate content type
        String contentType = file.getContentType();
        String fileName = file.getOriginalFilename();

        if (contentType == null || !contentType.equalsIgnoreCase("image/jpeg")) {
            throw new IllegalArgumentException("Only JPEG images are allowed.");
        }

        // Validate extension
        if (fileName == null || !fileName.toLowerCase().endsWith(".jpg")) {
            throw new IllegalArgumentException("File must have a .jpg extension.");
        }

        // Check if it's a real image
        BufferedImage image = ImageIO.read(file.getInputStream());
        if (image == null) {
            throw new IllegalArgumentException("Uploaded file is not a valid image.");
        }

        // Upload to Cloudinary
        Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
        return uploadResult.get("secure_url").toString();
    }
	
}
