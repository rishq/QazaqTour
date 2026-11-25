package defpackage;

import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.SingleDateSelector;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class olk extends o6o {
    public final /* synthetic */ MaterialDatePicker a;

    public olk(MaterialDatePicker materialDatePicker) {
        this.a = materialDatePicker;
    }

    @Override // defpackage.o6o
    public final void a() {
        this.a.L.setEnabled(false);
    }

    @Override // defpackage.o6o
    public final void b(Object obj) {
        MaterialDatePicker materialDatePicker = this.a;
        materialDatePicker.g0();
        materialDatePicker.L.setEnabled(((SingleDateSelector) materialDatePicker.c0()).b != null);
    }
}
