package co.com.interkont.wsmiobra.config;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "payment.tracking.initializer")
public class PaymentTrackingInitializerContractTypeConfig {

    private Map<Integer, String> contractTypeById = new HashMap<Integer, String>();

    public Map<Integer, String> getContractTypeById() {
        return contractTypeById;
    }

    public void setContractTypeById(Map<Integer, String> contractTypeById) {
        this.contractTypeById = contractTypeById;
    }
}
