package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lp7 extends yk6 {
    public laz h;
    public Object i;
    public String j;
    public lvw k;
    public long l;
    public /* synthetic */ Object m;
    public final /* synthetic */ yq7 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp7(yq7 yq7Var, yk6 yk6Var) {
        super(yk6Var);
        this.n = yq7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.s7(null, 0L, this);
    }
}
