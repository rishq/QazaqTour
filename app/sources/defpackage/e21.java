package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e21 {
    public Function1 b;
    public Function0 c;
    public j210 d;
    public ch8 e;
    public final uhl g;
    public final uhl h;
    public final k49 i;
    public final fqw j;
    public final fqw k;
    public final uhl l;
    public final uhl m;
    public final z11 n;
    public Function1 a = new z9((byte) 23);
    public final kil f = new kil();

    public e21(Object obj) {
        vlf vlfVar = vlf.t;
        this.g = b.d(obj, vlfVar);
        this.h = b.d(obj, vlfVar);
        this.i = pqw.b(new s11(this, (byte) 0));
        this.j = b.a(Float.NaN);
        new a92();
        cqw.h().g();
        ign.a.getClass();
        this.k = b.a(0.0f);
        this.l = b.d(null, vlfVar);
        this.m = b.d(new hm8(y9a.b, new float[0]), vlfVar);
        this.n = new z11(this);
    }

    public static Object b(e21 e21Var, y3e y3eVar, yk6 yk6Var) {
        fil filVar = fil.Default;
        kil kilVar = e21Var.f;
        Continuation continuation = null;
        g60 g60Var = new g60(e21Var, y3eVar, continuation, (byte) 2);
        kilVar.getClass();
        Object objA0 = al6.a0(new gya(filVar, kilVar, g60Var, continuation, (byte) 1), yk6Var);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }

    public static void k(e21 e21Var, hm8 hm8Var) {
        Object value;
        float fE = e21Var.e();
        k49 k49Var = e21Var.i;
        if (Float.isNaN(fE) || (value = hm8Var.a(e21Var.e())) == null) {
            value = k49Var.getValue();
        }
        e21Var.j(hm8Var, value);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Object obj, fil filVar, a4e a4eVar, yk6 yk6Var) {
        w11 w11Var;
        if (yk6Var instanceof w11) {
            w11Var = (w11) yk6Var;
            int i = w11Var.j;
            if ((i & Level.ALL_INT) != 0) {
                w11Var.j = i - Level.ALL_INT;
            } else {
                w11Var = new w11(this, yk6Var);
            }
        } else {
            w11Var = new w11(this, yk6Var);
        }
        Object obj2 = w11Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = w11Var.j;
        uhl uhlVar = this.l;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(obj2);
                if (d().c(obj)) {
                    kil kilVar = this.f;
                    x11 x11Var = new x11(this, obj, a4eVar, continuation, (byte) 1);
                    w11Var.j = 1;
                    kilVar.getClass();
                    if (al6.a0(new gya(filVar, kilVar, x11Var, continuation, (byte) 1), w11Var) == vo6Var) {
                        return vo6Var;
                    }
                } else if (((Boolean) this.a.invoke(obj)).booleanValue()) {
                    ((nqw) this.h).setValue(obj);
                    ((nqw) this.g).setValue(obj);
                }
                return Unit.a;
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
            uhlVar = (nqw) uhlVar;
            uhlVar.setValue(null);
            return Unit.a;
        } catch (Throwable th) {
            ((nqw) uhlVar).setValue(null);
            throw th;
        }
    }

    public final float c(float f) {
        float fG = g(f);
        float fH = fG - h();
        this.n.a(fG, 0.0f);
        return fH;
    }

    public final hm8 d() {
        return (hm8) ((nqw) this.m).getValue();
    }

    public final float e() {
        return this.j.g();
    }

    public final boolean f() {
        return (this.b == null || this.c == null || this.d == null || this.e == null) ? false : true;
    }

    public final float g(float f) {
        float f2;
        float fE = (Float.isNaN(e()) ? 0.0f : e()) + f;
        float fD = d().d();
        float[] fArr = d().b;
        if (fArr.length == 0) {
            f2 = Float.NaN;
        } else {
            float fMax = fArr[0];
            int i = 1;
            int length = fArr.length - 1;
            if (1 <= length) {
                while (true) {
                    fMax = Math.max(fMax, fArr[i]);
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
            f2 = fMax;
        }
        return ixr.c(fE, fD, f2);
    }

    public final float h() {
        if (Float.isNaN(e())) {
            jmg.c("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return e();
    }

    public final Object i(float f, yk6 yk6Var) {
        if (!f()) {
            jmg.a("AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information.");
        }
        Object value = ((nqw) this.g).getValue();
        hm8 hm8VarD = d();
        float fH = h();
        Function1 function1 = this.b;
        if (function1 == null) {
            Intrinsics.l("positionalThreshold");
            throw null;
        }
        Function0 function0 = this.c;
        if (function0 != null) {
            Object objG = j62.G(hm8VarD, fH, f, function1, function0);
            return ((Boolean) this.a.invoke(objG)).booleanValue() ? j62.z(this, objG, f, yk6Var) : j62.z(this, value, f, yk6Var);
        }
        Intrinsics.l("velocityThreshold");
        throw null;
    }

    public final void j(hm8 hm8Var, Object obj) {
        if (Intrinsics.f(d(), hm8Var)) {
            return;
        }
        ((nqw) this.m).setValue(hm8Var);
        kil kilVar = this.f;
        oil oilVar = kilVar.b;
        oil oilVar2 = kilVar.b;
        boolean zTryLock = oilVar.tryLock();
        uhl uhlVar = this.l;
        if (zTryLock) {
            try {
                z11 z11Var = this.n;
                float fE = d().e(obj);
                if (!Float.isNaN(fE)) {
                    z11Var.a(fE, 0.0f);
                    ((nqw) uhlVar).setValue(null);
                }
                ((nqw) this.g).setValue(obj);
                ((nqw) this.h).setValue(obj);
                oilVar2.c(null);
            } catch (Throwable th) {
                oilVar2.c(null);
                throw th;
            }
        }
        if (zTryLock) {
            return;
        }
        ((nqw) uhlVar).setValue(obj);
    }
}
