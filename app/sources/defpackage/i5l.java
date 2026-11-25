package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i5l extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ j5l i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5l(j5l j5lVar, yk6 yk6Var) {
        super(yk6Var);
        this.i = j5lVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        Object objG = this.i.g(null, null, this);
        return objG == vo6.COROUTINE_SUSPENDED ? objG : new gct(objG);
    }
}
