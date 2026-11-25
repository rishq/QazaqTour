package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vf2 extends yk6 {
    public iz2 h;
    public Object i;
    public Throwable j;
    public /* synthetic */ Object k;
    public final /* synthetic */ xf2 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf2(xf2 xf2Var, yk6 yk6Var) {
        super(yk6Var);
        this.l = xf2Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        Object objE = this.l.e(null, this);
        return objE == vo6.COROUTINE_SUSPENDED ? objE : new gct(objE);
    }
}
