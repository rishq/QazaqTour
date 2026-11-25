package defpackage;

import android.view.autofill.AutofillValue;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class axy extends cq4 {
    public boolean O;
    public Function1 P;
    public final h0x Q;

    public axy(boolean z, lgl lglVar, xig xigVar, boolean z2, boolean z3, put putVar, Function1 function1) {
        super(lglVar, xigVar, z2, z3, null, putVar, new kk4((byte) 7, function1, z));
        this.O = z;
        this.P = function1;
        this.Q = new h0x(this, (byte) 14);
    }

    @Override // defpackage.v1
    public final void f1(miv mivVar) {
        jiv.n(mivVar, this.O ? bxy.On : bxy.Off);
        y41 y41Var = ss4.h;
        liv livVar = hiv.s;
        dgh[] dghVarArr = jiv.a;
        dgh dghVar = dghVarArr[9];
        mivVar.d(livVar, y41Var);
        x51 x51Var = new x51(AutofillValue.forToggle(this.O));
        liv livVar2 = hiv.t;
        dgh dghVar2 = dghVarArr[10];
        mivVar.d(livVar2, x51Var);
        jiv.d(mivVar, new zwy(mivVar, (byte) 0));
    }
}
