package api.qaautomationlabs.orders.createOrders;

import utils.api.request.RequestBuilderFactoryUtils;

import java.util.Map;

/**
 * CreateOrdersFactory class
 *
 * @author touheed.aslam#P3223317
 * @version 4.8
 * @updated 29-Jun-24
 * @since 4.8
 */
public class CreateOrdersFactory {

    static String baseFilePath = "./src/test/resources/request-payload-json-testingplayground/orders/";

    public static String createOrder(String orderType, String updateType, String actionType,
                                     Map<String, String> defaultValueMap, String tagNameOfArrayObject, String arrayIndexOfAttribute, String attributeNameofArrayObject, String removeAttribute, String prefixValues, String suffixValues, String testJsonFileName) {

        String defaultJsonPayloadFilePath = null;

        defaultJsonPayloadFilePath = testJsonFileName != null ?
                baseFilePath + testJsonFileName + ".json" :
                switch (orderType.toLowerCase()) {
                    case "singleorder" -> baseFilePath + "singleOrderPayload";
                    case "bulkorder" -> baseFilePath + "bulkOrderPayload";
                    default -> throw new IllegalStateException("Unexpected value: " + orderType);
                };

        return RequestBuilderFactoryUtils.requestBuilder(baseFilePath, defaultJsonPayloadFilePath, updateType, actionType,
                defaultValueMap, tagNameOfArrayObject, arrayIndexOfAttribute, attributeNameofArrayObject, removeAttribute, prefixValues, suffixValues, testJsonFileName);
    }

    public static String createOrder(String originalJsonFileName, String updateJsonFileName) {
        return RequestBuilderFactoryUtils.requestBuilder( baseFilePath, originalJsonFileName,  updateJsonFileName);

    }


}