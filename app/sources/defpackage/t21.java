package defpackage;

import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t21 implements zv2 {
    public final a41 a;
    public final fw2 b;
    public final AutofillManager c;
    public final AutofillId d;

    public t21(a41 a41Var, fw2 fw2Var) {
        this.a = a41Var;
        this.b = fw2Var;
        AutofillManager autofillManager = (AutofillManager) a41Var.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            k530.f("Autofill service could not be located.");
            throw null;
        }
        this.c = autofillManager;
        a41Var.setImportantForAutofill(1);
        AutofillId autofillId = a41Var.getAutofillId();
        if (autofillId == null) {
            throw u.y("Required value was null.");
        }
        this.d = autofillId;
    }
}
