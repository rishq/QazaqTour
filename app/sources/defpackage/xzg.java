package defpackage;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xzg {
    public final bvt a;
    public final ps00 b;
    public final LinkedHashMap c;
    public final ReentrantLock d;
    public final AtomicInteger e;
    public final bk f;
    public final bk g;
    public final z930 h;
    public final Object i;

    public xzg(bvt bvtVar, HashMap map, HashMap map2, String... strArr) {
        this.a = bvtVar;
        ps00 ps00Var = new ps00(bvtVar, map, map2, strArr, bvtVar.k, new xef(this));
        this.b = ps00Var;
        this.c = new LinkedHashMap();
        this.d = new ReentrantLock();
        this.e = new AtomicInteger(0);
        this.f = new bk(this, (byte) 26);
        this.g = new bk(this, (byte) 27);
        this.h = new z930(bvtVar);
        this.i = new Object();
        ps00Var.q(new de1(this, (byte) 10));
    }

    public final xdd a(String[] strArr, boolean z) {
        l3j.P(this.a);
        ps00 ps00Var = this.b;
        Pair pairA = ps00Var.A(strArr);
        Continuation continuation = null;
        return new xdd(new ced(ps00Var.e((String[]) pairA.b, (int[]) pairA.c, z), new q1d(this, continuation, (byte) 11)), new vj5((Object) this, continuation, (byte) 3), (byte) 0);
    }

    public final void b() {
        if (this.a.g.A()) {
            return;
        }
        this.b.m(this.f, this.g);
    }

    public final Object c(lwx lwxVar) throws Throwable {
        l3j.P(this.a);
        Object objX = this.b.x(lwxVar);
        return objX == vo6.COROUTINE_SUSPENDED ? objX : Unit.a;
    }
}
