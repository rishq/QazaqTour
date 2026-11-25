package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class arr extends yk6 {
    public lsr h;
    public w5a i;
    public y20 j;
    public /* synthetic */ Object k;
    public final /* synthetic */ crr l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public arr(crr crrVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = crrVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.a(null, null, null, null, this);
    }
}
