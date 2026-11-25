package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q7s extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ r7s i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7s(r7s r7sVar, yk6 yk6Var) {
        super(yk6Var);
        this.i = r7sVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        return this.i.v(null, null, this);
    }
}
