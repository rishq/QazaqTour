package defpackage;

import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class h1i {
    public static final s0i a = new s0i(null, 0, false, 0.0f, new g1i((byte) 0), 0.0f, false, al6.J(h.b), eo1.e(), e96.b(0, 0, 0, 0, 15), y9a.b, 0, 0, 0, lbo.Vertical, 0, 0);

    public static final e1i a(final int i, final int i2, rk5 rk5Var, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        Object[] objArr = new Object[0];
        fzq fzqVar = e1i.y;
        boolean zF = ((wce) rk5Var).f(i) | ((wce) rk5Var).f(i2);
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (zF || objO0 == qk5.a) {
            objO0 = new Function0() { // from class: f1i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new e1i(i, i2);
                }
            };
            wceVar.R0(objO0);
        }
        return (e1i) al6.L0(objArr, fzqVar, (Function0) objO0, wceVar, 0);
    }
}
