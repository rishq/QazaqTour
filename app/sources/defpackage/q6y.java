package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q6y extends yk6 {
    public String h;
    public /* synthetic */ Object i;
    public final /* synthetic */ r6y j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6y(r6y r6yVar, yk6 yk6Var) {
        super(yk6Var);
        this.j = r6yVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        Object objA = this.j.a(null, null, this);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : new gct(objA);
    }
}
