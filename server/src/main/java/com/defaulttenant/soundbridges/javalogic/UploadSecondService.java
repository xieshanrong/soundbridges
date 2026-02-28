package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//TODO：可在此处引入通用的工具类

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class UploadSecondService {
    private static final Logger log = LoggerFactory.getLogger("LCAP_EXTENSION_LOGGER");
    /**
    * 入口方法编写说明：入口方法是当低代码逻辑调用扩展逻辑时，会被调用的Java方法
    * 1、需要和扩展逻辑名称保持一致，入参名称、数据类型、顺序，返回值类型和左侧树节点定义的参数保持一致；
    * 2、不支持static方法。
    *
    * NASL类型和Java类型匹配关系：
    * NASL：Boolean， Java：java.lang.Boolean
    * NASL：Integer， Java：java.lang.Long
    * NASL：String，      Java：java.lang.String
    * NASL：Time，        Java：java.time.LocalTime
    * NASL：Date，        Java：java.time.LocalDate
    * NASL：DateTime，    Java：java.time.ZonedDateTime
    * NASL：Decimal， Java：java.math.BigDecimal
    * NASL：List，        Java：java.util.List
    * NASL：Map，     Java：java.util.Map
    *
    */
   public Boolean uploadSecondStageSelf(String videoBase64, String contentName, String redirectionUrl,String uploadTaskID) {
    log.info("调用uploadSecondStageSelf入参videoBase64:{},contentName:{},redirectionUrl:{},uploadTaskID:{}",videoBase64.length(),contentName,redirectionUrl,uploadTaskID);
        try {
            // Base64解码为字节数组
            byte[] videoData = Base64.getDecoder().decode(videoBase64);
            // 移动云盘上传第二阶段接口
            String encodeName = urlEncode(contentName);
            String status = splitFileIntoChunks(videoData, redirectionUrl, uploadTaskID, encodeName);
            if ("0".equals(status)) {
                //log.info("{}上传成功",status);
                return true;
            }
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
        //log.error("文件上传失败");
        return false;
    }


    /**
     * 分片上传文件
     * @param videoData 视频字节数组
     * @param uploadFileUrl 上传文件URL
     * @param uploadTaskID 上传任务ID
     * @param contentName 内容名称
     * @return 状态码
     * @throws Exception 异常
     */
    public String splitFileIntoChunks(byte[] videoData, String uploadFileUrl, String uploadTaskID,
                                       String contentName) throws Exception {
        long totalSize = videoData.length;
        String rangeType = "1";
        String statusCode = "1";

        // 设置每个块的大小（这里设置为 10MB）
        long chunkSize = 1024 * 1024 * 10;
        int totalChunks = (int) Math.ceil((double) totalSize / chunkSize);

        for (int currentChunk = 0; currentChunk < totalChunks; currentChunk++) {
            long start = currentChunk * chunkSize;
            long end = Math.min(start + chunkSize - 1, totalSize - 1);

            // 计算实际大小
            long actualChunkSize = end - start + 1;

            // 判断是否为最后一片
            if (currentChunk == totalChunks - 1) {
                rangeType = "2";
            }

            // 读取文件分片
            byte[] chunkData = readDataChunk(videoData, start, (int) actualChunkSize);


            // 设置请求头
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/octet-stream;name="+contentName);
            headers.put("uploadTaskID", uploadTaskID);
            headers.put("Range", "bytes=" + start + "-" + end);
            headers.put("contentSize", String.valueOf(actualChunkSize));
            headers.put("rangeType", rangeType);
            headers.put("uploadFileUrl", uploadFileUrl);
            headers.put("Content-Length", String.valueOf(actualChunkSize));

            // 发送分片上传请求
            statusCode = sendChunk(uploadFileUrl, headers, chunkData);
            if (!"0".equals(statusCode)) {
                return statusCode;
            }
        }
        return statusCode;
    }

    /**
     * 从字节数组中读取指定范围的数据
     * @param data 原始字节数组
     * @param start 起始位置
     * @param length 长度
     * @return 分片数据
     */
    public static byte[] readDataChunk(byte[] data, long start, int length) {
        // 检查边界
        if (start < 0 || start >= data.length) {
            throw new IllegalArgumentException("起始位置超出范围");
        }
        if (length <= 0) {
            throw new IllegalArgumentException("长度必须大于0");
        }

        // 确保不会超出数组边界
        int actualLength = Math.min(length, data.length - (int) start);
        byte[] chunk = new byte[actualLength];
        System.arraycopy(data, (int) start, chunk, 0, actualLength);
        return chunk;
    }



    /**
     * URL编码方法
     * @param input 原始字符串
     * @return URL编码后的字符串
     */
    public static String urlEncode(String input) {
        try {
            return URLEncoder.encode(input, StandardCharsets.UTF_8.name());
        } catch (Exception e) {
            throw new RuntimeException("URL编码失败", e);
        }
    }

    /**
     * URL解码方法
     * @param input URL编码的字符串
     * @return 解码后的原始字符串
     */
    public static String urlDecode(String input) {
        try {
            return URLDecoder.decode(input, StandardCharsets.UTF_8.name());
        } catch (Exception e) {
            throw new RuntimeException("URL解码失败", e);
        }
    }

    public static String sendChunk(String url, Map<String, String> headers, byte[] data) throws Exception {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost httpPost = new HttpPost(url);

            // 设置请求头
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                if (!"Content-Length".equalsIgnoreCase(entry.getKey())) {
                    httpPost.setHeader(entry.getKey(), entry.getValue());
                }
            }

            // 设置二进制数据体
            httpPost.setEntity(new ByteArrayEntity(data));

            // 执行请求并获取响应
            HttpResponse response = httpClient.execute(httpPost);
            int statusCode = response.getStatusLine().getStatusCode();
            String responseBody = EntityUtils.toString(response.getEntity());
            log.info("sendChunk转码率第二阶段上传返回结果: {}", responseBody);
             // 使用XmlMapper解析XML
        XmlMapper xmlMapper = new XmlMapper();
        Map<String, Object> resultMap = xmlMapper.readValue(responseBody, Map.class);
        
        // 获取resultCode，根据实际返回结构可能需要调整
        String resultCode = String.valueOf(resultMap.get("resultCode"));
        return resultCode;
        } catch (Exception e) {
            //log.info("分片上传失败: {}", e);
            throw e;
        }
    }
}