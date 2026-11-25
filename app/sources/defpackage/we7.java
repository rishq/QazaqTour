package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class we7 extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ xe7 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we7(xe7 xe7Var, yk6 yk6Var) {
        super(yk6Var);
        this.i = xe7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        return this.i.w(null, null, null, null, this);
    }
}
