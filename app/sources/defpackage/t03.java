package defpackage;

import android.app.DatePickerDialog;
import android.content.Context;
import android.view.Window;
import java.time.LocalDate;
import java.time.ZoneId;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t03 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ t03(pr4 pr4Var, Function1 function1, float f, uhl uhlVar, or4 or4Var) {
        this.b = (byte) 2;
        this.d = pr4Var;
        this.e = function1;
        this.c = f;
        this.f = uhlVar;
        this.g = or4Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.g;
        Object obj2 = this.f;
        float f = this.c;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                Float f2 = (Float) obj3;
                j39 j39Var = (j39) obj2;
                tfg tfgVar = (tfg) obj;
                Float f3 = (Float) ((w5x) obj4).getValue();
                if (f3 != null) {
                    float fFloatValue = f3.floatValue();
                    if (Intrinsics.b(fFloatValue, f2)) {
                        return new fp9(j39Var.q0((f * (tfgVar.b.size() - 1)) + (fFloatValue * tfgVar.b.size())));
                    }
                }
                return null;
            case 1:
                hs6 hs6Var = (hs6) obj2;
                ((omd) ((kmd) obj4)).c(8, true, true);
                as6 as6Var = new as6((Function1) obj, (byte) 0);
                LocalDate localDate = hs6Var.e;
                DatePickerDialog datePickerDialog = new DatePickerDialog((Context) obj3, as6Var, localDate.getYear(), localDate.getMonthValue() - 1, localDate.getDayOfMonth());
                datePickerDialog.getDatePicker().setMinDate(LocalDate.now(hs6Var.c).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
                Window window = datePickerDialog.getWindow();
                if (window != null) {
                    window.addFlags(2);
                    window.setDimAmount(f);
                }
                datePickerDialog.show();
                return Unit.a;
            default:
                pr4 pr4Var = (pr4) obj4;
                uhl uhlVar = (uhl) obj2;
                or4 or4Var = (or4) obj;
                float fFloatValue2 = (((Number) pr4Var.l()).floatValue() - ((Number) pr4Var.f()).floatValue()) / 1000.0f;
                float fFloatValue3 = ((Number) ((Function1) obj3).invoke(Float.valueOf(f))).floatValue();
                if (Math.abs(fFloatValue3 - ((Number) uhlVar.getValue()).floatValue()) > fFloatValue2 && or4Var.k((Comparable) uhlVar.getValue())) {
                    uhlVar.setValue(Float.valueOf(fFloatValue3));
                }
                return Unit.a;
        }
    }

    public /* synthetic */ t03(byte b, float f, Object obj, Object obj2, Object obj3, Object obj4) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.c = f;
    }
}
