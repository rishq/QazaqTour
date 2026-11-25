package androidx.compose.runtime;

import defpackage.ca6;
import defpackage.cm5;
import defpackage.dcl;
import defpackage.dr1;
import defpackage.ecl;
import defpackage.f6s;
import defpackage.f74;
import defpackage.g8w;
import defpackage.kuu;
import defpackage.nqw;
import defpackage.ofj;
import defpackage.ohl;
import defpackage.q2q;
import defpackage.s0f;
import defpackage.uhl;
import defpackage.vl5;
import defpackage.wce;
import defpackage.wl5;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends wl5 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final ohl e;
    public final uhl f;
    public final /* synthetic */ wce g;

    public a(wce wceVar, long j, boolean z, boolean z2, s0f s0fVar) {
        this.g = wceVar;
        this.a = j;
        this.b = z;
        this.c = z2;
        ohl ohlVar = kuu.a;
        this.e = new ohl();
        this.f = new ParcelableSnapshotMutableState(q2q.h, ofj.w);
    }

    @Override // defpackage.wl5
    public final void a(cm5 cm5Var, Function2 function2) {
        this.g.b.a(cm5Var, function2);
    }

    @Override // defpackage.wl5
    public final ohl b(cm5 cm5Var, g8w g8wVar, Function2 function2) {
        return this.g.b.b(cm5Var, g8wVar, function2);
    }

    @Override // defpackage.wl5
    public final void c(ecl eclVar) {
        this.g.b.c(eclVar);
    }

    @Override // defpackage.wl5
    public final void d() {
        this.g.A--;
    }

    @Override // defpackage.wl5
    public final boolean e() {
        return this.g.b.e();
    }

    @Override // defpackage.wl5
    public final boolean f() {
        return this.b;
    }

    @Override // defpackage.wl5
    public final boolean g() {
        return this.c;
    }

    @Override // defpackage.wl5
    public final long h() {
        return this.a;
    }

    @Override // defpackage.wl5
    public final vl5 i() {
        return this.g.h;
    }

    @Override // defpackage.wl5
    public final q2q j() {
        return (q2q) ((nqw) this.f).getValue();
    }

    @Override // defpackage.wl5
    public final CoroutineContext k() {
        return this.g.b.k();
    }

    @Override // defpackage.wl5
    public final boolean l() {
        return this.g.b.l();
    }

    @Override // defpackage.wl5
    public final void m(ecl eclVar) {
        this.g.b.m(eclVar);
    }

    @Override // defpackage.wl5
    public final void n(cm5 cm5Var) {
        wce wceVar = this.g;
        wl5 wl5Var = wceVar.b;
        wl5Var.n(wceVar.h);
        wl5Var.n(cm5Var);
    }

    @Override // defpackage.wl5
    public final void o(ecl eclVar, dcl dclVar, dr1 dr1Var) {
        this.g.b.o(eclVar, dclVar, dr1Var);
    }

    @Override // defpackage.wl5
    public final dcl p(ecl eclVar) {
        return this.g.b.p(eclVar);
    }

    @Override // defpackage.wl5
    public final ohl q(cm5 cm5Var, g8w g8wVar, ohl ohlVar) {
        return this.g.b.q(cm5Var, g8wVar, ohlVar);
    }

    @Override // defpackage.wl5
    public final void r(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.wl5
    public final void s(wce wceVar) {
        this.e.a(wceVar);
    }

    @Override // defpackage.wl5
    public final void t(f6s f6sVar) {
        this.g.b.t(f6sVar);
    }

    @Override // defpackage.wl5
    public final void u(cm5 cm5Var) {
        this.g.b.u(cm5Var);
    }

    @Override // defpackage.wl5
    public final f74 v(ca6 ca6Var) {
        return this.g.b.v(ca6Var);
    }

    @Override // defpackage.wl5
    public final void w() {
        this.g.A++;
    }

    @Override // defpackage.wl5
    public final void x(wce wceVar) {
        HashSet<Set> hashSet = this.d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                wceVar.getClass();
                set.remove(wceVar.O());
            }
        }
        if (wceVar != null) {
            this.e.l(wceVar);
        }
    }

    @Override // defpackage.wl5
    public final void y(cm5 cm5Var) {
        this.g.b.y(cm5Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[LOOP:0: B:9:0x0017->B:22:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[EDGE_INSN: B:26:0x0066->B:23:0x0066 BREAK  A[LOOP:0: B:9:0x0017->B:22:0x0063], SYNTHETIC] */
    public final void z() {
        ohl ohlVar = this.e;
        if (ohlVar.h()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                Object[] objArr = ohlVar.b;
                long[] jArr = ohlVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    wce wceVar = (wce) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(wceVar.O());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            ohlVar.b();
        }
    }
}
