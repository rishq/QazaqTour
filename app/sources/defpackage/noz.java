package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class noz {
    public static final bx9 a = new bx9(new e3z((byte) 17), (byte) 0);
    public static final owt b;

    static {
        float f = y29.n;
        b = pwt.d(f, f, 0.0f, 0.0f, 12);
    }

    public static final float a(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(1405534411);
        float fD = ((fp9) wceVar.n(a)).b;
        if (Float.isNaN(fD)) {
            WeakHashMap weakHashMap = p530.x;
            fD = uq50.j(wsy.a(wceVar).g, wceVar).d();
        }
        wceVar.w(false);
        return fD;
    }
}
