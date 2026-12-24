package utils.api.request;

import org.apache.logging.log4j.Logger;
//import utils.BaseClass;
//import utils.ConfigurationReader;

import java.util.HashMap;
import java.util.Map;

/**
 * RequestPojo class
 *
 * @author touheed.aslam#P3223317
 * @version 4.3
 * @updated 24-May-24
 * @since 4.3
 */
public class RequestBuilderUtils {

//    ConfigurationReader configurationReader;

    String testenv;

    Map<String, String> environmentMap = null;

    private Map<String, String> deviceInquiryRequestBuilderObjectCreator() {

        Map<String, String> defaultValueMap = new HashMap<>();

//        configurationReader = new ConfigurationReader();
//        testenv = configurationReader.getTestEnv();
//        environmentMap = BaseClass.setupEnvironment(testenv);


        defaultValueMap
                .put("returnURL", defaultValueMap
                        .getOrDefault("returnURL",
                                environmentMap.get("returnURL")));

        defaultValueMap
                .put("asyncErrorURL", defaultValueMap
                        .getOrDefault("asyncErrorURL",
                                environmentMap.get("asyncURL")));

        return defaultValueMap;
    }

    public  void updateDefaultValueMapInput(Map<String, String> updateDefaultValueMapInput,
                                            Logger logger,
                                            Map<String, String> defaultValueMap){
        for( String keyAttributeInput :updateDefaultValueMapInput.keySet()){

            String attributeValue = null;
            if (updateDefaultValueMapInput.get(keyAttributeInput) != null) {
                attributeValue = updateDefaultValueMapInput.get(keyAttributeInput).equals("removeAttribute")
                        ? null
                        : updateDefaultValueMapInput.get(keyAttributeInput);

            }
            logger.info(keyAttributeInput+" value Set---" + attributeValue);
            defaultValueMap.put(keyAttributeInput, attributeValue);
        }
    }
}
