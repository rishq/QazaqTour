package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p1i {
    public static final e1j a;

    static {
        b1j b1jVar = new b1j(false);
        a = new e1j(a1j.b, b1jVar, b1jVar);
    }

    public static final m1i a(ycd ycdVar, rk5 rk5Var) {
        h hVar = h.b;
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h(ycdVar);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zH || objO0 == pk5Var) {
            objO0 = new m1i(ycdVar);
            wceVar.R0(objO0);
        }
        m1i m1iVar = (m1i) objO0;
        boolean zJ = wceVar.j(hVar) | wceVar.j(m1iVar);
        Object objO1 = wceVar.o0();
        Continuation continuation = null;
        if (zJ || objO1 == pk5Var) {
            objO1 = new o1i(hVar, m1iVar, continuation, (byte) 0);
            wceVar.R0(objO1);
        }
        isg.k(wceVar, m1iVar, (Function2) objO1);
        boolean zJ2 = wceVar.j(hVar) | wceVar.j(m1iVar);
        Object objO2 = wceVar.o0();
        if (zJ2 || objO2 == pk5Var) {
            objO2 = new o1i(hVar, m1iVar, continuation, (byte) 1);
            wceVar.R0(objO2);
        }
        isg.k(wceVar, m1iVar, (Function2) objO2);
        return m1iVar;
    }
}
