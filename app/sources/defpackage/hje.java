package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hje extends yk6 {
    public rje h;
    public gje i;
    public oil j;
    public /* synthetic */ Object k;
    public final /* synthetic */ jje l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hje(jje jjeVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = jjeVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.a(0.0d, 0.0d, 0.0d, null, this);
    }
}
