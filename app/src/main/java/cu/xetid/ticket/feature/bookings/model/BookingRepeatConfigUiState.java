package cu.xetid.ticket.feature.bookings.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Kotlin data class; quantity, typeSelected and intervalSelected are vars. Defaults: flags = false, errorMessage and
 * quantity = null, selectedDays and pickedDates = new ArrayList, ruleSelected = FROM, typeSelected = NONE,
 * intervalSelected = NONE.
 */
public final class BookingRepeatConfigUiState {
    private final boolean isErrorSending;
    private final boolean isSuccessSending;
    private final boolean isLoading;
    private final Integer errorMessage;
    private Integer quantity;
    private final List<DaysOfWeek> selectedDays;
    private final List<Long> pickedDates;
    private final BookingRepeatRule ruleSelected;
    private BookingRepeatType typeSelected;
    private ForIntervals intervalSelected;

    public BookingRepeatConfigUiState() {
        this(false, false, false, null, null, new ArrayList<DaysOfWeek>(), new ArrayList<Long>(),
                BookingRepeatRule.FROM, BookingRepeatType.NONE, ForIntervals.NONE);
    }

    public BookingRepeatConfigUiState(boolean isErrorSending, boolean isSuccessSending, boolean isLoading,
                                      Integer errorMessage, Integer quantity, List<DaysOfWeek> selectedDays,
                                      List<Long> pickedDates, BookingRepeatRule ruleSelected,
                                      BookingRepeatType typeSelected, ForIntervals intervalSelected) {
        this.isErrorSending = isErrorSending;
        this.isSuccessSending = isSuccessSending;
        this.isLoading = isLoading;
        this.errorMessage = errorMessage;
        this.quantity = quantity;
        this.selectedDays = Objects.requireNonNull(selectedDays, "selectedDays");
        this.pickedDates = Objects.requireNonNull(pickedDates, "pickedDates");
        this.ruleSelected = Objects.requireNonNull(ruleSelected, "ruleSelected");
        this.typeSelected = Objects.requireNonNull(typeSelected, "typeSelected");
        this.intervalSelected = Objects.requireNonNull(intervalSelected, "intervalSelected");
    }

    public boolean isErrorSending() { return isErrorSending; }
    public boolean isSuccessSending() { return isSuccessSending; }
    public boolean isLoading() { return isLoading; }
    public Integer getErrorMessage() { return errorMessage; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public List<DaysOfWeek> getSelectedDays() { return selectedDays; }
    public List<Long> getPickedDates() { return pickedDates; }
    public BookingRepeatRule getRuleSelected() { return ruleSelected; }
    public BookingRepeatType getTypeSelected() { return typeSelected; }
    public void setTypeSelected(BookingRepeatType typeSelected) { this.typeSelected = Objects.requireNonNull(typeSelected, "<set-?>"); }
    public ForIntervals getIntervalSelected() { return intervalSelected; }
    public void setIntervalSelected(ForIntervals intervalSelected) { this.intervalSelected = Objects.requireNonNull(intervalSelected, "<set-?>"); }

    public BookingRepeatConfigUiState copy(boolean isErrorSending, boolean isSuccessSending, boolean isLoading,
                                           Integer errorMessage, Integer quantity, List<DaysOfWeek> selectedDays,
                                           List<Long> pickedDates, BookingRepeatRule ruleSelected,
                                           BookingRepeatType typeSelected, ForIntervals intervalSelected) {
        return new BookingRepeatConfigUiState(isErrorSending, isSuccessSending, isLoading, errorMessage, quantity,
                selectedDays, pickedDates, ruleSelected, typeSelected, intervalSelected);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookingRepeatConfigUiState)) return false;
        BookingRepeatConfigUiState other = (BookingRepeatConfigUiState) o;
        return isErrorSending == other.isErrorSending && isSuccessSending == other.isSuccessSending
                && isLoading == other.isLoading && Objects.equals(errorMessage, other.errorMessage)
                && Objects.equals(quantity, other.quantity) && selectedDays.equals(other.selectedDays)
                && pickedDates.equals(other.pickedDates) && ruleSelected == other.ruleSelected
                && typeSelected == other.typeSelected && intervalSelected == other.intervalSelected;
    }

    @Override public int hashCode() {
        int result = Boolean.hashCode(isErrorSending);
        result = result * 31 + Boolean.hashCode(isSuccessSending);
        result = result * 31 + Boolean.hashCode(isLoading);
        result = result * 31 + Objects.hashCode(errorMessage);
        result = result * 31 + Objects.hashCode(quantity);
        result = result * 31 + selectedDays.hashCode();
        result = result * 31 + pickedDates.hashCode();
        result = result * 31 + ruleSelected.hashCode();
        result = result * 31 + typeSelected.hashCode();
        return result * 31 + intervalSelected.hashCode();
    }

    @Override public String toString() {
        return "BookingRepeatConfigUiState(isErrorSending=" + isErrorSending + ", isSuccessSending=" + isSuccessSending
                + ", isLoading=" + isLoading + ", errorMessage=" + errorMessage + ", quantity=" + quantity
                + ", selectedDays=" + selectedDays + ", pickedDates=" + pickedDates + ", ruleSelected=" + ruleSelected
                + ", typeSelected=" + typeSelected + ", intervalSelected=" + intervalSelected + ")";
    }
}
