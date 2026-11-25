package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wm4 extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ i550 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm4(i550 i550Var, yk6 yk6Var) {
        super(yk6Var);
        this.i = i550Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        Object objP = this.i.p(null, 0L, this);
        return objP == vo6.COROUTINE_SUSPENDED ? objP : new gct(objP);
    }
}
