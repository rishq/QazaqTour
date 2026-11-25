package defpackage;

import android.view.autofill.AutofillValue;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zwy implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ miv c;

    public /* synthetic */ zwy(miv mivVar, byte b) {
        this.b = b;
        this.c = mivVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean boolValueOf;
        byte b = this.b;
        boolean z = false;
        miv mivVar = this.c;
        x51 x51Var = (x51) obj;
        switch (b) {
            case 0:
                AutofillValue autofillValue = x51Var.a;
                boolValueOf = autofillValue.isToggle() ? Boolean.valueOf(autofillValue.getToggleValue()) : null;
                if (boolValueOf != null) {
                    jiv.n(mivVar, boolValueOf.booleanValue() ? bxy.On : bxy.Off);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                AutofillValue autofillValue2 = x51Var.a;
                boolValueOf = autofillValue2.isToggle() ? Boolean.valueOf(autofillValue2.getToggleValue()) : null;
                if (boolValueOf != null) {
                    jiv.n(mivVar, boolValueOf.booleanValue() ? bxy.On : bxy.Off);
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
