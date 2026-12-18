package cu.xetid.ticket.feature.bookings.model;

import cu.xetid.ticket.recovered.TransportConduceData;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Kotlin data class; defaults: conduces = emptyList(), both sheets hidden, workId = -1. */
public final class TransportUiState {
    private final List<TransportConduceData> conduces;
    private final boolean isConduceBSVisible;
    private final boolean isManageConduceBSVisible;
    private final int workId;

    public TransportUiState() { this(Collections.<TransportConduceData>emptyList(), false, false, -1); }

    public TransportUiState(List<TransportConduceData> conduces, boolean isConduceBSVisible,
                            boolean isManageConduceBSVisible, int workId) {
        this.conduces = Objects.requireNonNull(conduces, "conduces");
        this.isConduceBSVisible = isConduceBSVisible;
        this.isManageConduceBSVisible = isManageConduceBSVisible;
        this.workId = workId;
    }

    public List<TransportConduceData> getConduces() { return conduces; }
    public boolean isConduceBSVisible() { return isConduceBSVisible; }
    public boolean isManageConduceBSVisible() { return isManageConduceBSVisible; }
    public int getWorkId() { return workId; }

    public TransportUiState copy(List<TransportConduceData> conduces, boolean isConduceBSVisible,
                                 boolean isManageConduceBSVisible, int workId) {
        return new TransportUiState(conduces, isConduceBSVisible, isManageConduceBSVisible, workId);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TransportUiState)) return false;
        TransportUiState other = (TransportUiState) o;
        return conduces.equals(other.conduces) && isConduceBSVisible == other.isConduceBSVisible
                && isManageConduceBSVisible == other.isManageConduceBSVisible && workId == other.workId;
    }

    @Override public int hashCode() {
        int result = conduces.hashCode();
        result = result * 31 + Boolean.hashCode(isConduceBSVisible);
        result = result * 31 + Boolean.hashCode(isManageConduceBSVisible);
        return result * 31 + workId;
    }

    @Override public String toString() {
        return "TransportUiState(conduces=" + conduces + ", isConduceBSVisible=" + isConduceBSVisible
                + ", isManageConduceBSVisible=" + isManageConduceBSVisible + ", workId=" + workId + ")";
    }
}
