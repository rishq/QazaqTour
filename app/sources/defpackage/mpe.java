package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mpe extends yk6 {
    public long h;
    public vie i;
    public skd j;
    public z67 k;
    public z67 l;
    public /* synthetic */ Object m;
    public final /* synthetic */ skd n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpe(skd skdVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = skdVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.x(0L, null, this);
    }
}
