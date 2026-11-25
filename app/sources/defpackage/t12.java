package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t12 extends yk6 {
    public int h;
    public Integer i;
    public mil j;
    public /* synthetic */ Object k;
    public final /* synthetic */ uc50 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t12(uc50 uc50Var, yk6 yk6Var) {
        super(yk6Var);
        this.l = uc50Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.l(0, null, this);
    }
}
