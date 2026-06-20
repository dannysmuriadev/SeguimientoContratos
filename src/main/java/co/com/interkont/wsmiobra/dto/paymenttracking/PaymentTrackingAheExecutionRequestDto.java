package co.com.interkont.wsmiobra.dto.paymenttracking;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentTrackingAheExecutionRequestDto {

    private String executionAnalysis;

    @NotNull(message = "El campo Entregas es obligatorio.")
    @Valid
    private List<DeliveryDto> deliveries;

    public String getExecutionAnalysis() {
        return executionAnalysis;
    }

    public void setExecutionAnalysis(String executionAnalysis) {
        this.executionAnalysis = executionAnalysis;
    }

    public List<DeliveryDto> getDeliveries() {
        return deliveries;
    }

    public void setDeliveries(List<DeliveryDto> deliveries) {
        this.deliveries = deliveries;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DeliveryDto {
        @NotBlank(message = "El campo Item/KIT es obligatorio.")
        private String activityKit;

        private String itemKit;

        @NotBlank(message = "El campo Departamento es obligatorio.")
        private String department;

        @NotBlank(message = "El campo Municipio es obligatorio.")
        private String municipality;

        @NotNull(message = "El campo Cantidad Entregada es obligatorio.")
        @Min(value = 1, message = "El campo Cantidad Entregada debe ser mayor o igual a 1.")
        private Integer quantity;

        private Integer deliveredQuantity;

        public String getActivityKit() {
            return activityKit;
        }

        public void setActivityKit(String activityKit) {
            this.activityKit = activityKit;
        }

        public String getItemKit() {
            return itemKit;
        }

        public void setItemKit(String itemKit) {
            this.itemKit = itemKit;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        public String getMunicipality() {
            return municipality;
        }

        public void setMunicipality(String municipality) {
            this.municipality = municipality;
        }

        public Integer getQuantity() {
            return quantity;
        }

        public void setQuantity(Integer quantity) {
            this.quantity = quantity;
        }

        public Integer getDeliveredQuantity() {
            return deliveredQuantity;
        }

        public void setDeliveredQuantity(Integer deliveredQuantity) {
            this.deliveredQuantity = deliveredQuantity;
        }
    }
}
