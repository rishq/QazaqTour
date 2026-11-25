package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ed30 extends yk6 {
    public els h;
    public ofy i;
    public aaz j;
    public laz k;
    public laz l;
    public els m;
    public /* synthetic */ Object n;
    public final /* synthetic */ fd30 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed30(fd30 fd30Var, yk6 yk6Var) {
        super(yk6Var);
        this.o = fd30Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.b(this);
    }
}
