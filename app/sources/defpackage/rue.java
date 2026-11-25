package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rue extends yk6 {
    public pau h;
    public xme i;
    public tyt j;
    public /* synthetic */ Object k;
    public final /* synthetic */ xme l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rue(xme xmeVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = xmeVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        Object objZ = this.l.z(null, null, null, null, this);
        return objZ == vo6.COROUTINE_SUSPENDED ? objZ : new gct(objZ);
    }
}
