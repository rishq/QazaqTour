package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d6l {
    public final boolean a;
    public final d21 b;

    public d6l(e6l e6lVar, j39 j39Var, Function1 function1, te1 te1Var, boolean z) {
        this.a = z;
        this.b = new d21(e6lVar, new qyj((Object) j39Var, (byte) 10), new w01(j39Var, (byte) 2), te1Var, function1);
        if (z && e6lVar == e6l.HalfExpanded) {
            k530.l("The initial value must not be set to HalfExpanded if skipHalfExpanded is set to true.");
            throw null;
        }
    }

    public static Object a(d6l d6lVar, e6l e6lVar, lwx lwxVar) {
        d21 d21Var = d6lVar.b;
        Object objK = p45.k(d21Var, e6lVar, d21Var.j.g(), lwxVar);
        return objK == vo6.COROUTINE_SUSPENDED ? objK : Unit.a;
    }

    public final Object b(lwx lwxVar) {
        Object objA = a(this, e6l.Hidden, lwxVar);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }
}
