package cu.xetid.ticket.feature.bookings.repeat;

import E4.c;
import X1.N;
import cu.xetid.ticket.feature.bookings.model.BookingRepeatConfigUiState;
import p241z9.V;
import p241z9.i0;

/* JADX INFO: loaded from: classes.dex */
public final class BookingRepeatConfigVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f15738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f15739c = V.c(new BookingRepeatConfigUiState(false, false, false, null, null, null, null, null, null, null, 1023, null));

    public BookingRepeatConfigVM(c cVar) {
        this.f15738b = cVar;
    }

    public final void e() {
        i0 i0Var;
        Object value;
        BookingRepeatConfigUiState bookingRepeatConfigUiState;
        do {
            i0Var = this.f15739c;
            value = i0Var.getValue();
            bookingRepeatConfigUiState = (BookingRepeatConfigUiState) value;
        } while (!i0Var.j(value, bookingRepeatConfigUiState.copy((1022 & 1) != 0 ? bookingRepeatConfigUiState.isErrorSending : false, (1022 & 2) != 0 ? bookingRepeatConfigUiState.isSuccessSending : false, (1022 & 4) != 0 ? bookingRepeatConfigUiState.isLoading : false, (1022 & 8) != 0 ? bookingRepeatConfigUiState.errorMessage : null, (1022 & 16) != 0 ? bookingRepeatConfigUiState.quantity : null, (1022 & 32) != 0 ? bookingRepeatConfigUiState.selectedDays : null, (1022 & 64) != 0 ? bookingRepeatConfigUiState.pickedDates : null, (1022 & 128) != 0 ? bookingRepeatConfigUiState.ruleSelected : null, (1022 & 256) != 0 ? bookingRepeatConfigUiState.typeSelected : null, (1022 & 512) != 0 ? bookingRepeatConfigUiState.intervalSelected : null)));
    }

    public final void f() {
        i0 i0Var;
        Object value;
        BookingRepeatConfigUiState bookingRepeatConfigUiState;
        do {
            i0Var = this.f15739c;
            value = i0Var.getValue();
            bookingRepeatConfigUiState = (BookingRepeatConfigUiState) value;
        } while (!i0Var.j(value, bookingRepeatConfigUiState.copy((1022 & 1) != 0 ? bookingRepeatConfigUiState.isErrorSending : false, (1022 & 2) != 0 ? bookingRepeatConfigUiState.isSuccessSending : false, (1022 & 4) != 0 ? bookingRepeatConfigUiState.isLoading : false, (1022 & 8) != 0 ? bookingRepeatConfigUiState.errorMessage : null, (1022 & 16) != 0 ? bookingRepeatConfigUiState.quantity : null, (1022 & 32) != 0 ? bookingRepeatConfigUiState.selectedDays : null, (1022 & 64) != 0 ? bookingRepeatConfigUiState.pickedDates : null, (1022 & 128) != 0 ? bookingRepeatConfigUiState.ruleSelected : null, (1022 & 256) != 0 ? bookingRepeatConfigUiState.typeSelected : null, (1022 & 512) != 0 ? bookingRepeatConfigUiState.intervalSelected : null)));
    }
}
