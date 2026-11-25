package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yxm extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ zxm i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yxm(zxm zxmVar, yk6 yk6Var) {
        super(yk6Var);
        this.i = zxmVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        Object objT = this.i.t(0L, this);
        return objT == vo6.COROUTINE_SUSPENDED ? objT : new gct(objT);
    }
}
