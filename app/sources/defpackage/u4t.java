package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u4t extends yk6 {
    public y4t h;
    public to5 i;
    public no5 j;
    public po5 k;
    public /* synthetic */ Object l;
    public final /* synthetic */ w4t m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4t(w4t w4tVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = w4tVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.d(null, null, null, this);
    }
}
