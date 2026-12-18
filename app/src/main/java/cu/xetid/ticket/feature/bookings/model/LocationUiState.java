package cu.xetid.ticket.feature.bookings.model;

import java.util.Objects;

/** Kotlin data class; defaults: coordinates = "", error = null. */
public final class LocationUiState {
    private final String coordinates;
    private final LocationError error;

    public LocationUiState() { this("", null); }

    public LocationUiState(String coordinates, LocationError error) {
        this.coordinates = Objects.requireNonNull(coordinates, "coordinates");
        this.error = error;
    }

    public String getCoordinates() { return coordinates; }
    public LocationError getError() { return error; }

    public LocationUiState copy(String coordinates, LocationError error) { return new LocationUiState(coordinates, error); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LocationUiState)) return false;
        LocationUiState other = (LocationUiState) o;
        return coordinates.equals(other.coordinates) && error == other.error;
    }

    @Override public int hashCode() { return coordinates.hashCode() * 31 + (error == null ? 0 : error.hashCode()); }

    @Override public String toString() { return "LocationUiState(coordinates=" + coordinates + ", error=" + error + ")"; }
}
