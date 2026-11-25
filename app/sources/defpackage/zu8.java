package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zu8 extends yk6 {
    public ogk h;
    public /* synthetic */ Object i;
    public final /* synthetic */ sb60 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu8(sb60 sb60Var, yk6 yk6Var) {
        super(yk6Var);
        this.j = sb60Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        return this.j.k(0L, this, null);
    }
}
