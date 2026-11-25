package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class isd extends yk6 {
    public els h;
    public ofy i;
    public caz j;
    public laz k;
    public els l;
    public /* synthetic */ Object m;
    public final /* synthetic */ jsd n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public isd(jsd jsdVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = jsdVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        Object objB = this.n.b(null, this);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : new gct(objB);
    }
}
