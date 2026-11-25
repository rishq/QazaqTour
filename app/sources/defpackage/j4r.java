package defpackage;

import android.app.Application;
import android.content.Context;
import ch.qos.logback.classic.Level;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lj4r;", "Lbl20;", "trails-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class j4r extends bl20 {
    public final cl00 c;
    public final Application d;
    public final ze00 e;
    public final ftg f;
    public final ene g;
    public final long h;
    public final e6x i;
    public final g1s j;
    public final String k;

    public j4r(spu spuVar, cl00 cl00Var, Application application, ze00 ze00Var, ftg ftgVar, ene eneVar) {
        spuVar.getClass();
        cl00Var.getClass();
        ze00Var.getClass();
        eneVar.getClass();
        this.c = cl00Var;
        this.d = application;
        this.e = ze00Var;
        this.f = ftgVar;
        this.g = eneVar;
        Object objH = spuVar.b.h("KEY_TRAIL_REMOTE_ID");
        Continuation continuation = null;
        if (objH == null) {
            k530.f("Required value was null.");
            throw null;
        }
        long jLongValue = ((Number) objH).longValue();
        this.h = jLongValue;
        e6x e6xVarO = al6.O(new azz(kvz.a, null, "", ""));
        this.i = e6xVarO;
        this.j = oo3.s(e6xVarO);
        ri1 ri1Var = ri1.a;
        Context applicationContext = application.getApplicationContext();
        applicationContext.getClass();
        ri1Var.getClass();
        this.k = oie.w(ri1.a(applicationContext), jLongValue, true, null, false, 24);
        ln1.f0(a930.G(this), null, null, new ea(this, continuation, (byte) 18), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object B6(yk6 yk6Var) {
        i4r i4rVar;
        q9q q9qVar;
        if (yk6Var instanceof i4r) {
            i4rVar = (i4r) yk6Var;
            int i = i4rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                i4rVar.j = i - Level.ALL_INT;
            } else {
                i4rVar = new i4r(this, yk6Var);
            }
        } else {
            i4rVar = new i4r(this, yk6Var);
        }
        Object objF = i4rVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i4rVar.j;
        if (i2 == 0) {
            hzg.W(objF);
            Integer num = new Integer(3);
            i4rVar.j = 1;
            objF = this.e.f(this.h, num, i4rVar);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objF);
        }
        pyi pyiVar = (pyi) objF;
        pyiVar.getClass();
        if (pyiVar instanceof oyi) {
            qd00 qd00Var = (qd00) ((oyi) pyiVar).a;
            if (qd00Var.a.size() >= 3 && (q9qVar = (q9q) CollectionsKt.firstOrNull(CollectionsKt.Q(1, qd00Var.a))) != null) {
                ri1 ri1Var = ri1.a;
                Context applicationContext = this.d.getApplicationContext();
                applicationContext.getClass();
                ri1Var.getClass();
                String strA = ri1.a(applicationContext);
                long j = q9qVar.d.a;
                return new oeg(strA, d6e.j(j, "photos/", "/image"), zdg.c, tdg.b, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), false, null, false, false, null, null, null, null, null, null, 65504).p;
            }
        }
        return null;
    }
}
