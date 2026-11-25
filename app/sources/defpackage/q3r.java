package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q3r {
    public final uhl a;
    public final uhl b;
    public Object c;

    static {
        iqk.a("media3.ui.compose");
    }

    public q3r() {
        vlf vlfVar = vlf.t;
        this.a = b.d(null, vlfVar);
        this.b = b.d(Boolean.TRUE, vlfVar);
    }

    public static bhw a(zhq zhqVar) {
        if (zhqVar == null) {
            return null;
        }
        m2b m2bVar = (m2b) zhqVar;
        m2bVar.X();
        float f = m2bVar.i0.a;
        m2bVar.X();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(m2bVar.i0.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = (int) (jFloatToRawIntBits >> 32);
        if (Float.intBitsToFloat(i) == 0.0f) {
            return null;
        }
        int i2 = (int) (4294967295L & jFloatToRawIntBits);
        if (Float.intBitsToFloat(i2) == 0.0f) {
            return null;
        }
        m2bVar.X();
        float f2 = m2bVar.i0.c;
        double d = f2;
        if (d < 1.0d) {
            jFloatToRawIntBits = bhw.a(jFloatToRawIntBits, 2, Float.intBitsToFloat(i) * f2, 0.0f);
        } else if (d > 1.0d) {
            jFloatToRawIntBits = bhw.a(jFloatToRawIntBits, 1, 0.0f, Float.intBitsToFloat(i2) / f2);
        }
        return new bhw(jFloatToRawIntBits);
    }

    public final void b(zhq zhqVar) {
        if (zhqVar == null) {
            ((Boolean) ((nqw) this.b).getValue()).booleanValue();
            d(true);
            return;
        }
        m2b m2bVar = (m2b) zhqVar;
        boolean z = m2bVar.u(30) && !m2bVar.m().a.isEmpty();
        if (!z) {
            d(true);
        }
        if (z) {
            if (m2bVar.u(30) && m2bVar.m().a(2)) {
                return;
            }
            if (m2bVar.u(30) && m2bVar.m().a(3)) {
                d(false);
            } else {
                d(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(zhq zhqVar, yk6 yk6Var) {
        p3r p3rVar;
        if (yk6Var instanceof p3r) {
            p3rVar = (p3r) yk6Var;
            int i = p3rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                p3rVar.j = i - Level.ALL_INT;
            } else {
                p3rVar = new p3r(this, yk6Var);
            }
        } else {
            p3rVar = new p3r(this, yk6Var);
        }
        Object obj = p3rVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = p3rVar.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                e(zhqVar);
                if (zhqVar == null) {
                    e(null);
                    return Unit.a;
                }
                clo cloVar = new clo(this, zhqVar, (byte) 21);
                p3rVar.j = 1;
                if (baj.Y(zhqVar, cloVar, p3rVar) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            throw new KotlinNothingValueException();
        } catch (Throwable th) {
            e(null);
            throw th;
        }
    }

    public final void d(boolean z) {
        ((nqw) this.b).setValue(Boolean.valueOf(z));
    }

    public final void e(zhq zhqVar) {
        ((nqw) this.a).setValue(a(zhqVar));
        b(zhqVar);
    }
}
