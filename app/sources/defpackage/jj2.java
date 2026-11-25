package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jj2 implements rf2 {
    public final /* synthetic */ xf2 a;

    public jj2(xf2 xf2Var) {
        this.a = xf2Var;
    }

    @Override // defpackage.rf2
    public final Object a(yk6 yk6Var) {
        return this.a.a(yk6Var);
    }

    @Override // defpackage.rf2
    public final Object b(Continuation continuation) {
        Object objB = this.a.b(continuation);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objB;
    }

    @Override // defpackage.rf2
    public final Object c(yk6 yk6Var) {
        return this.a.c(yk6Var);
    }
}
