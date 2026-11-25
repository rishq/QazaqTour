package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class do5 extends yk6 {
    public lz20 h;
    public ln5 i;
    public tfg j;
    public ny20 k;
    public sn5 l;
    public /* synthetic */ Object m;
    public final /* synthetic */ ho5 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do5(ho5 ho5Var, yk6 yk6Var) {
        super(yk6Var);
        this.n = ho5Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.a(null, null, this);
    }
}
