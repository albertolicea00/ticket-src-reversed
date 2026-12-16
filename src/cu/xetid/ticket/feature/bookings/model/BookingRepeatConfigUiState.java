package cu.xetid.ticket.feature.bookings.model;

import java.util.ArrayList;
import java.util.List;
import p086i9.f;
import p086i9.k;
import v1.d;

/* JADX INFO: loaded from: classes.dex */
public final class BookingRepeatConfigUiState {
    public static final int $stable = 8;
    private final Integer errorMessage;
    private ForIntervals intervalSelected;
    private final boolean isErrorSending;
    private final boolean isLoading;
    private final boolean isSuccessSending;
    private final List<Long> pickedDates;
    private Integer quantity;
    private final BookingRepeatRule ruleSelected;
    private final List<DaysOfWeek> selectedDays;
    private BookingRepeatType typeSelected;

    public BookingRepeatConfigUiState() {
        this(false, false, false, null, null, null, null, null, null, null, 1023, null);
    }

    public final boolean component1() {
        return this.isErrorSending;
    }

    public final ForIntervals component10() {
        return this.intervalSelected;
    }

    public final boolean component2() {
        return this.isSuccessSending;
    }

    public final boolean component3() {
        return this.isLoading;
    }

    public final Integer component4() {
        return this.errorMessage;
    }

    public final Integer component5() {
        return this.quantity;
    }

    public final List<DaysOfWeek> component6() {
        return this.selectedDays;
    }

    public final List<Long> component7() {
        return this.pickedDates;
    }

    public final BookingRepeatRule component8() {
        return this.ruleSelected;
    }

    public final BookingRepeatType component9() {
        return this.typeSelected;
    }

    public final BookingRepeatConfigUiState copy(boolean z10, boolean z11, boolean z12, Integer num, Integer num2, List<DaysOfWeek> list, List<Long> list2, BookingRepeatRule bookingRepeatRule, BookingRepeatType bookingRepeatType, ForIntervals forIntervals) {
        k.f(list, "selectedDays");
        k.f(list2, "pickedDates");
        k.f(bookingRepeatRule, "ruleSelected");
        k.f(bookingRepeatType, "typeSelected");
        k.f(forIntervals, "intervalSelected");
        return new BookingRepeatConfigUiState(z10, z11, z12, num, num2, list, list2, bookingRepeatRule, bookingRepeatType, forIntervals);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookingRepeatConfigUiState)) {
            return false;
        }
        BookingRepeatConfigUiState bookingRepeatConfigUiState = (BookingRepeatConfigUiState) obj;
        return this.isErrorSending == bookingRepeatConfigUiState.isErrorSending && this.isSuccessSending == bookingRepeatConfigUiState.isSuccessSending && this.isLoading == bookingRepeatConfigUiState.isLoading && k.a(this.errorMessage, bookingRepeatConfigUiState.errorMessage) && k.a(this.quantity, bookingRepeatConfigUiState.quantity) && k.a(this.selectedDays, bookingRepeatConfigUiState.selectedDays) && k.a(this.pickedDates, bookingRepeatConfigUiState.pickedDates) && this.ruleSelected == bookingRepeatConfigUiState.ruleSelected && this.typeSelected == bookingRepeatConfigUiState.typeSelected && this.intervalSelected == bookingRepeatConfigUiState.intervalSelected;
    }

    public final Integer getErrorMessage() {
        return this.errorMessage;
    }

    public final ForIntervals getIntervalSelected() {
        return this.intervalSelected;
    }

    public final List<Long> getPickedDates() {
        return this.pickedDates;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final BookingRepeatRule getRuleSelected() {
        return this.ruleSelected;
    }

    public final List<DaysOfWeek> getSelectedDays() {
        return this.selectedDays;
    }

    public final BookingRepeatType getTypeSelected() {
        return this.typeSelected;
    }

    public int hashCode() {
        int i = (((((this.isErrorSending ? 1231 : 1237) * 31) + (this.isSuccessSending ? 1231 : 1237)) * 31) + (this.isLoading ? 1231 : 1237)) * 31;
        Integer num = this.errorMessage;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.quantity;
        return this.intervalSelected.hashCode() + ((this.typeSelected.hashCode() + ((this.ruleSelected.hashCode() + d.a(this.pickedDates, d.a(this.selectedDays, (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31), 31)) * 31)) * 31);
    }

    public final boolean isErrorSending() {
        return this.isErrorSending;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isSuccessSending() {
        return this.isSuccessSending;
    }

    public final void setIntervalSelected(ForIntervals forIntervals) {
        k.f(forIntervals, "<set-?>");
        this.intervalSelected = forIntervals;
    }

    public final void setQuantity(Integer num) {
        this.quantity = num;
    }

    public final void setTypeSelected(BookingRepeatType bookingRepeatType) {
        k.f(bookingRepeatType, "<set-?>");
        this.typeSelected = bookingRepeatType;
    }

    public String toString() {
        return "BookingRepeatConfigUiState(isErrorSending=" + this.isErrorSending + ", isSuccessSending=" + this.isSuccessSending + ", isLoading=" + this.isLoading + ", errorMessage=" + this.errorMessage + ", quantity=" + this.quantity + ", selectedDays=" + this.selectedDays + ", pickedDates=" + this.pickedDates + ", ruleSelected=" + this.ruleSelected + ", typeSelected=" + this.typeSelected + ", intervalSelected=" + this.intervalSelected + ")";
    }

    public BookingRepeatConfigUiState(boolean z10, boolean z11, boolean z12, Integer num, Integer num2, List<DaysOfWeek> list, List<Long> list2, BookingRepeatRule bookingRepeatRule, BookingRepeatType bookingRepeatType, ForIntervals forIntervals) {
        k.f(list, "selectedDays");
        k.f(list2, "pickedDates");
        k.f(bookingRepeatRule, "ruleSelected");
        k.f(bookingRepeatType, "typeSelected");
        k.f(forIntervals, "intervalSelected");
        this.isErrorSending = z10;
        this.isSuccessSending = z11;
        this.isLoading = z12;
        this.errorMessage = num;
        this.quantity = num2;
        this.selectedDays = list;
        this.pickedDates = list2;
        this.ruleSelected = bookingRepeatRule;
        this.typeSelected = bookingRepeatType;
        this.intervalSelected = forIntervals;
    }

    public /* synthetic */ BookingRepeatConfigUiState(boolean z10, boolean z11, boolean z12, Integer num, Integer num2, List list, List list2, BookingRepeatRule bookingRepeatRule, BookingRepeatType bookingRepeatType, ForIntervals forIntervals, int i, f fVar) {
        this((i & 1) != 0 ? false : z10, (i & 2) != 0 ? false : z11, (i & 4) == 0 ? z12 : false, (i & 8) != 0 ? null : num, (i & 16) == 0 ? num2 : null, (i & 32) != 0 ? new ArrayList() : list, (i & 64) != 0 ? new ArrayList() : list2, (i & 128) != 0 ? BookingRepeatRule.FROM : bookingRepeatRule, (i & 256) != 0 ? BookingRepeatType.NONE : bookingRepeatType, (i & 512) != 0 ? ForIntervals.NONE : forIntervals);
    }
}
