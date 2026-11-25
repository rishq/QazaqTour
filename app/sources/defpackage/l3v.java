package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l3v extends yk6 {
    public s3v h;
    public els i;
    public ofy j;
    public caz k;
    public laz l;
    public laz m;
    public els n;
    public long o;
    public /* synthetic */ Object p;
    public final /* synthetic */ m3v q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3v(m3v m3vVar, yk6 yk6Var) {
        super(yk6Var);
        this.q = m3vVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.b(null, this);
    }
}
