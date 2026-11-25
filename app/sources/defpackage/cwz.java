package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cwz {
    public final m4w a;
    public final e1s b;
    public boolean c;

    public cwz() {
        m4w m4wVarC = cn1.c(0, 1, null, 5);
        this.a = m4wVarC;
        this.b = oo3.r(m4wVarC);
    }

    public final Object a(lwx lwxVar) {
        Object objB = b(dwz.a, lwxVar);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
    }

    public final Object b(rwz rwzVar, yk6 yk6Var) {
        Object objEmit = this.a.emit(rwzVar, yk6Var);
        return objEmit == vo6.COROUTINE_SUSPENDED ? objEmit : Unit.a;
    }

    public final Object c(String str, yk6 yk6Var) {
        Object objB = b(new fwz(str), yk6Var);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
    }

    public final Object d(long j, dyz dyzVar, lwx lwxVar) {
        Object objB = b(new kwz(j, dyzVar), lwxVar);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
    }

    public final Object e(lwx lwxVar) {
        Object objB = b(iwz.a, lwxVar);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
    }
}
