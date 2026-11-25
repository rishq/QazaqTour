package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f3m extends yk6 {
    public Long h;
    public cm0 i;
    public b40.c j;
    public v30 k;
    public v6u l;
    public Integer m;
    public Integer n;
    public Long o;
    public long p;
    public /* synthetic */ Object q;
    public final /* synthetic */ i3m r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3m(i3m i3mVar, yk6 yk6Var) {
        super(yk6Var);
        this.r = i3mVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Level.ALL_INT;
        return this.r.i(null, null, null, null, this);
    }
}
