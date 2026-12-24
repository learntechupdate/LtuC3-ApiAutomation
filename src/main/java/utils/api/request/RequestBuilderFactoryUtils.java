package utils.api.request;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

import static utils.api.request.UpdateDefaultRequestPayloadUtils.keyOccurrenceNumber;

/**
 * NetworkEnablerRequestBuilderFactoryUtils class
 *
 * @author touheed.aslam#P3223317
 * @version 7.1
 * @updated 15-Aug-24
 * @since 7.1
 */
public class RequestBuilderFactoryUtils {

    static Logger logger = LogManager.getLogger(RequestBuilderFactoryUtils.class.getName());

    public static String requestBuilder(String baseFilePath, String defaultJsonPayloadFilePath, String updateType, String actionType,
                                        Map<String, String> defaultValueMap, String tagNameOfArrayObject, String arrayIndexOfAttribute, String attributeNameofArrayObject, String removeAttribute, String prefixValues, String suffixValues, String testJsonFileName) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String filePath = null;
        String updatedJson = null;
        JsonObject jsonObject;

        filePath=testJsonFileName!=null?
        baseFilePath + testJsonFileName+".json":
        defaultJsonPayloadFilePath+".json";

        try (FileReader reader = new FileReader(filePath)) {


            // Parse the JSON file
            jsonObject = JsonParser.parseReader(reader).getAsJsonObject();

            if (updateType.equalsIgnoreCase("appendPrefixSuffixValuesToDefaultAttributeValues")) {

                logger.info("Appending Prefix Suffix Values To DefaultAttributeValues " +
                        ", prefixValues='" + prefixValues + '\'' +
                        ", suffixValues='" + suffixValues);

                UpdateDefaultRequestPayloadUtils.appendPrefixSuffixValuesToDefaultAttributeValues(jsonObject, prefixValues, suffixValues);

            }
            if (updateType.equalsIgnoreCase("updateUniqueAttributeValues")) {
                // updateUniqueAttributeValues or all matching attributes
                logger.info(actionType + "ing Unique Attribute Values or all matching attributes" +
                        ", defaultValueMap=" + defaultValueMap + "in Json Object" + jsonObject);
                UpdateDefaultRequestPayloadUtils.updateAllMatchingAttributesValue(jsonObject, defaultValueMap, actionType);

            }
            if (updateType.equalsIgnoreCase("updateAnyAttributeValueAtOccurrenceNumber")) {
                // updateUniqueAttributeValues or all matching attributes
                logger.info(actionType + "ing update any Matching Attribute Value At given Occurrence Index Number " +
                        ", defaultValueMap=" + defaultValueMap + "in Json Object" + jsonObject);
                UpdateDefaultRequestPayloadUtils.updateAnyAttributeValueAtOccurrenceNumber(jsonObject, defaultValueMap,Integer.parseInt(arrayIndexOfAttribute), actionType);
                keyOccurrenceNumber=0;
            }
            if (updateType.equalsIgnoreCase("updateAttributeInArrayAtSpecificIndex")) {


                // updateAttributeInArray
                logger.info(actionType + "ing Attribute In Array " +
                        ", defaultValueMap=" + defaultValueMap +
                        ", tagNameOfArrayObject='" + tagNameOfArrayObject + '\'' +
                        ", arrayIndexOfAttribute=" + arrayIndexOfAttribute +
                        ", attributeNameofArrayObject='" + attributeNameofArrayObject);
                UpdateDefaultRequestPayloadUtils.updateAttributeInArray(jsonObject, defaultValueMap, actionType,
                        tagNameOfArrayObject, Integer.parseInt(arrayIndexOfAttribute), attributeNameofArrayObject);
            }

            if (updateType.equalsIgnoreCase("removeMatchingTagOrAttributes")) {
                logger.info("Removing Attribute From Json : " + defaultValueMap);

                for (String tagOrAttribute : defaultValueMap.keySet()) {
                    UpdateDefaultRequestPayloadUtils.removeMatchingTagOrAttributes(jsonObject, tagOrAttribute);
                }
            }

            if (updateType.equalsIgnoreCase("updateCommonNonArrayAttributes")) {
                logger.info("updating Common Non-array Attributes From Json : " + defaultValueMap);

                UpdateDefaultRequestPayloadUtils.updateCommonNonArrayAttributes(jsonObject, defaultValueMap, actionType);
            }


            // Print the updated JSON object
            // Convert updated JsonObject to JSON string
            updatedJson = gson.toJson(jsonObject);
            logger.info("Json Payload after " + updateType + " as below -----------\n" + updatedJson);
        } catch (
                IOException e) {
            e.printStackTrace();
        }
        return updatedJson;
    }


    public static String requestBuilder(String baseFilePath, String originalJsonFileName, String updateJsonFileName) {
        String mergedJson = null;

        String originalJsonFilePath = baseFilePath + originalJsonFileName;
        String updateJsonFilePath = baseFilePath + updateJsonFileName;

        mergedJson = UpdateDefaultRequestPayloadUtils.replaceOriginalValuesMergeArrayObjectsOfTwoJsonFile(originalJsonFilePath, updateJsonFilePath);

        return mergedJson;

    }
}
