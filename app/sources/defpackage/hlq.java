package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hlq extends rjl {
    public final dte g;
    public final nnx h;
    public final hz0 i;
    public final elq j;
    public final to6 k;
    public final m4w l;
    public final m4w m;

    public hlq(dte dteVar, nnx nnxVar, hz0 hz0Var, elq elqVar, to6 to6Var) {
        dteVar.getClass();
        hz0Var.getClass();
        to6Var.getClass();
        this.g = dteVar;
        this.h = nnxVar;
        this.i = hz0Var;
        this.j = elqVar;
        this.k = to6Var;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.l = m4wVarC;
        this.m = m4wVarC;
        B6(zkq.b);
    }

    @Override // defpackage.rjl
    public final s63 D6() {
        boolean z;
        nnx nnxVar = this.h;
        if (nnxVar != null) {
            z = true;
        } else {
            nnxVar = this.g.c() instanceof d3r ? lnx.INSTANCE : mnx.INSTANCE;
            z = false;
        }
        onx.Companion.getClass();
        return new gg10(inx.e(nnxVar) ? R.string.peak_welcome_intro_header : R.string.plus_welcome_intro_header, nnxVar.equals(lnx.INSTANCE) ? R.raw.anim_qazaqtour_peak_welcome : R.raw.anim_qazaqtour_plus_welcome, false, z);
    }

    @Override // defpackage.rjl
    public final void F6(v13 v13Var) {
        aq0 aq0Var;
        v13Var.getClass();
        Continuation continuation = null;
        if (v13Var instanceof alq) {
            if (((gg10) E6().getValue()).c) {
                ln1.f0(a930.G(this), null, null, new glq(this, continuation, (byte) 0), 3);
                return;
            }
            return;
        }
        if (v13Var instanceof ykq) {
            if (((gg10) E6().getValue()).d) {
                ln1.f0(this.k, null, null, new glq(this, continuation, (byte) 1), 3);
            }
            ln1.f0(a930.G(this), null, null, new glq(this, continuation, (byte) 2), 3);
            return;
        }
        if (v13Var instanceof zkq) {
            f3r f3rVarC = this.g.c();
            if (f3rVarC instanceof d3r) {
                aq0Var = aq0.Peak;
            } else if (f3rVarC instanceof e3r) {
                aq0Var = aq0.Plus;
            } else if (f3rVarC instanceof b3r) {
                aq0Var = aq0.Free;
            } else {
                if (!f3rVarC.equals(c3r.a)) {
                    k530.a();
                    return;
                }
                aq0Var = aq0.Unknown;
            }
            this.i.b(new ear(aq0Var));
        }
    }

    @Override // defpackage.rjl
    public final s63 G6(v13 v13Var, s63 s63Var) {
        gg10 gg10Var = (gg10) s63Var;
        v13Var.getClass();
        gg10Var.getClass();
        return new gg10(gg10Var.a, gg10Var.b, v13Var instanceof ykq ? true : gg10Var.c, gg10Var.d);
    }
}
