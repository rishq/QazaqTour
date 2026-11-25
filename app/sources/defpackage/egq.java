package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class egq extends yk6 {
    public mil h;
    public /* synthetic */ Object i;
    public final /* synthetic */ mgq j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public egq(mgq mgqVar, yk6 yk6Var) {
        super(yk6Var);
        this.j = mgqVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.i = obj;
        this.k |= Level.ALL_INT;
        Object objD = this.j.d(this);
        return objD == vo6.COROUTINE_SUSPENDED ? objD : new gct(objD);
    }
}
