package defpackage;

import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rkj implements w5x {
    public final uhl b;
    public final uhl c;
    public final uhl d;
    public final uhl e;
    public final uhl f;
    public final uhl g;
    public final uhl h;
    public final k49 i;
    public final uhl j;
    public final uhl k;
    public final uhl l;
    public final uhl m;
    public final k49 n;
    public final kil o;

    public rkj() {
        Boolean bool = Boolean.FALSE;
        vlf vlfVar = vlf.t;
        this.b = b.d(bool, vlfVar);
        this.c = b.d(1, vlfVar);
        this.d = b.d(1, vlfVar);
        this.e = b.d(bool, vlfVar);
        this.f = b.d(null, vlfVar);
        this.g = b.d(Float.valueOf(1.0f), vlfVar);
        this.h = b.d(bool, vlfVar);
        this.i = pqw.b(new pkj(this, (byte) 1));
        this.j = b.d(null, vlfVar);
        Float fValueOf = Float.valueOf(0.0f);
        this.k = b.d(fValueOf, vlfVar);
        this.l = b.d(fValueOf, vlfVar);
        this.m = b.d(Long.MIN_VALUE, vlfVar);
        this.n = pqw.b(new pkj(this, (byte) 0));
        pqw.b(new pkj(this, (byte) 2));
        this.o = new kil();
    }

    public final dlj c() {
        return (dlj) ((nqw) this.f).getValue();
    }

    public final elj d() {
        return (elj) ((nqw) this.j).getValue();
    }

    public final int e() {
        return ((Number) ((nqw) this.c).getValue()).intValue();
    }

    public final float f() {
        return ((Number) ((nqw) this.l).getValue()).floatValue();
    }

    public final float g() {
        return ((Number) ((nqw) this.g).getValue()).floatValue();
    }

    @Override // defpackage.w5x
    public final Object getValue() {
        return Float.valueOf(f());
    }

    public final boolean h(int i, long j) {
        elj eljVarD = d();
        if (eljVarD == null) {
            return true;
        }
        uhl uhlVar = this.m;
        long jLongValue = ((Number) ((nqw) uhlVar).getValue()).longValue() == Long.MIN_VALUE ? 0L : j - ((Number) ((nqw) uhlVar).getValue()).longValue();
        ((nqw) uhlVar).setValue(Long.valueOf(j));
        c();
        dlj dljVarC = c();
        float fA = dljVarC != null ? dljVarC.a(eljVarD) : 1.0f;
        float fB = (jLongValue / 1000000) / eljVarD.b();
        k49 k49Var = this.i;
        float fFloatValue = ((Number) k49Var.getValue()).floatValue() * fB;
        float fFloatValue2 = ((Number) k49Var.getValue()).floatValue();
        uhl uhlVar2 = this.k;
        float fFloatValue3 = fFloatValue2 < 0.0f ? 0.0f - (((Number) ((nqw) uhlVar2).getValue()).floatValue() + fFloatValue) : (((Number) ((nqw) uhlVar2).getValue()).floatValue() + fFloatValue) - fA;
        if (0.0f == fA) {
            k(0.0f);
            return false;
        }
        if (fFloatValue3 < 0.0f) {
            k(ixr.c(((Number) ((nqw) uhlVar2).getValue()).floatValue(), 0.0f, fA) + fFloatValue);
            return true;
        }
        float f = fA - 0.0f;
        int i2 = (int) (fFloatValue3 / f);
        int i3 = i2 + 1;
        if (e() + i3 > i) {
            k(((Number) this.n.getValue()).floatValue());
            i(i);
            return false;
        }
        i(e() + i3);
        float f2 = fFloatValue3 - (i2 * f);
        k(((Number) k49Var.getValue()).floatValue() < 0.0f ? fA - f2 : 0.0f + f2);
        return true;
    }

    public final void i(int i) {
        ((nqw) this.c).setValue(Integer.valueOf(i));
    }

    public final void j(boolean z) {
        ((nqw) this.b).setValue(Boolean.valueOf(z));
    }

    public final void k(float f) {
        elj eljVarD;
        ((nqw) this.k).setValue(Float.valueOf(f));
        if (((Boolean) ((nqw) this.h).getValue()).booleanValue() && (eljVarD = d()) != null) {
            f -= f % (1.0f / eljVarD.n);
        }
        ((nqw) this.l).setValue(Float.valueOf(f));
    }
}
