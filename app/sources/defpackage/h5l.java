package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h5l extends yk6 {
    public Function0 h;
    public /* synthetic */ Object i;
    public final /* synthetic */ j5l j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5l(j5l j5lVar, yk6 yk6Var) {
        super(yk6Var);
        this.j = j5lVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        Object objF = this.j.f(0L, null, this);
        return objF == vo6.COROUTINE_SUSPENDED ? objF : new gct(objF);
    }
}
