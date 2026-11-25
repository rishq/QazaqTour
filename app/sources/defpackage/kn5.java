package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kn5 implements hhm, uo6 {
    public static final long f;
    public static final /* synthetic */ int g = 0;
    public final ozq b;
    public final e6x c;
    public final g1s d;
    public y1x e;

    static {
        vu9 vu9Var = wu9.c;
        f = bb20.G0(600, cv9.SECONDS);
    }

    public kn5(ozq ozqVar) {
        ozqVar.getClass();
        this.b = ozqVar;
        e6x e6xVarO = al6.O(Boolean.valueOf(!((Boolean) ozqVar.a(in5.b, Boolean.FALSE, kzq.Apply)).booleanValue()));
        this.c = e6xVarO;
        this.d = oo3.s(e6xVarO);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        fhmVar.getClass();
        if (Intrinsics.f(fhmVar, hn5.b)) {
            a();
        }
    }

    public final void a() {
        e6x e6xVar = this.c;
        if (((Boolean) e6xVar.getValue()).booleanValue()) {
            this.b.f(in5.b, Boolean.TRUE, kzq.Apply);
            y1x y1xVar = this.e;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            this.e = null;
            e6xVar.m(null, Boolean.FALSE);
        }
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        ln1.f0(mr4Var, null, null, new le3((Object) this, (Object) mr4Var, (Continuation) null, (byte) 21), 3);
    }
}
