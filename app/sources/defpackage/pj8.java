package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pj8 extends yk6 {
    public hk8 h;
    public String i;
    public hk8 j;
    public /* synthetic */ Object k;
    public final /* synthetic */ zk60 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj8(zk60 zk60Var, yk6 yk6Var) {
        super(yk6Var);
        this.l = zk60Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.v(null, this);
    }
}
