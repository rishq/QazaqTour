package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t64 extends yk6 {
    public String h;
    public String i;
    public String j;
    public /* synthetic */ Object k;
    public final /* synthetic */ u64 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t64(u64 u64Var, yk6 yk6Var) {
        super(yk6Var);
        this.l = u64Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        Object objB = this.l.b(this, null, null);
        if (objB == vo6.COROUTINE_SUSPENDED) {
            return objB;
        }
        String str = (String) objB;
        if (str != null) {
            return new vi20(str);
        }
        return null;
    }
}
