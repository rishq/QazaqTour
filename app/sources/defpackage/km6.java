package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class km6 extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ lm6 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km6(lm6 lm6Var, yk6 yk6Var) {
        super(yk6Var);
        this.i = lm6Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        Object objC = this.i.c(null, null, this);
        return objC == vo6.COROUTINE_SUSPENDED ? objC : new gct(objC);
    }
}
