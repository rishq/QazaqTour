package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k3o extends yk6 {
    public l3o h;
    public j1s i;
    public /* synthetic */ Object j;
    public final /* synthetic */ l3o k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3o(l3o l3oVar, yk6 yk6Var) {
        super(yk6Var);
        this.k = l3oVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return l3o.f(this.k, this);
    }
}
