package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xdy extends du8 {
    public Function1 r;
    public Function1 s;
    public Function0 t;
    public gw7 u;
    public boolean v;
    public final sm3 w;
    public final uwx x;

    public xdy(of30 of30Var, of30 of30Var2, zb10 zb10Var, gw7 gw7Var) {
        gw7Var.getClass();
        this.r = of30Var;
        this.s = of30Var2;
        this.t = zb10Var;
        this.u = gw7Var;
        this.v = true;
        this.w = ut3.I(Integer.MAX_VALUE, null, null, 6);
        mtv mtvVar = new mtv(this, null, (byte) 29);
        msq msqVar = owx.a;
        uwx uwxVar = new uwx(null, null, null, es6.m);
        uwxVar.s = mtvVar;
        c1(uwxVar);
        this.x = uwxVar;
    }

    public final void f1(Function1 function1, Function1 function2, Function0 function0, gw7 gw7Var) {
        function1.getClass();
        function2.getClass();
        function0.getClass();
        gw7Var.getClass();
        boolean zF = Intrinsics.f(this.u, gw7Var);
        this.r = function1;
        this.s = function2;
        this.v = true;
        this.t = function0;
        if (zF) {
            return;
        }
        this.u = gw7Var;
        this.x.e1();
    }
}
