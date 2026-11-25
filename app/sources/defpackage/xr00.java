package defpackage;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xr00 extends cq4 {
    public bxy O;

    @Override // defpackage.v1
    public final void f1(miv mivVar) {
        jiv.n(mivVar, this.O);
        y41 y41Var = ss4.h;
        liv livVar = hiv.s;
        dgh[] dghVarArr = jiv.a;
        dgh dghVar = dghVarArr[9];
        mivVar.d(livVar, y41Var);
        x51 x51Var = new x51(AutofillValue.forToggle(this.O != bxy.Indeterminate));
        liv livVar2 = hiv.t;
        dgh dghVar2 = dghVarArr[10];
        mivVar.d(livVar2, x51Var);
        jiv.d(mivVar, new zwy(mivVar, (byte) 1));
    }
}
