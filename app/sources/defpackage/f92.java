package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f92 extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ h92 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f92(h92 h92Var, yk6 yk6Var) {
        super(yk6Var);
        this.i = h92Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        Object objA = this.i.a(0L, 0L, null, null, this);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : new gct(objA);
    }
}
