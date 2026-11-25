package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ok2 extends yk6 {
    public String h;
    public String i;
    public String j;
    public String k;
    public Double l;
    public Double m;
    public z340 n;
    public String o;
    public boolean p;
    public /* synthetic */ Object q;
    public final /* synthetic */ pk2 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok2(pk2 pk2Var, yk6 yk6Var) {
        super(yk6Var);
        this.r = pk2Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Level.ALL_INT;
        return this.r.L6(null, false, this);
    }
}
