package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kze extends yk6 {
    public k98 h;
    public int i;
    public int j;
    public int k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ mze n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kze(mze mzeVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = mzeVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.c(null, this);
    }
}
