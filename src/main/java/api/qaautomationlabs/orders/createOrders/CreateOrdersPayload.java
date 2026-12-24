package api.qaautomationlabs.orders.createOrders;

import java.util.Map;

public class CreateOrdersPayload {

    public  String createOrderGetRequestPayloadFromJsonFileWithoutUpdate(String orderType)
    {
        return CreateOrdersFactory.createOrder(orderType,"GetRequestPayloadFromJsonFileWithoutUpdate",null,
                null, null, null, null,null, null,  null, null);
    }

    public  String createOrderAppendPrefixSuffixValuesToDefaultAttributeValues(String orderType, String prefixValues, String suffixValues )
    {
        return CreateOrdersFactory.createOrder(orderType,"appendPrefixSuffixValuesToDefaultAttributeValues",null,
                null, null, null, null,null, prefixValues,  suffixValues, null);
    }

    public String createOrderUpdateAnyAttributeValueAtOccurrenceNumber(String orderType, Map<String, String> updateDefaultValues, String OccurrenceNumber, String actionType) {
        return CreateOrdersFactory.createOrder(orderType, "updateAnyAttributeValueAtOccurrenceNumber", actionType,
                updateDefaultValues, null, OccurrenceNumber, null, null, null, null, null);

    }
    public String createOrderReplaceOriginalValuesMergeArrayObjectsOfTwoJsonFile(String originalJsonFileName, String updateJsonFileName) {
        return CreateOrdersFactory.createOrder(originalJsonFileName, updateJsonFileName);
    }

    public String createOrderUpdateUniqueAttributeValues(String orderType,Map<String ,String> updateDefaultValues)
    {
       /* for(String attributeInput:updateDefaultValues.keySet()){
            createOrderSubscriberValidator.validatecreateOrderNotArrayAttributesInput(attributeInput);
        }*/
        return CreateOrdersFactory.createOrder(orderType,"updateUniqueAttributeValues","replace",
                updateDefaultValues, null, null, null,null, null,  null, null);
    }

    public String createOrderUpdateAttributeInArrayAtSpecificIndex(String orderType,Map<String ,String> updateDefaultValues,String tagNameOfArrayObject,String arrayIndexOfAttribute,String attributeNameofArrayObject)
    {
        /*for(String attributeInput:updateDefaultValues.keySet()){
            createOrderSubscriberValidator.validatecreateOrderArrayAttributesInput(attributeInput);
        }*/
        return CreateOrdersFactory.createOrder(orderType,"updateAttributeInArrayAtSpecificIndex","replace",
                updateDefaultValues, tagNameOfArrayObject, arrayIndexOfAttribute, attributeNameofArrayObject,null, null,  null, null);
    }
    public String createOrderUpdatecreateOrderCommonNonarrayAttributes(String orderType,Map<String ,String> updateDefaultValues,String actionType)
    {
       /* for(String attributeInput:updateDefaultValues.keySet()){
            createOrderSubscriberValidator.validatecreateOrderCommonNonArrayAttributesInput(attributeInput);
        }*/

        return CreateOrdersFactory.createOrder(orderType,"updateCommonNonArrayAttributes",actionType,
                updateDefaultValues, null, null, null,null, null,  null, null);
    }
    public String createOrderRemoveMatchingTagOrAttributes(String orderType, Map<String ,String> updateDefaultValues)
    {

       /* for(String attributeInput:updateDefaultValues.keySet()){
            createOrderSubscriberValidator.validatecreateOrderNotArrayAttributesInput(attributeInput);
            createOrderSubscriberValidator.validatecreateOrderNotHeaderTagInput(attributeInput);
        }*/
       return CreateOrdersFactory.createOrder(orderType,"removeMatchingTagOrAttributes","remove",
                updateDefaultValues, null, null, null,null, null,  null, null);
    }

    public String createOrderRemoveAttributeInArrayAtSpecificIndex(String orderType,Map<String ,String> updateDefaultValues,String tagNameOfArrayObject,String arrayIndexOfAttribute,String attributeNameofArrayObject)
    {
        /*for (String attributeInput : updateDefaultValues.keySet()) {
            createOrderSubscriberValidator.validatecreateOrderArrayAttributesInput(attributeInput);
            createOrderSubscriberValidator.validatecreateOrderNotHeaderTagInput(attributeInput);
        }*/
        return CreateOrdersFactory.createOrder(orderType,"updateAttributeInArrayAtSpecificIndex","remove",
                updateDefaultValues, tagNameOfArrayObject, arrayIndexOfAttribute, attributeNameofArrayObject,null, null,  null, null);
    }




}


