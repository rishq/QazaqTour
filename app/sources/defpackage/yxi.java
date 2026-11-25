package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yxi extends yk6 {
    public h6c h;
    public /* synthetic */ Object i;
    public final /* synthetic */ gyi j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yxi(gyi gyiVar, yk6 yk6Var) {
        super(yk6Var);
        this.j = gyiVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        Object objC6 = this.j.C6(null, null, 0L, this);
        return objC6 == vo6.COROUTINE_SUSPENDED ? objC6 : new gct(objC6);
    }
}
