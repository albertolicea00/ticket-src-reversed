package cu.xetid.ticket.feature.bookings.model;

import cu.xetid.ticket.recovered.DeliveryAssociatedBeneficiary;
import cu.xetid.ticket.recovered.DeliveryPoint;
import cu.xetid.ticket.recovered.DeliveryPointAdvanced;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Kotlin file facade with mappers from recovered delivery-point models to transport UI models. */
public final class TransportDataAdditionalKt {
    private TransportDataAdditionalKt() { }

    /** Parses a JSON list of points; any exception yields null. */
    public static TransportDataAdditionalList asInitialPoints(String json) {
        Objects.requireNonNull(json, "<this>");
        try {
            return TransportDataAdditionalList.dataFromJson(json);
        } catch (Exception unused) {
            return null;
        }
    }

    /**
     * actionType is parsed with Integer.parseInt (throws on non-numeric input). initialDate and endDate default
     * to null and progress to 0f.
     */
    public static TransportDataAdditional asUi(DeliveryPoint point) {
        Objects.requireNonNull(point, "<this>");
        int purposeCode = Integer.parseInt(point.getActionType());
        DeliveryPointAdvanced advanced = point.getAdvanced();
        return new TransportDataAdditional(point.getLatitude(), point.getLongitude(), point.getUuid(),
                point.getAssigned(), point.getIdentification(), point.getDescription(), purposeCode, null, null,
                point.getPickUpPoints(), point.getCheckPoints(), 0.0f, advanced != null ? asUi(advanced) : null);
    }

    public static String getStringCoordinates(Map<String, String> map) {
        Objects.requireNonNull(map, "<this>");
        return map.get("coordenadas");
    }

    public static TransportDataAdditionalBeneficiary asUi(DeliveryAssociatedBeneficiary beneficiary) {
        Objects.requireNonNull(beneficiary, "<this>");
        return new TransportDataAdditionalBeneficiary(beneficiary.getDni(), beneficiary.getPhone(),
                beneficiary.getAddress(), beneficiary.getName(), beneficiary.getLastname(), beneficiary.getEmail());
    }

    public static TransportDataAdditionalAdvanced asUi(DeliveryPointAdvanced advanced) {
        Objects.requireNonNull(advanced, "<this>");
        ArrayList<DeliveryAssociatedBeneficiary> source = advanced.getBeneficiaries();
        List<TransportDataAdditionalBeneficiary> beneficiaries = new ArrayList<>(source.size());
        for (DeliveryAssociatedBeneficiary beneficiary : source) beneficiaries.add(asUi(beneficiary));
        return new TransportDataAdditionalAdvanced(advanced.getPackaging(), advanced.getPeso(), advanced.getLargo(),
                advanced.getWidth(), advanced.getHeight(), beneficiaries);
    }
}
