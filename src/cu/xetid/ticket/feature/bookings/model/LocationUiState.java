package cu.xetid.ticket.feature.bookings.model;

import p086i9.f;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class LocationUiState {
    public static final int $stable = 0;
    private final String coordinates;
    private final LocationError error;

    /* JADX WARN: Multi-variable type inference failed */
    public LocationUiState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ LocationUiState copy$default(LocationUiState locationUiState, String str, LocationError locationError, int i, Object obj) {
        if ((i & 1) != 0) {
            str = locationUiState.coordinates;
        }
        if ((i & 2) != 0) {
            locationError = locationUiState.error;
        }
        return locationUiState.copy(str, locationError);
    }

    public final String component1() {
        return this.coordinates;
    }

    public final LocationError component2() {
        return this.error;
    }

    public final LocationUiState copy(String str, LocationError locationError) {
        k.f(str, "coordinates");
        return new LocationUiState(str, locationError);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationUiState)) {
            return false;
        }
        LocationUiState locationUiState = (LocationUiState) obj;
        return k.a(this.coordinates, locationUiState.coordinates) && this.error == locationUiState.error;
    }

    public final String getCoordinates() {
        return this.coordinates;
    }

    public final LocationError getError() {
        return this.error;
    }

    public int hashCode() {
        int iHashCode = this.coordinates.hashCode() * 31;
        LocationError locationError = this.error;
        return iHashCode + (locationError == null ? 0 : locationError.hashCode());
    }

    public String toString() {
        return "LocationUiState(coordinates=" + this.coordinates + ", error=" + this.error + ")";
    }

    public LocationUiState(String str, LocationError locationError) {
        k.f(str, "coordinates");
        this.coordinates = str;
        this.error = locationError;
    }

    public /* synthetic */ LocationUiState(String str, LocationError locationError, int i, f fVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : locationError);
    }
}
