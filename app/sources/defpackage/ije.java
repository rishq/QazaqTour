package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ije extends yk6 {
    public double h;
    public double i;
    public double j;
    public oil k;
    public /* synthetic */ Object l;
    public final /* synthetic */ jje m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ije(jje jjeVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = jjeVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.b(0.0d, 0.0d, 0.0d, this);
    }
}
