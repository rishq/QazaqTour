package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class akz {
    public final m4w a;
    public final e1s b;

    public akz() {
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.a = m4wVarC;
        this.b = oo3.r(m4wVarC);
    }

    public final Object a(qlo qloVar, lwx lwxVar) throws Throwable {
        Object objEmit = this.a.emit(new xjz(qloVar), lwxVar);
        return objEmit == vo6.COROUTINE_SUSPENDED ? objEmit : Unit.a;
    }
}
