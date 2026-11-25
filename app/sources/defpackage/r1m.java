package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r1m extends yk6 {
    public q9k h;
    public wm9 i;
    public z1m j;
    public t1m k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ kvf n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1m(kvf kvfVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = kvfVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.t(null, false, null, null, null, null, false, this);
    }
}
