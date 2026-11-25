package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ne10 extends yk6 {
    public long h;
    public String i;
    public String j;
    public b40 k;
    public /* synthetic */ Object l;
    public final /* synthetic */ qvy m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne10(qvy qvyVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = qvyVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.n(0L, null, null, this);
    }
}
