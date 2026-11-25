package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z2m extends yk6 {
    public byte h;
    public long i;
    public Object j;
    public hz0 k;
    public /* synthetic */ Object l;
    public final /* synthetic */ i3m m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2m(i3m i3mVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = i3mVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.c(0, this);
    }
}
