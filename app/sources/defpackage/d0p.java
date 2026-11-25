package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d0p extends yk6 {
    public int h;
    public te1 i;
    public /* synthetic */ Object j;
    public final /* synthetic */ h0p k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0p(h0p h0pVar, yk6 yk6Var) {
        super(yk6Var);
        this.k = h0pVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return this.k.f(0, null, this);
    }
}
