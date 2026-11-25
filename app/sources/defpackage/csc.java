package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class csc extends yk6 {
    public fb20 h;
    public /* synthetic */ Object i;
    public final /* synthetic */ mq50 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csc(mq50 mq50Var, yk6 yk6Var) {
        super(yk6Var);
        this.j = mq50Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        return this.j.r(0L, null, 0, this);
    }
}
