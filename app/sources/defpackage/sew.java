package defpackage;

import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.datepicker.b;
import com.google.android.material.datepicker.h;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sew extends b {
    public final /* synthetic */ h h;
    public final /* synthetic */ SingleDateSelector i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sew(SingleDateSelector singleDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, h hVar) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.i = singleDateSelector;
        this.h = hVar;
    }
}
