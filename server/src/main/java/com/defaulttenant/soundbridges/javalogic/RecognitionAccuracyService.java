package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class RecognitionAccuracyService {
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
    private static final Logger log = LoggerFactory.getLogger("LCAP_EXTENSION_LOGGER");

    private static final  Pattern TEXT_PATTERN = Pattern.compile("[\\u4e00-\\u9fa5]");

    public String recognitionAccuracy(String originalText,String recognizedText) {
        //TODO：此处可编写自定义Java代码
        String cleanOriginal = cleanText(originalText);
        String cleanRecognized = cleanText(recognizedText);

         // 2. 计算字级别准确率
        double characterAccuracy = calculateCharacterAccuracy(cleanOriginal, cleanRecognized);
        int roundedCharacterAccuracy = (int) Math.round(characterAccuracy * 100);
        log.info("字级别准确率:{}",roundedCharacterAccuracy);

        // 3. 计算编辑距离相似度
        double editSimilarity = calculateEditDistanceSimilarity(cleanOriginal, cleanRecognized);
        int editSimilarityAccuracy = (int) Math.round(editSimilarity * 100);
        log.info("编辑距离相似度:{}",editSimilarityAccuracy);

        String s = String.valueOf(roundedCharacterAccuracy);
        return s;
    }

     /**
     * 基于编辑距离计算相似度
     */
    public static double calculateEditDistanceSimilarity(String original, String recognized) {
        if (original == null || recognized == null) {
            return 0.0;
        }

        int editDistance = calculateLevenshteinDistance(original, recognized);
        int maxLength = Math.max(original.length(), recognized.length());

        if (maxLength == 0) return 1.0;

        return 1.0 - (double) editDistance / maxLength;
    }

    /**
     * 计算字级别准确率（基于最长公共子序列）
     */
    public static double calculateCharacterAccuracy(String original, String recognized) {
        if (original == null || original.isEmpty()) {
            return 0.0;
        }

        // 计算最长公共子序列长度
        int lcsLength = longestCommonSubsequence(original, recognized);

        // 准确率 = LCS长度 / 原文字长度
        return (double) lcsLength / original.length();
    }

    /**
     * 清理文本：去除所有标点符号、空格和非中文字符
     */
    public static String cleanText(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }

        // 正则表达式：只保留中文汉字
        // Unicode范围：\u4e00-\u9fa5 是中文字符的范围
        Matcher matcher = TEXT_PATTERN.matcher(text);

        StringBuilder result = new StringBuilder();
        while (matcher.find()) {
            result.append(matcher.group());
        }

        return result.toString();
    }

    /**
     * 计算Levenshtein编辑距离
     */
    private static int calculateLevenshteinDistance(String s1, String s2) {
        if (s1 == null) s1 = "";
        if (s2 == null) s2 = "";

        int m = s1.length();
        int n = s2.length();

        // 如果其中一个为空，距离就是另一个的长度
        if (m == 0) return n;
        if (n == 0) return m;

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                int cost = (s1.charAt(i - 1) == s2.charAt(j - 1)) ? 0 : 1;
                dp[i][j] = Math.min(
                        Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1),
                        dp[i - 1][j - 1] + cost
                );
            }
        }

        return dp[m][n];
    }

    /**
     * 计算最长公共子序列长度
     */
    private static int longestCommonSubsequence(String text1, String text2) {
        if (text1 == null || text2 == null || text1.isEmpty() || text2.isEmpty()) {
            return 0;
        }

        int m = text1.length();
        int n = text2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }
}