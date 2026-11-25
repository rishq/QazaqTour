package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class no00 extends du8 implements fm5 {
    public gw7 r;
    public Function1 s;
    public boolean t;
    public Function1 u;
    public final mo00 v;
    public final mo00 w;
    public final sm3 x;
    public final uwx y;

    public no00(gw7 gw7Var, f820 f820Var, of30 of30Var) {
        gw7Var.getClass();
        this.r = gw7Var;
        this.s = f820Var;
        this.t = true;
        this.u = of30Var;
        this.v = new mo00(this, (byte) 0);
        this.w = new mo00(this, (byte) 1);
        this.x = ut3.I(Integer.MAX_VALUE, null, null, 6);
        sey seyVar = new sey(this, null, (byte) 27);
        msq msqVar = owx.a;
        uwx uwxVar = new uwx(null, null, null, es6.m);
        uwxVar.s = seyVar;
        c1(uwxVar);
        this.y = uwxVar;
    }

    public final void f1(gw7 gw7Var, Function1 function1, Function1 function2) {
        gw7Var.getClass();
        function2.getClass();
        this.s = function1;
        this.u = function2;
        if (Intrinsics.f(this.r, gw7Var) && this.t) {
            return;
        }
        this.r = gw7Var;
        this.t = true;
        this.y.e1();
    }
}
