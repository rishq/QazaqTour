package defpackage;

import androidx.compose.runtime.b;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m1i {
    public final ycd a;
    public final CoroutineContext b;
    public final v72 c;
    public final uhl d;
    public final uhl e;

    public m1i(ycd ycdVar) {
        this.a = ycdVar;
        CoroutineContext coroutineContext = x810.a;
        this.b = coroutineContext;
        v72 v72Var = new v72(this, coroutineContext, ycdVar instanceof i4w ? (p0p) CollectionsKt.firstOrNull(((i4w) ycdVar).b()) : null);
        this.c = v72Var;
        y3h y3hVarG = v72Var.g();
        vlf vlfVar = vlf.t;
        this.d = b.d(y3hVarG, vlfVar);
        j15 j15Var = (j15) v72Var.k.b.getValue();
        if (j15Var == null) {
            e1j e1jVar = p1i.a;
            j15Var = new j15(e1jVar.a, e1jVar.b, e1jVar.c, e1jVar, null);
        }
        this.e = b.d(j15Var, vlfVar);
    }

    public final Object a(lwx lwxVar) {
        Object objCollect = this.c.k.b.collect(new g96(new ofb(this, HttpConstants.CR), (byte) 4), lwxVar);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objCollect != vo6Var) {
            objCollect = Unit.a;
        }
        return objCollect == vo6Var ? objCollect : Unit.a;
    }

    public final Object b(int i) {
        this.c.b(i);
        return d().get(i);
    }

    public final int c() {
        return d().d();
    }

    public final y3h d() {
        return (y3h) ((nqw) this.d).getValue();
    }

    public final j15 e() {
        return (j15) ((nqw) this.e).getValue();
    }

    public final void f() {
        this.c.f();
    }
}
