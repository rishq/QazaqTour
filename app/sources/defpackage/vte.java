package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vte {
    public static final long e;
    public static final d0r f;
    public final u8h a;
    public final g4y b;
    public final k98 c;
    public final tfj d;

    static {
        vu9 vu9Var = wu9.c;
        e = bb20.G0(5, cv9.MINUTES);
        f = new d0r("cached_renewal_offer_data_key");
    }

    public vte(u8h u8hVar, g4y g4yVar, k98 k98Var, tfj tfjVar) {
        u8hVar.getClass();
        g4yVar.getClass();
        k98Var.getClass();
        tfjVar.getClass();
        this.a = u8hVar;
        this.b = g4yVar;
        this.c = k98Var;
        this.d = tfjVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        tte tteVar;
        if (yk6Var instanceof tte) {
            tteVar = (tte) yk6Var;
            int i = tteVar.j;
            if ((i & Level.ALL_INT) != 0) {
                tteVar.j = i - Level.ALL_INT;
            } else {
                tteVar = new tte(this, yk6Var);
            }
        } else {
            tteVar = new tte(this, yk6Var);
        }
        Object obj = tteVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tteVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            tfj.i(this.d, "GetRetailRenewalOffersCache", "Clearing renewal offers cache", null, 12);
            nm9 nm9Var = new nm9(2, continuation, (byte) 6);
            tteVar.j = 1;
            if (jq6.x(this.c, nm9Var, tteVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        ute uteVar;
        Object objB;
        d0r d0rVar;
        if (yk6Var instanceof ute) {
            uteVar = (ute) yk6Var;
            int i = uteVar.k;
            if ((i & Level.ALL_INT) != 0) {
                uteVar.k = i - Level.ALL_INT;
            } else {
                uteVar = new ute(this, yk6Var);
            }
        } else {
            uteVar = new ute(this, yk6Var);
        }
        Object objM = uteVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = uteVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                k98 k98Var = this.c;
                d0r d0rVar2 = f;
                ycd data = k98Var.getData();
                uteVar.h = d0rVar2;
                uteVar.k = 1;
                objM = cn3.M(data, uteVar);
                if (objM == vo6Var) {
                    return vo6Var;
                }
                d0rVar = d0rVar2;
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d0rVar = uteVar.h;
                hzg.W(objM);
            }
            String str = (String) ((ghl) objM).c(d0rVar);
            if (str != null) {
                t8h t8hVar = u8h.d;
                t8hVar.getClass();
                objB = t8hVar.b(cn3.V(ste.Companion.serializer()), str);
            } else {
                objB = null;
            }
        } catch (Exception unused) {
        }
        if (objB == null) {
            objB = null;
        }
        ste steVar = (ste) objB;
        if (steVar == null) {
            return null;
        }
        long jA = ((duy) this.b).a();
        long j = steVar.a;
        int i3 = xty.b;
        if (wu9.c(wu9.m(jA, j), e) > 0) {
            steVar = null;
        }
        if (steVar != null) {
            return steVar.b;
        }
        return null;
    }
}
