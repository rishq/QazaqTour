package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a4i {
    public final dte a;
    public final xmx b;

    public a4i(dte dteVar, xmx xmxVar) {
        dteVar.getClass();
        xmxVar.getClass();
        this.a = dteVar;
        this.b = xmxVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(s3i s3iVar, b3r b3rVar, yk6 yk6Var) {
        y3i y3iVar;
        Pair pair;
        p3i p3iVar;
        int i;
        q3i q3iVar;
        if (yk6Var instanceof y3i) {
            y3iVar = (y3i) yk6Var;
            int i2 = y3iVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                y3iVar.k = i2 - Level.ALL_INT;
            } else {
                y3iVar = new y3i(this, yk6Var);
            }
        } else {
            y3iVar = new y3i(this, yk6Var);
        }
        Object objB = y3iVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = y3iVar.k;
        if (i3 == 0) {
            hzg.W(objB);
            if (!(s3iVar instanceof p3i)) {
                return t3i.a;
            }
            y2r y2rVar = b3rVar.a;
            if (y2rVar != null) {
                if (y2rVar instanceof u2r) {
                    w3i w3iVar = w3i.TrialEligible;
                    String str = ((p3i) s3iVar).b.b;
                    pair = new Pair(w3iVar, str != null ? new apy(str) : null);
                } else if (y2rVar instanceof r2r) {
                    p3i p3iVar2 = (p3i) s3iVar;
                    y3iVar.h = p3iVar2;
                    y3iVar.k = 1;
                    objB = b(p3iVar2, (r2r) y2rVar, y3iVar);
                    if (objB == obj) {
                        return obj;
                    }
                } else if (y2rVar instanceof x2r) {
                    w3i w3iVar2 = w3i.Standard;
                    String str2 = ((p3i) s3iVar).a.b;
                    pair = new Pair(w3iVar2, str2 != null ? new apy(str2) : null);
                }
                w3i w3iVar3 = (w3i) pair.b;
                cpy cpyVar = (cpy) pair.c;
                p3iVar = (p3i) s3iVar;
                i = x3i.a[w3iVar3.ordinal()];
                if (i != 1) {
                    q3iVar = p3iVar.a;
                } else if (i != 2) {
                    q3iVar = p3iVar.b;
                } else if (i != 3) {
                    q3iVar = p3iVar.c;
                } else {
                    if (i == 4) {
                        k530.a();
                        return null;
                    }
                    q3iVar = p3iVar.d;
                }
                return new u3i(new qc5(i1r.Plus, new apy(q3iVar.a), cpyVar, oc5.a, true), q3iVar.c);
            }
            k530.a();
            return null;
        }
        if (i3 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        s3iVar = y3iVar.h;
        hzg.W(objB);
        pair = (Pair) objB;
        w3i w3iVar4 = (w3i) pair.b;
        cpy cpyVar2 = (cpy) pair.c;
        p3iVar = (p3i) s3iVar;
        i = x3i.a[w3iVar4.ordinal()];
        if (i != 1) {
            q3iVar = p3iVar.a;
        } else if (i != 2) {
            q3iVar = p3iVar.b;
        } else if (i != 3) {
            q3iVar = p3iVar.c;
        } else {
            if (i == 4) {
                k530.a();
                return null;
            }
            q3iVar = p3iVar.d;
        }
        return new u3i(new qc5(i1r.Plus, new apy(q3iVar.a), cpyVar2, oc5.a, true), q3iVar.c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(p3i p3iVar, r2r r2rVar, yk6 yk6Var) {
        z3i z3iVar;
        Object objB;
        if (yk6Var instanceof z3i) {
            z3iVar = (z3i) yk6Var;
            int i = z3iVar.k;
            if ((i & Level.ALL_INT) != 0) {
                z3iVar.k = i - Level.ALL_INT;
            } else {
                z3iVar = new z3i(this, yk6Var);
            }
        } else {
            z3iVar = new z3i(this, yk6Var);
        }
        Object obj = z3iVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z3iVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            z3iVar.h = p3iVar;
            z3iVar.k = 1;
            objB = this.b.b(r2rVar, z3iVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p3iVar = z3iVar.h;
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (objB instanceof fct) {
            objB = null;
        }
        String str = p3iVar.c.b;
        woy woyVarA = (objB == null || str == null) ? null : jnv.a(str, (y20) objB);
        if (woyVarA != null) {
            return new Pair(w3i.Promo, woyVarA);
        }
        w3i w3iVar = w3i.PromoFallback;
        String str2 = p3iVar.d.b;
        return new Pair(w3iVar, str2 != null ? new apy(str2) : null);
    }
}
