package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xj5 extends yk6 {
    public Object h;
    public qug i;
    public int j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ yj5 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj5(yj5 yj5Var, yk6 yk6Var) {
        super(yk6Var);
        this.m = yj5Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.a(null, null, this);
    }
}
