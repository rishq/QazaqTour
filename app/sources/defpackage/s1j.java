package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s1j extends yk6 {
    public long h;
    public mb20 i;
    public /* synthetic */ Object j;
    public final /* synthetic */ vyi k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1j(vyi vyiVar, yk6 yk6Var) {
        super(yk6Var);
        this.k = vyiVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        Object objB = this.k.b(0L, null, this);
        if (objB == vo6.COROUTINE_SUSPENDED) {
            return objB;
        }
        mb20 mb20Var = (mb20) objB;
        if (mb20Var != null) {
            return new z30(mb20Var);
        }
        return null;
    }
}
