package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kl3 extends yk6 {
    public zis h;
    public Object[] i;
    public int j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ ll3 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl3(ll3 ll3Var, yk6 yk6Var) {
        super(yk6Var);
        this.m = ll3Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.a(null, this);
    }
}
