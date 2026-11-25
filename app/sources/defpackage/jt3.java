package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jt3 implements j39 {
    public ln3 b = r9a.b;
    public vn2 c;
    public dvh d;
    public hw e;

    public final vn2 a(Function1 function1) {
        return c(new ht3(function1, (byte) 0));
    }

    @Override // defpackage.j39
    public final float b() {
        return this.b.b().b();
    }

    public final vn2 c(Function1 function1) {
        vn2 vn2Var = new vn2();
        vn2Var.b = function1;
        this.c = vn2Var;
        return vn2Var;
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.b.b().u0();
    }
}
