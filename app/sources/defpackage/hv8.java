package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hv8 {
    public final v1k a;
    public final ya30 b;
    public final sfk c;
    public final io6 d;

    public hv8(v1k v1kVar, ya30 ya30Var, sfk sfkVar, io6 io6Var) {
        v1kVar.getClass();
        ya30Var.getClass();
        sfkVar.getClass();
        io6Var.getClass();
        this.a = v1kVar;
        this.b = ya30Var;
        this.c = sfkVar;
        this.d = io6Var;
    }

    public final Object a(long j, String str, lwx lwxVar) {
        Object objK0 = ln1.K0(this.d, new wc1((Object) this, j, (Object) str, (Continuation) null, (byte) 4), lwxVar);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }
}
