package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c3m extends yk6 {
    public Object h;
    public hz0 i;
    public /* synthetic */ Object j;
    public final /* synthetic */ i3m k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3m(i3m i3mVar, yk6 yk6Var) {
        super(yk6Var);
        this.k = i3mVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return this.k.f(this);
    }
}
