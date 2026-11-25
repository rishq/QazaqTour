package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bgx extends du8 implements vsq, tld, xmd {
    public Function0 r;
    public boolean s;
    public final uwx t;

    public bgx(Function0 function0) {
        this.r = function0;
        s51 s51Var = new s51(this, (byte) 3);
        msq msqVar = owx.a;
        uwx uwxVar = new uwx(null, null, null, s51Var);
        c1(uwxVar);
        this.t = uwxVar;
    }

    @Override // defpackage.vsq
    public final long b0() {
        jp9 jp9Var = iym.m;
        j39 j39Var = ln1.y0(this).z;
        jp9Var.getClass();
        int i = l7z.b;
        return b3j.F(j39Var.N(10.0f), j39Var.N(40.0f), j39Var.N(10.0f), j39Var.N(40.0f));
    }

    @Override // defpackage.vsq
    public final void m0() {
        this.t.m0();
    }

    @Override // defpackage.vsq
    public final void s(msq msqVar, nsq nsqVar, long j) {
        this.t.s(msqVar, nsqVar, j);
    }

    @Override // defpackage.tld
    public final void x(and andVar) {
        this.s = andVar.isFocused();
    }
}
