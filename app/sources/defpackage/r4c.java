package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r4c extends yk6 {
    public String h;
    public jwc i;
    public pl40 j;
    public Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ pl40 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4c(pl40 pl40Var, yk6 yk6Var) {
        super(yk6Var);
        this.m = pl40Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        Object objW = this.m.w(null, null, null, null, null, this);
        return objW == vo6.COROUTINE_SUSPENDED ? objW : new gct(objW);
    }
}
