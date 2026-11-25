package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mte extends yk6 {
    public String h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ote j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mte(ote oteVar, yk6 yk6Var) {
        super(yk6Var);
        this.j = oteVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        Object objB = this.j.b(null, this);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : new gct(objB);
    }
}
