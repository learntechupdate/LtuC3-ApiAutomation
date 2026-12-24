package api.qaautomationlabs.orders.createOrders;


//import utils.api.generic.GenericNeValidatorUtils;

/**
 * ActivateValidator class
 *
 * @author touheed.aslam#P3223317
 * @version 4.8
 * @updated 04-Jul-24
 * @since 4.8
 */
public class CreateOrdersValidator {


    public static void validateActivateCommonNonArrayAttributesInput(String input) throws IllegalArgumentException {

//        GenericNeValidatorUtils.validateInputInEnum(ActivateCommonNonArrayAttributesEnum.class, input); // Valid input

    }

    public static void validateActivateArrayAttributesInput(String input) throws IllegalArgumentException {

//        GenericNeValidatorUtils.validateInputInEnum(ActivateArrayAttributesEnum.class, input); // Valid input
    }


    // Method to validate input against enum values
    public static void validateActivateNotArrayAttributesInput(String input) throws IllegalArgumentException {

//        GenericNeValidatorUtils.validateInputNotInEnum(ActivateArrayAttributesEnum.class, input); // Valid input


    }

    public static void validateActivateNotHeaderTagInput(String input) throws IllegalArgumentException {
//        GenericNeValidatorUtils.validateInputNotInEnum(ActivateHeaderAttributesEnum.class, input); // Valid input

    }


    public enum ActivateHeaderAttributesEnum {
        messageHeader,
        data,
        subOrder
    }

    public enum ActivateArrayAttributesEnum {
        type,
        value,
        featureCode,
        subscribe,
        name
    }

    public enum ActivateCommonNonArrayAttributesEnum {
        type
    }

    public enum ActivateUniqueAttributesEnum {
        serviceId,
        requestType,
        referenceNumber,
        returnURL,
        asyncErrorURL,
        zipCode,
        billCycleResetDay,
        planCode,
        subscriberGroupCd,
        subscriberGroupTypeCd,

        accountNumber,

        contextId,

        channel

    }


}
