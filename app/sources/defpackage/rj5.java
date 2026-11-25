package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rj5 extends fnl {
    public final qj5 h;
    public final gh5 i;
    public Function1 j;
    public Function1 k;
    public Function1 l;
    public Function1 m;

    public rj5(qj5 qj5Var, String str, gh5 gh5Var) {
        super(qj5Var, -1, str);
        this.h = qj5Var;
        this.i = gh5Var;
    }

    @Override // defpackage.fnl
    public final enl a() {
        pj5 pj5Var = (pj5) super.a();
        pj5Var.i = this.j;
        pj5Var.j = this.k;
        pj5Var.k = this.l;
        pj5Var.l = this.m;
        return pj5Var;
    }

    @Override // defpackage.fnl
    public final enl b() {
        return new pj5(this.h, this.i);
    }

    public final void c(Function1 function1) {
        this.j = function1;
    }

    public final void d(Function1 function1) {
        this.k = function1;
    }

    public final void e(Function1 function1) {
        this.l = function1;
    }

    public final void f(Function1 function1) {
        this.m = function1;
    }

    public rj5(qj5 qj5Var, ceh cehVar, Map map, gh5 gh5Var) {
        super(qj5Var, cehVar, map);
        this.h = qj5Var;
        this.i = gh5Var;
    }
}
