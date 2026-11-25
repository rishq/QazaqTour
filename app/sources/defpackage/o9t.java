package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o9t extends yk6 {
    public j2t h;
    public j2t i;
    public rkx j;
    public /* synthetic */ Object k;
    public final /* synthetic */ q9t l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9t(q9t q9tVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = q9tVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.b(null, this);
    }
}
