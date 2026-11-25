package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z9q extends w1p {
    public final i9e b;

    public z9q(i9e i9eVar) {
        this.b = i9eVar;
    }

    @Override // defpackage.w1p
    public final Object a(x1p x1pVar) {
        x1pVar.getClass();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w1p
    public final Object c(r1p r1pVar, yk6 yk6Var) {
        y9q y9qVar;
        String str;
        String str2;
        if (yk6Var instanceof y9q) {
            y9qVar = (y9q) yk6Var;
            int i = y9qVar.j;
            if ((i & Level.ALL_INT) != 0) {
                y9qVar.j = i - Level.ALL_INT;
            } else {
                y9qVar = new y9q(this, yk6Var);
            }
        } else {
            y9qVar = new y9q(this, yk6Var);
        }
        Object objA = y9qVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y9qVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            if (r1pVar != null) {
                if (r1pVar instanceof n1p) {
                    str = (String) ((n1p) r1pVar).b;
                    str2 = null;
                } else if (r1pVar instanceof p1p) {
                    str2 = (String) ((p1p) r1pVar).b;
                    str = null;
                } else if (r1pVar instanceof q1p) {
                    str = null;
                    str2 = null;
                }
                y9qVar.j = 1;
                objA = this.b.a(r1pVar instanceof q1p, str, str2, y9qVar);
                if (objA == vo6Var) {
                    return vo6Var;
                }
            }
            k530.a();
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objA);
        pyi pyiVar = (pyi) objA;
        if (pyiVar != null) {
            if (pyiVar instanceof oyi) {
                h9e h9eVar = (h9e) ((oyi) pyiVar).a;
                List list = h9eVar.b;
                h1p h1pVar = h9eVar.a;
                return new u1p(h1pVar.a, h1pVar.b, list);
            }
            if (pyiVar instanceof lyi) {
                return new s1p(((lyi) pyiVar).a);
            }
        }
        k530.a();
        return null;
    }
}
