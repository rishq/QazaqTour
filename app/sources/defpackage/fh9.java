package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fh9 extends yk6 {
    public Object h;
    public /* synthetic */ Object i;
    public final /* synthetic */ pl40 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh9(pl40 pl40Var, yk6 yk6Var) {
        super(yk6Var);
        this.j = pl40Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        Object objP = this.j.p(this);
        return objP == vo6.COROUTINE_SUSPENDED ? objP : new gct(objP);
    }
}
