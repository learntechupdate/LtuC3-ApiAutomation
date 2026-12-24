package utils.api.request;

import com.google.gson.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

/**
 * UpdateRequestPayloadAttributeValues class
 *
 * @author touheed.aslam#P3223317
 * @version 7.1
 * @updated 01-Sep-24(08-Jul-24)
 * @since 4.8
 */
public class UpdateDefaultRequestPayloadUtils {
    static Logger logger = LogManager.getLogger(UpdateDefaultRequestPayloadUtils.class.getName());
    static boolean tagFound = false;
    static boolean preserveTagFoundTillLoopEnds = false;
    private static int indexOfCurrentArray = 0;

    public static int keyOccurrenceNumber = 0;

    /**
     * @param element
     * @param updateDefaultValues
     * @param actionType
     * @param tagNameOfArrayObject
     * @param indexNumberOfAttribute
     * @param attributeNameofArrayObject
     */
    public static void updateAttributeInArray(JsonElement element, Map<String, String> updateDefaultValues, String actionType,
                                              String tagNameOfArrayObject, int indexNumberOfAttribute, String attributeNameofArrayObject) {


        if (element.isJsonObject()) {
            JsonObject jsonObject = element.getAsJsonObject();
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                tagFound = entry.getKey().equals(tagNameOfArrayObject);

                if (entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isString()
                        || entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isBoolean()
                ) {

                    if (entry.getValue().getAsJsonPrimitive().isString() && updateDefaultValues.containsKey(entry.getKey())
                            && entry.getKey().equals(attributeNameofArrayObject)
                            && preserveTagFoundTillLoopEnds
                            && indexOfCurrentArray == indexNumberOfAttribute) {
                        if (actionType.equalsIgnoreCase("remove")) {
                            jsonObject.remove(entry.getKey());
                            break;
                        } else {
                            jsonObject.addProperty(entry.getKey(), updateDefaultValues.get(entry.getKey()));
                        }

                    }

                    if (entry.getValue().getAsJsonPrimitive().isBoolean() && updateDefaultValues.containsKey(entry.getKey())
                            && entry.getKey().equals(attributeNameofArrayObject)
                            && preserveTagFoundTillLoopEnds
                            && indexOfCurrentArray == indexNumberOfAttribute) {
                        if (actionType.equalsIgnoreCase("remove")) {
                            jsonObject.remove(entry.getKey());
                            break;
                        } else {
                            jsonObject.addProperty(entry.getKey(), updateDefaultValues.get(entry.getKey()));
                        }

                    }
                } else {
                    // Recursively update nested objects and arrays
                    updateAttributeInArray(entry.getValue(), updateDefaultValues, actionType, tagNameOfArrayObject, indexNumberOfAttribute, attributeNameofArrayObject);

                }


            }
        } else if (element.isJsonArray()) {
            if (tagFound) {
                preserveTagFoundTillLoopEnds = true;
            }
            JsonArray jsonArray = element.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                indexOfCurrentArray = i;
                updateAttributeInArray(jsonArray.get(i).getAsJsonObject(), updateDefaultValues, actionType, tagNameOfArrayObject, indexNumberOfAttribute, attributeNameofArrayObject);
                if (i == jsonArray.size() - 1) {
                    preserveTagFoundTillLoopEnds = false;
                }
            }
        }

    }


    /**
     * @param element
     * @param updateDefaultValues
     * @param actionType
     */
    public static void updateAllMatchingAttributesValue(JsonElement element, Map<String, String> updateDefaultValues, String actionType) {

        if (element.isJsonObject()) {
            JsonObject jsonObject = element.getAsJsonObject();
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                if (entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isString()
                        || entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isBoolean()
                ) {
                    if (entry.getValue().getAsJsonPrimitive().isString() && updateDefaultValues.containsKey(entry.getKey())) {
                        jsonObject.addProperty(entry.getKey(), updateDefaultValues.get(entry.getKey()));
                        if (actionType.contains("remove")) {
                            jsonObject.remove(entry.getKey());
                            break;
                        }
                    }

                    if (entry.getValue().getAsJsonPrimitive().isBoolean() && updateDefaultValues.containsKey(entry.getKey())) {
                        jsonObject.addProperty(entry.getKey(), Boolean.valueOf(updateDefaultValues.get(entry.getKey())));

                        if (actionType.contains("remove")) {
                            jsonObject.remove(entry.getKey());
                            break;
                        }
                    }

                } else {
                    // Recursively update nested objects and arrays
                    updateAllMatchingAttributesValue(entry.getValue(), updateDefaultValues, actionType);
                }

            }
        } else if (element.isJsonArray()) {
            JsonArray jsonArray = element.getAsJsonArray();
            for (JsonElement arrayElement : jsonArray) {
                updateAllMatchingAttributesValue(arrayElement, updateDefaultValues, actionType);
            }
        }

    }

    /**
     * @param element
     * @param prefixValues
     * @param suffixValues
     */
    public static void appendPrefixSuffixValuesToDefaultAttributeValues(JsonElement element, String prefixValues, String suffixValues) {


        if (element.isJsonObject()) {
            JsonObject jsonObject = element.getAsJsonObject();
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                if (entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isString()
                        || entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isBoolean()
                ) {
                    if (entry.getValue().getAsJsonPrimitive().isString()) {
                        // Append "updated" to all string values
                        jsonObject.addProperty(entry.getKey(), prefixValues + "" + entry.getValue().getAsString() + "" + suffixValues);
                    } else {
                        jsonObject.addProperty(entry.getKey(), prefixValues + "" + !entry.getValue().getAsJsonPrimitive().getAsBoolean() + "" + suffixValues);
                    }
                } else {
                    // Recursively update nested objects and arrays
                    appendPrefixSuffixValuesToDefaultAttributeValues(entry.getValue(), prefixValues, suffixValues);
                }

            }
        } else if (element.isJsonArray()) {
            JsonArray jsonArray = element.getAsJsonArray();
            for (JsonElement arrayElement : jsonArray) {
                appendPrefixSuffixValuesToDefaultAttributeValues(arrayElement, prefixValues, suffixValues);
            }
        }


    }


    /**
     * @param element
     * @param tagNameWhereAttributeTobeUpdated
     */
    public static void removeMatchingTagOrAttributes(JsonElement element, String tagNameWhereAttributeTobeUpdated) {
        if (element.isJsonObject()) {
            JsonObject jsonObject = element.getAsJsonObject();
            if (jsonObject.has(tagNameWhereAttributeTobeUpdated)) {
                jsonObject.remove(tagNameWhereAttributeTobeUpdated);
            } else {
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    removeMatchingTagOrAttributes(entry.getValue(), tagNameWhereAttributeTobeUpdated);
                }
            }
        } else if (element.isJsonArray()) {
            JsonArray jsonArray = element.getAsJsonArray();
            for (JsonElement jsonElement : jsonArray) {
                removeMatchingTagOrAttributes(jsonElement, tagNameWhereAttributeTobeUpdated);
            }
        }
    }

    /**
     * @param element
     * @param updateDefaultValues
     * @param actionType
     */
    public static void updateCommonNonArrayAttributes(JsonElement element, Map<String, String> updateDefaultValues, String actionType) {

        if (element.isJsonObject()) {
            JsonObject jsonObject = element.getAsJsonObject();
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                if (entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isString()
                        || entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isBoolean()
                ) {
                    if (entry.getValue().getAsJsonPrimitive().isString() && updateDefaultValues.containsKey(entry.getKey())) {
                        jsonObject.addProperty(entry.getKey(), updateDefaultValues.get(entry.getKey()));
                        if (actionType.equalsIgnoreCase("remove")) {
                            jsonObject.remove(entry.getKey());
                            break;
                        }
                    }

                    if (entry.getValue().getAsJsonPrimitive().isBoolean() && updateDefaultValues.containsKey(entry.getKey())) {
                        jsonObject.addProperty(entry.getKey(), Boolean.valueOf(updateDefaultValues.get(entry.getKey())));
                        if (actionType.equalsIgnoreCase("remove")) {
                            jsonObject.remove(entry.getKey());
                        }
                    }

                } else {
                    // Recursively update nested objects and arrays
                    updateCommonNonArrayAttributes(entry.getValue(), updateDefaultValues, actionType);
                }

            }
        }
        /*else if (element.isJsonArray()) {
            JsonArray jsonArray = element.getAsJsonArray();
            for (JsonElement arrayElement : jsonArray) {
                updateActivateCommonNonArrayAttributes(arrayElement, updateDefaultValues,actionType);
            }
        }*/

    }


    /**
     * @param originalJsonFilePath
     * @param updateJsonFilePath
     * @return
     */
    public static String replaceOriginalValuesMergeArrayObjectsOfTwoJsonFile(String originalJsonFilePath, String updateJsonFilePath) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();


        logger.info("Replacing Original Values Merging ArrayObjects Of Two JsonFile " +
                ", originalJsonFilePath='" + originalJsonFilePath + '\'' +
                ", updateJsonFilePath='" + updateJsonFilePath);

        String updatedJson = null;
        try (FileReader originalReader = new FileReader(originalJsonFilePath);
             FileReader updateReader = new FileReader(updateJsonFilePath)) {

            // Parse both JSON files into JsonObject
            JsonObject originalJson = JsonParser.parseReader(originalReader).getAsJsonObject();
            JsonObject updateJson = JsonParser.parseReader(updateReader).getAsJsonObject();

            // Merge the JSON objects
            JsonObject mergedJson = mergeJsonObjects(originalJson, updateJson);


            // Print the updated JSON to console
            updatedJson = gson.toJson(mergedJson);
            logger.info("Merged Json of files as below--------------------------- \n" + updatedJson);


        } catch (IOException e) {
            e.printStackTrace();
        }


        return updatedJson;
    }

    /**
     * @param original
     * @param update
     * @return
     */
    private static JsonObject mergeJsonObjects(JsonObject original, JsonObject update) {
        for (Map.Entry<String, JsonElement> entry : update.entrySet()) {
            String key = entry.getKey();
            JsonElement originalValue = original.get(key);
            JsonElement updateValue = entry.getValue();

            if (originalValue != null && originalValue.isJsonObject() && updateValue.isJsonObject()) {
                JsonObject mergedObject = mergeJsonObjects(originalValue.getAsJsonObject(), updateValue.getAsJsonObject());
                original.add(key, mergedObject);
            } else if (originalValue != null && originalValue.isJsonArray() && updateValue.isJsonArray()) {
                JsonArray mergedArray = mergeJsonArrays(originalValue.getAsJsonArray(), updateValue.getAsJsonArray());
                original.add(key, mergedArray);
            } else {
                original.add(key, updateValue);
            }
        }
        return original;
    }

    /**
     * @param original
     * @param update
     * @return
     */
    private static JsonArray mergeJsonArrays(JsonArray original, JsonArray update) {
        for (int i = 0; i < update.size(); i++) {
            JsonElement updateElement = update.get(i);
            if (i < original.size()) {
                JsonElement originalElement = original.get(i);
                if (originalElement.isJsonObject() && updateElement.isJsonObject()) {
                    JsonObject mergedElement = mergeJsonObjects(originalElement.getAsJsonObject(), updateElement.getAsJsonObject());
                    original.set(i, mergedElement);
                } else {
                    original.set(i, updateElement);
                }
            } else {
                original.add(updateElement);
            }
        }
        return original;
    }


    /**
     * @param element
     * @param updateDefaultValues
     * @param indexNumberOfAttribute
     * @param actionType
     */

    public static void updateAnyAttributeValueAtOccurrenceNumber(JsonElement element,
                                                                 Map<String, String> updateDefaultValues,
                                                                 int indexNumberOfAttribute,
                                                                 String actionType) {

        // Initialize keyOccurrenceNumber variable

        if (element.isJsonObject()) {
            JsonObject jsonObject = element.getAsJsonObject();
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                if (entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isString()
                        || entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isBoolean()
                ) {
                    if (
                            (entry.getValue().getAsJsonPrimitive().isString()||entry.getValue().getAsJsonPrimitive().isBoolean())
                                    && updateDefaultValues.containsKey(entry.getKey())) {
                        keyOccurrenceNumber++;
                        if(keyOccurrenceNumber==indexNumberOfAttribute) {
                            if (actionType.contains("remove")) {
                                jsonObject.remove(entry.getKey());
                            } else {
                                jsonObject.addProperty(entry.getKey(), updateDefaultValues.get(entry.getKey()));
                            }
                            break;
                        }
                    }
                } else {
                    // Recursively update nested objects and arrays
                    updateAnyAttributeValueAtOccurrenceNumber(entry.getValue(), updateDefaultValues,indexNumberOfAttribute, actionType);
                }
            }
        } else if (element.isJsonArray()) {
            JsonArray jsonArray = element.getAsJsonArray();
            for (JsonElement arrayElement : jsonArray) {
                updateAnyAttributeValueAtOccurrenceNumber(arrayElement, updateDefaultValues,indexNumberOfAttribute, actionType);
            }
        }
    }
}



