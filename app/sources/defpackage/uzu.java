package defpackage;

import android.view.ViewTreeObserver;
import ch.qos.logback.classic.Level;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uzu {
    public ozu a;
    public t51 b;
    public nbd c;
    public lbo d;
    public boolean e;
    public qvm f;
    public final nzu g;
    public final kzu h;
    public boolean i;
    public byte j = 1;
    public xyu k = hzu.b;
    public final szu l = new szu(this);
    public final kiu m = new kiu(this, 9);

    public uzu(ozu ozuVar, t51 t51Var, nbd nbdVar, lbo lboVar, boolean z, qvm qvmVar, nzu nzuVar, kzu kzuVar) {
        this.a = ozuVar;
        this.b = t51Var;
        this.c = nbdVar;
        this.d = lboVar;
        this.e = z;
        this.f = qvmVar;
        this.g = nzuVar;
        this.h = kzuVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) throws Throwable {
        qzu qzuVar;
        uzu uzuVar;
        Throwable th;
        dls dlsVar;
        if (yk6Var instanceof qzu) {
            qzuVar = (qzu) yk6Var;
            int i = qzuVar.k;
            if ((i & Level.ALL_INT) != 0) {
                qzuVar.k = i - Level.ALL_INT;
            } else {
                qzuVar = new qzu(this, yk6Var);
            }
        } else {
            qzuVar = new qzu(this, yk6Var);
        }
        Object obj = qzuVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qzuVar.k;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dlsVar = qzuVar.h;
            try {
                hzg.W(obj);
                uzuVar = this;
                uzuVar.i = false;
                return ge20.a(dlsVar.b);
            } catch (Throwable th2) {
                th = th2;
                uzuVar = this;
                uzuVar.i = false;
                throw th;
            }
        }
        hzg.W(obj);
        dls dlsVar2 = new dls();
        dlsVar2.b = j;
        this.i = true;
        try {
            fil filVar = fil.Default;
            uzuVar = this;
            try {
                rzu rzuVar = new rzu(uzuVar, dlsVar2, j, null);
                qzuVar.h = dlsVar2;
                qzuVar.k = 1;
                if (uzuVar.f(filVar, rzuVar, qzuVar) == vo6Var) {
                    return vo6Var;
                }
                dlsVar = dlsVar2;
                uzuVar.i = false;
                return ge20.a(dlsVar.b);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                uzuVar.i = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            uzuVar = this;
        }
    }

    public final Object b(long j, boolean z, lwx lwxVar) {
        if (z) {
            nbd nbdVar = this.c;
            ftu ftuVar = hzu.a;
            if (nbdVar instanceof cn8) {
                return Unit.a;
            }
        }
        long jB = ge20.b(j, this.d == lbo.Horizontal ? 1 : 2, 0.0f, 0.0f);
        tzu tzuVar = new tzu(this, null);
        t51 t51Var = this.b;
        if (t51Var == null || !(this.a.d() || this.a.c())) {
            Object objInvoke = tzuVar.invoke(ge20.a(jB), lwxVar);
            return objInvoke == vo6.COROUTINE_SUSPENDED ? objInvoke : Unit.a;
        }
        Object objB = t51Var.b(jB, tzuVar, lwxVar);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
    }

    public final long c(xyu xyuVar, long j, int i) {
        vvm vvmVar = this.f.a;
        vvm vvmVarD1 = vvmVar != null ? vvmVar.d1() : null;
        long jA = vvmVarD1 != null ? vvmVarD1.A(i, j) : 0L;
        long jH = z1o.h(j, jA);
        long jE = e(h(xyuVar.a(g(e(this.d == lbo.Horizontal ? z1o.b(jH, 1, 0.0f) : z1o.b(jH, 2, 0.0f))))));
        nzu nzuVar = this.g;
        if (nzuVar.o) {
            ViewTreeObserver viewTreeObserver = ((a41) ln1.z0(nzuVar)).getViewTreeObserver();
            try {
                Method declaredMethod = a41.q2;
                if (declaredMethod == null) {
                    declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    a41.q2 = declaredMethod;
                }
                declaredMethod.invoke(viewTreeObserver, null);
            } catch (Exception unused) {
            }
        }
        long jH2 = z1o.h(jH, jE);
        vvm vvmVar2 = this.f.a;
        vvm vvmVarD2 = vvmVar2 != null ? vvmVar2.d1() : null;
        return z1o.i(z1o.i(jA, jE), vvmVarD2 != null ? vvmVarD2.h0(jE, i, jH2) : 0L);
    }

    public final float d(float f) {
        return this.e ? f * (-1.0f) : f;
    }

    public final long e(long j) {
        return this.e ? z1o.j(j, -1.0f) : j;
    }

    public final Object f(fil filVar, Function2 function2, yk6 yk6Var) {
        Object objA = this.a.a(filVar, new gmq((Object) this, false, (Object) function2, (Continuation) null, (byte) 29), yk6Var);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    public final float g(long j) {
        return Float.intBitsToFloat((int) (this.d == lbo.Horizontal ? j >> 32 : j & 4294967295L));
    }

    public final long h(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        if (this.d == lbo.Horizontal) {
            return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public final float i(long j) {
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        double dAtan2 = (float) Math.atan2(Math.abs(Float.intBitsToFloat(i)), Math.abs(Float.intBitsToFloat(i2)));
        lbo lboVar = this.d;
        if (dAtan2 >= 0.7853981633974483d) {
            if (lboVar == lbo.Vertical) {
                return Float.intBitsToFloat(i);
            }
            return 0.0f;
        }
        if (lboVar == lbo.Horizontal) {
            return Float.intBitsToFloat(i2);
        }
        return 0.0f;
    }
}
