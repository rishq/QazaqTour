package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m920 {
    public static final long d;
    public static final d0r e;
    public final u8h a;
    public final g4y b;
    public final k98 c;

    static {
        vu9 vu9Var = wu9.c;
        d = bb20.G0(5, cv9.MINUTES);
        e = new d0r("cached_user_subscription_data_key");
    }

    public m920(u8h u8hVar, g4y g4yVar, k98 k98Var) {
        u8hVar.getClass();
        g4yVar.getClass();
        k98Var.getClass();
        this.a = u8hVar;
        this.b = g4yVar;
        this.c = k98Var;
    }

    public final Object a(j920 j920Var, lwx lwxVar) {
        iv3 iv3Var = new iv3(((duy) this.b).a(), j920Var);
        u8h u8hVar = this.a;
        u8hVar.getClass();
        Object objL = p9q.L(this.c, e, u8hVar.c(iv3.Companion.serializer(), iv3Var), new xb8((byte) 17), lwxVar);
        return objL == vo6.COROUTINE_SUSPENDED ? objL : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        k920 k920Var;
        if (yk6Var instanceof k920) {
            k920Var = (k920) yk6Var;
            int i = k920Var.j;
            if ((i & Level.ALL_INT) != 0) {
                k920Var.j = i - Level.ALL_INT;
            } else {
                k920Var = new k920(this, yk6Var);
            }
        } else {
            k920Var = new k920(this, yk6Var);
        }
        Object obj = k920Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k920Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            lpn lpnVar = new lpn(2, continuation, (byte) 25);
            k920Var.j = 1;
            if (jq6.x(this.c, lpnVar, k920Var) == vo6Var) {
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
    public final Object c(yk6 yk6Var) {
        l920 l920Var;
        Object objB;
        d0r d0rVar;
        if (yk6Var instanceof l920) {
            l920Var = (l920) yk6Var;
            int i = l920Var.k;
            if ((i & Level.ALL_INT) != 0) {
                l920Var.k = i - Level.ALL_INT;
            } else {
                l920Var = new l920(this, yk6Var);
            }
        } else {
            l920Var = new l920(this, yk6Var);
        }
        Object objM = l920Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l920Var.k;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                k98 k98Var = this.c;
                d0r d0rVar2 = e;
                ycd data = k98Var.getData();
                l920Var.h = d0rVar2;
                l920Var.k = 1;
                objM = cn3.M(data, l920Var);
                if (objM == vo6Var) {
                    return vo6Var;
                }
                d0rVar = d0rVar2;
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d0rVar = l920Var.h;
                hzg.W(objM);
            }
            String str = (String) ((ghl) objM).c(d0rVar);
            if (str != null) {
                t8h t8hVar = u8h.d;
                t8hVar.getClass();
                objB = t8hVar.b(cn3.V(iv3.Companion.serializer()), str);
            } else {
                objB = null;
            }
        } catch (Exception unused) {
        }
        if (objB == null) {
            objB = null;
        }
        iv3 iv3Var = (iv3) objB;
        if (iv3Var == null) {
            return null;
        }
        long jA = ((duy) this.b).a();
        long j = iv3Var.a;
        int i3 = xty.b;
        if (wu9.c(wu9.m(jA, j), d) > 0) {
            iv3Var = null;
        }
        if (iv3Var != null) {
            return iv3Var.b;
        }
        return null;
    }
}
