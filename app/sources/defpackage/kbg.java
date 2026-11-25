package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kbg extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ lbg i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kbg(lbg lbgVar, yk6 yk6Var) {
        super(yk6Var);
        this.i = lbgVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        Object objA = this.i.a(this, null, null);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : new gct(objA);
    }
}
