package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sy9 extends yk6 {
    public isp h;
    public String i;
    public bah j;
    public String k;
    public /* synthetic */ Object l;
    public final /* synthetic */ ty9 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy9(ty9 ty9Var, yk6 yk6Var) {
        super(yk6Var);
        this.m = ty9Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.C6(null, null, null, this);
    }
}
