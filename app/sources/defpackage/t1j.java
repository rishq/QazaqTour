package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t1j extends yk6 {
    public long h;
    public /* synthetic */ Object i;
    public final /* synthetic */ skd j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1j(skd skdVar, yk6 yk6Var) {
        super(yk6Var);
        this.j = skdVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.i = obj;
        this.k |= Level.ALL_INT;
        Object objJ = this.j.j(0L, this);
        if (objJ == vo6.COROUTINE_SUSPENDED) {
            return objJ;
        }
        mb20 mb20Var = (mb20) objJ;
        if (mb20Var != null) {
            return new z30(mb20Var);
        }
        return null;
    }
}
