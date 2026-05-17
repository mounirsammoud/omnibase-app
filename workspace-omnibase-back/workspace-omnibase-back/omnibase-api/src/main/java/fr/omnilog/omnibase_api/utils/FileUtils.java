package fr.omnilog.omnibase_api.utils;

import fr.omnilog.omnibase_api.user.dto.FileDto;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.util.FileCopyUtils;

import java.io.*;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;

public class FileUtils {
    private static final Logger LOGGER = LogManager.getLogger(FileUtils.class);
    public static void createAppFolder() {
        createRootFolder(Constant.FOLDER_APP);
        createFolder(Constant.FOLDER_IMAGES);
        createFolder(Constant.FOLDER_PROFILE_IMAGE);
        createFolder(Constant.DOCUMENT);
        createRootFolder(Constant.FOLDER_LOGS);
    }

    public static void createRootFolder(String folderName) {
        try {
            File folder = new File(Constant.PATH_ROOT_CURRENT_DIR + "/" + folderName);
            if (!folder.exists()) {
                folder.mkdirs();
                LOGGER.info("Created root folder: " + folder.getAbsolutePath());
            }
        } catch (Exception e) {
            LOGGER.error("create root folder", e);
        }
    }

    public static void createFolder(String folderName) {
        try {
            File myDir = new File(Constant.PATH_ROOT_CURRENT_DIR + "/" + Constant.FOLDER_APP + "/" + folderName);
            if (!myDir.exists()) {
                myDir.mkdirs();
                LOGGER.info("Created folder: " + myDir.getAbsolutePath());
            }
        } catch (Exception e) {
            LOGGER.error("create folder", e);
        }
    }

    public static String getSubFolderPath(String subFolder, String folder) {
        String path = "";
        try {
            File fileFolder = new File(Constant.PATH_ROOT_CURRENT_DIR + "/" + Constant.FOLDER_APP + "/" + subFolder + "/" + folder);
            path = fileFolder.getAbsolutePath();
        } catch (Exception e) {
            LOGGER.error("get folder path", e);
        }
        return path;
    }

    public static String generateCode(int length) {
        String code = null;
        try {
            String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
            StringBuilder pass = new StringBuilder();
            SimpleDateFormat formatDate = new SimpleDateFormat("ddMMyyyyHHmm");
            String date = formatDate.format(new Date());
            for (int x = 0; x < length; x++) {
                int i = (int) Math.floor(Math.random() * (chars.length() - 1));
                pass.append(chars.charAt(i));
            }
            return date + pass.toString();
        } catch (Exception e) {
            LOGGER.error("generate Code", e);
        }
        return null;
    }

    public static String saveFile(FileDto fileDto, String path) {
        String fileName = null;
        try {
            File file = new File(path);
            byte[] data = Base64.getDecoder().decode(fileDto.getFileBase64() != null ? fileDto.getFileBase64() : "");
            org.apache.commons.io.FileUtils.writeByteArrayToFile(file, data);
            fileName = file.getName();
        } catch (Exception e) {
            return null;
        }
        return fileName;
    }

    public static void downloadFile(HttpServletResponse response, String path) throws IOException {
        File file = new File(path);
        if (file.exists()) {
            // get the mimetype
            String mimeType = URLConnection.guessContentTypeFromName(file.getName());
            if (mimeType == null) {
                //unknown mimetype so set the mimetype to application/octet-stream
                mimeType = "application/octet-stream";
            }
            response.setContentType(mimeType);

            // Encode the filename
            String encodedFileName = URLEncoder.encode(file.getName(), "UTF-8").replace("+", "%20");
            response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + encodedFileName);

            response.setContentLength((int) file.length());

            InputStream inputStream = new BufferedInputStream(new FileInputStream(file));

            FileCopyUtils.copy(inputStream, response.getOutputStream());
        }
    }
}
