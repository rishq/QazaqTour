package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s64 extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ u64 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s64(u64 u64Var, yk6 yk6Var) {
        super(yk6Var);
        this.i = u64Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        Object objA = this.i.a(null, this);
        if (objA == vo6.COROUTINE_SUSPENDED) {
            return objA;
        }
        String str = (String) objA;
        if (str != null) {
            return new vi20(str);
        }
        return null;
    }
}
