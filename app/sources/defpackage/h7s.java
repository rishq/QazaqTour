package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h7s extends yk6 {
    public d7s h;
    public b40 i;
    public t60 j;
    public un2 k;
    public hvp l;
    public d7s m;
    public boolean n;
    public int o;
    public int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ r7s r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7s(r7s r7sVar, yk6 yk6Var) {
        super(yk6Var);
        this.r = r7sVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Level.ALL_INT;
        return this.r.f(null, null, null, null, this);
    }
}
