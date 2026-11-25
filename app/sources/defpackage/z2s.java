package defpackage;

import androidx.compose.runtime.b;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import me.saket.telephoto.zoomable.internal.ZoomableSavedState;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class z2s implements rf30 {
    public static final fzq o = new fzq(va1.F, p2s.b, 19);
    public final k49 a;
    public final uhl b;
    public final uhl c;
    public final uhl d;
    public final uhl e;
    public final uhl f;
    public final uhl g;
    public final uhl h;
    public final uhl i;
    public final uhl j;
    public final k49 k;
    public final uhl l;
    public final k49 m;
    public final gw7 n;

    public z2s(final ZoomableSavedState zoomableSavedState, int i) {
        byte b = 1;
        zoomableSavedState = (i & 1) != 0 ? null : zoomableSavedState;
        this.a = pqw.b(new u2s(this, (byte) 0));
        pqw.b(new u2s(this, (byte) 4));
        vlf vlfVar = vlf.t;
        this.b = b.d(true, vlfVar);
        this.c = b.d(ofj.h, vlfVar);
        this.d = b.d(jy9.g, vlfVar);
        this.e = b.d(new if30(3), vlfVar);
        this.f = b.d(new wif(3), vlfVar);
        this.g = b.d(huh.Ltr, vlfVar);
        this.h = b.d(kf30.a, vlfVar);
        this.i = b.d(new bhw(9205357640488583168L), vlfVar);
        this.j = b.d(new rke() { // from class: o2s
            @Override // defpackage.rke
            public final qke a(ske skeVar) {
                long j = skeVar.a;
                ZoomableSavedState zoomableSavedState2 = zoomableSavedState;
                if (zoomableSavedState2 == null) {
                    return new qke(1.0f, 0L, o41.y(j));
                }
                w41 w41Var = new w41(this, skeVar, (byte) 14);
                ZoomableSavedState.StateRestorerInfo stateRestorerInfo = zoomableSavedState2.e;
                long jT = s9j.T(zoomableSavedState2.b);
                if ((!z1o.d(jT, 0L) || zoomableSavedState2.c != 1.0f) && stateRestorerInfo != null) {
                    long j2 = stateRestorerInfo.b;
                    if (!bhw.b(o41.b(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L))), j)) {
                        long j3 = stateRestorerInfo.d;
                        long jG = yg8.g(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
                        long jT2 = s9j.T(stateRestorerInfo.c);
                        long j4 = skeVar.b;
                        float fD = cb60.D(jG) / cb60.D(j4);
                        pi6 pi6Var = new pi6(j4, fD);
                        long jA = pi6Var.a();
                        long jW = cb60.w(z1o.h(new z1o(z1o.h(z1o.i(cb60.I(jT2, jA), 0L), o41.y(((ske) new gp(skeVar, (byte) 21).i).a))).a, 0L), jA);
                        long j5 = skeVar.c;
                        return new qke(fD, ((zg6) w41Var.invoke(new zg6(j5, z1o.h(jW, j5)), pi6Var)).b, o41.y(j));
                    }
                }
                return new qke(zoomableSavedState2.c, jT, s9j.T(zoomableSavedState2.d));
            }
        }, vlfVar);
        this.k = pqw.b(new u2s(this, b));
        this.l = b.d(null, vlfVar);
        pqw.b(new u2s(this, (byte) 3));
        this.m = pqw.b(new u2s(this, (byte) 2));
        this.n = new gw7(new yvq(this, b));
    }

    public final Object b(yk6 yk6Var) {
        ske skeVarD = d();
        Continuation continuation = null;
        if (skeVarD == null) {
            k530.f("shouldn't have gotten called");
            return null;
        }
        qke qkeVarA = h().a(skeVarD);
        long j = skeVarD.b;
        float f = qkeVarA.b;
        hf30 hf30Var = i().b;
        Object objY = this.n.y(fil.Default, new kbb(qkeVarA, new pi6(j, ixr.c(f, (1.0f - 0.0f) * (hf30Var.a(j) / cb60.D(j)), (1.0f + 0.0f) * (Math.max(hf30Var.a, hf30Var.a(j)) / cb60.D(j)))).b, continuation, (byte) 2), yk6Var);
        return objY == vo6.COROUTINE_SUSPENDED ? objY : Unit.a;
    }

    public final qke c() {
        ske skeVarD = d();
        if (skeVarD != null) {
            return h().a(skeVarD);
        }
        return null;
    }

    public final ske d() {
        v2s v2sVar = (v2s) this.k.getValue();
        long j = ((bhw) ((nqw) this.i).getValue()).a;
        z2s z2sVar = v2sVar.a;
        uhl uhlVar = z2sVar.d;
        uhl uhlVar2 = z2sVar.g;
        if (z2sVar.j()) {
            zis zisVarA = ((mf30) ((nqw) z2sVar.h).getValue()).a(j, (huh) ((nqw) uhlVar2).getValue());
            long jA = ((zh6) ((nqw) z2sVar.c).getValue()).a(zisVarA.d(), j);
            int i = fuu.a;
            if (jA != yg8.g(0.0f, 0.0f)) {
                long jA2 = ((zy) ((nqw) uhlVar).getValue()).a(cb60.G(yg8.c0(zisVarA.d(), jA)), cb60.G(j), (huh) ((nqw) uhlVar2).getValue());
                return new ske(j, jA, z1o.i(zisVarA.e(), cb60.w(hzg.b((int) (jA2 >> 32), (int) (jA2 & 4294967295L)) ^ (-9223372034707292160L), jA)), zisVarA, (zy) ((nqw) uhlVar).getValue(), (huh) ((nqw) uhlVar2).getValue());
            }
            i1f.v("Base zoom shouldn't be zero. content bounds = ", zisVarA, ", viewport size = ", bhw.g(j));
        }
        return null;
    }

    public final boolean e(long j) {
        ske skeVarD = d();
        if (skeVarD != null) {
            qke qkeVarA = h().a(skeVarD);
            pi6 pi6Var = new pi6(skeVarD.b, qkeVarA.b);
            long jW = cb60.w(j, pi6Var.a());
            long j2 = skeVarD.c;
            long jH = z1o.h(qkeVarA.a, jW);
            zg6 zg6Var = new zg6(j2, jH);
            if (!hzg.E(z1o.i(j2, jH))) {
                k530.d("Offset can't be infinite ".concat(g(new Pair("panDelta", new z1o(j)))));
                return false;
            }
            long jH2 = z1o.h(jW, z1o.h(f(zg6Var, pi6Var, skeVarD).b, jH));
            if (Math.abs(Math.abs(z1o.f(jW)) > Math.abs(z1o.g(jW)) ? z1o.f(jH2) : z1o.g(jH2)) > 0.001f) {
                return true;
            }
        }
        return false;
    }

    public final zg6 f(zg6 zg6Var, pi6 pi6Var, ske skeVar) {
        if (hzg.E(z1o.i(zg6Var.a, zg6Var.b))) {
            zis zisVar = skeVar.d;
            return zg6Var.a(new t2s(pi6Var, cb60.I(zisVar.e(), pi6Var.a()), this, zisVar, skeVar));
        }
        k530.d("Can't coerce an infinite offset ".concat(g(new Pair("proposedZoom", pi6Var))));
        return null;
    }

    public final String g(Pair... pairArr) {
        StringBuilder sb = new StringBuilder("\n");
        for (Pair pair : pairArr) {
            sb.append(((String) pair.b) + " = " + pair.c);
            sb.append('\n');
        }
        ske skeVarD = d();
        sb.append("gestureStateInputs = " + skeVarD);
        sb.append('\n');
        sb.append("gestureState = " + c());
        sb.append('\n');
        sb.append("contentTransformation = " + ((n2s) this.a.getValue()));
        sb.append('\n');
        sb.append("contentScale = " + ((zh6) ((nqw) this.c).getValue()));
        sb.append('\n');
        sb.append("contentAlignment = " + ((zy) ((nqw) this.d).getValue()));
        sb.append('\n');
        sb.append("isReadyToInteract = " + j());
        sb.append('\n');
        sb.append("unscaledContentLocation = " + ((mf30) ((nqw) this.h).getValue()));
        sb.append('\n');
        sb.append("unscaledContentBounds = " + (skeVarD != null ? skeVarD.d : null));
        sb.append('\n');
        sb.append("zoomSpec = " + i());
        sb.append("\nPlease share this error message to https://github.com/saket/telephoto/issues/41?\n");
        return sb.toString();
    }

    public final rke h() {
        return (rke) ((nqw) this.j).getValue();
    }

    public final if30 i() {
        return (if30) ((nqw) this.e).getValue();
    }

    public final boolean j() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final boolean k() {
        ske skeVarD = d();
        if (skeVarD == null) {
            return false;
        }
        qke qkeVarA = h().a(skeVarD);
        long j = skeVarD.b;
        float f = qkeVarA.b;
        hf30 hf30Var = i().b;
        return Math.abs(f - new pi6(j, ixr.c(f, (1.0f - 0.0f) * (hf30Var.a(j) / cb60.D(j)), (1.0f + 0.0f) * (Math.max(hf30Var.a, hf30Var.a(j)) / cb60.D(j)))).b) > 0.001f;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0118, code lost:
    
        if (r1.b(r11) == r12) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(float r19, long r20, defpackage.te1 r22, defpackage.yk6 r23) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2s.l(float, long, te1, yk6):java.lang.Object");
    }
}
