package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kv8 {
    public final mv8 a;
    public final rgk b;
    public final ya30 c;
    public final anc d;
    public final ofy e;
    public final io6 f;

    public kv8(mv8 mv8Var, rgk rgkVar, ya30 ya30Var, anc ancVar, ofy ofyVar, io6 io6Var) {
        ya30Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.a = mv8Var;
        this.b = rgkVar;
        this.c = ya30Var;
        this.d = ancVar;
        this.e = ofyVar;
        this.f = io6Var;
    }

    public final Object a(long j, lwx lwxVar) {
        Object objK0 = ln1.K0(this.f, new jv8(j, this, null), lwxVar);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }
}
