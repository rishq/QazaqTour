package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class iq10 {
    public mq10 e;
    public final mq10 f;
    public HashSet g;
    public mq10 h;
    public ev2 i;
    public mq10 j;
    public Rect k;
    public k34 m;
    public k34 n;
    public boolean a = false;
    public final HashSet b = new HashSet();
    public final Object c = new Object();
    public fq10 d = fq10.INACTIVE;
    public Matrix l = new Matrix();
    public gqv o = gqv.a();
    public gqv p = gqv.a();

    public iq10(mq10 mq10Var) {
        this.f = mq10Var;
        this.h = mq10Var;
    }

    public final void A(k34 k34Var) {
        y();
        synchronized (this.c) {
            try {
                k34 k34Var2 = this.m;
                if (k34Var == k34Var2) {
                    this.b.remove(k34Var2);
                    this.m = null;
                }
                k34 k34Var3 = this.n;
                if (k34Var == k34Var3) {
                    this.b.remove(k34Var3);
                    this.n = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.i = null;
        this.k = null;
        this.h = this.f;
        this.e = null;
        this.j = null;
    }

    public final void B(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.o = (gqv) list.get(0);
        if (list.size() > 1) {
            this.p = (gqv) list.get(1);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (bt8 bt8Var : ((gqv) it.next()).b()) {
                if (bt8Var.j == null) {
                    bt8Var.j = getClass();
                }
            }
        }
    }

    public final void a(aqv aqvVar, ev2 ev2Var) {
        Range range = ev2.h;
        if (!range.equals(ev2Var.e)) {
            ((zgl) aqvVar.b.e).n(y74.k, ev2Var.e);
            return;
        }
        synchronized (this.c) {
            try {
                k34 k34Var = this.m;
                k34Var.getClass();
                ArrayList arrayListE = k34Var.g().i().e(AeFpsRangeQuirk.class);
                boolean z = true;
                if (arrayListE.size() > 1) {
                    z = false;
                }
                oo3.w("There should not have more than one AeFpsRangeQuirk.", z);
                if (!arrayListE.isEmpty()) {
                    Range range2 = ((AeFpsRangeLegacyQuirk) ((AeFpsRangeQuirk) arrayListE.get(0))).a;
                    if (range2 != null) {
                        range = range2;
                    }
                    ((zgl) aqvVar.b.e).n(y74.k, range);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(k34 k34Var, k34 k34Var2, mq10 mq10Var, mq10 mq10Var2) {
        synchronized (this.c) {
            this.m = k34Var;
            this.n = k34Var2;
            this.b.add(k34Var);
            if (k34Var2 != null) {
                this.b.add(k34Var2);
            }
        }
        this.e = mq10Var;
        this.j = mq10Var2;
        this.h = n(k34Var.g(), this.e, this.j);
        r();
    }

    public final k34 c() {
        k34 k34Var;
        synchronized (this.c) {
            k34Var = this.m;
        }
        return k34Var;
    }

    public final o24 d() {
        synchronized (this.c) {
            try {
                k34 k34Var = this.m;
                if (k34Var == null) {
                    return o24.a;
                }
                return k34Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String e() {
        k34 k34VarC = c();
        oo3.C(k34VarC, "No camera attached to use case: " + this);
        return k34VarC.g().c();
    }

    public abstract mq10 f(boolean z, pq10 pq10Var);

    public final String g() {
        String str = (String) this.h.b(bey.T0, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public final int h(k34 k34Var, boolean z) {
        int iP = k34Var.g().p(((dcg) this.h).x());
        return (k34Var.n() || !z) ? iP : io00.i(-iP);
    }

    public final k34 i() {
        k34 k34Var;
        synchronized (this.c) {
            k34Var = this.n;
        }
        return k34Var;
    }

    public Set j(i34 i34Var) {
        return null;
    }

    public HashSet k() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    public lq10 l(lq5 lq5Var) {
        return new owm(zgl.k(lq5Var));
    }

    public final boolean m(k34 k34Var) {
        int iIntValue = ((Integer) ((dcg) this.h).b(dcg.E0, -1)).intValue();
        if (iIntValue == -1 || iIntValue == 0) {
            return false;
        }
        if (iIntValue == 1) {
            return true;
        }
        if (iIntValue == 2) {
            return k34Var.h();
        }
        k530.h(fbu.f(iIntValue, "Unknown mirrorMode: "));
        return false;
    }

    public final mq10 n(i34 i34Var, mq10 mq10Var, mq10 mq10Var2) {
        zgl zglVarJ;
        if (mq10Var2 != null) {
            zglVarJ = zgl.k(mq10Var2);
            zglVarJ.b.remove(bey.T0);
        } else {
            zglVarJ = zgl.j();
        }
        TreeMap treeMap = zglVarJ.b;
        er2 er2Var = dcg.B0;
        mq10 mq10Var3 = this.f;
        if (mq10Var3.e(er2Var) || mq10Var3.e(dcg.F0)) {
            er2 er2Var2 = dcg.J0;
            if (treeMap.containsKey(er2Var2)) {
                treeMap.remove(er2Var2);
            }
        }
        er2 er2Var3 = dcg.J0;
        if (mq10Var3.e(er2Var3)) {
            er2 er2Var4 = dcg.H0;
            if (treeMap.containsKey(er2Var4) && ((i8t) mq10Var3.g(er2Var3)).b != null) {
                treeMap.remove(er2Var4);
            }
        }
        Iterator it = mq10Var3.c().iterator();
        while (it.hasNext()) {
            lq5.t(zglVarJ, zglVarJ, mq10Var3, (er2) it.next());
        }
        if (mq10Var != null) {
            for (er2 er2Var5 : mq10Var.c()) {
                if (!er2Var5.a.equals(bey.T0.a)) {
                    lq5.t(zglVarJ, zglVarJ, mq10Var, er2Var5);
                }
            }
        }
        if (treeMap.containsKey(dcg.F0)) {
            er2 er2Var6 = dcg.B0;
            if (treeMap.containsKey(er2Var6)) {
                treeMap.remove(er2Var6);
            }
        }
        er2 er2Var7 = dcg.J0;
        if (treeMap.containsKey(er2Var7) && ((i8t) zglVarJ.g(er2Var7)).c != 0) {
            zglVarJ.n(mq10.e1, Boolean.TRUE);
        }
        chj.D("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.g + ", this = " + this);
        HashSet<f8f> hashSet = this.g;
        if (hashSet != null) {
            int i = fx9.c;
            Range range = ev2.h;
            qi20 qi20Var = ri20.c;
            cx9 cx9Var = cx9.d;
            for (f8f f8fVar : hashSet) {
                if (f8fVar instanceof fx9) {
                    cx9Var = ((fx9) f8fVar).a;
                } else if (f8fVar instanceof dvd) {
                    dvd dvdVar = (dvd) f8fVar;
                    range = new Range(Integer.valueOf(dvdVar.a), Integer.valueOf(dvdVar.b));
                } else if (f8fVar instanceof ri20) {
                    qi20Var = ((ri20) f8fVar).a;
                }
            }
            if ((this instanceof h4r) || i54.y(this)) {
                zglVarJ.n(tbg.A0, cx9Var);
            }
            zglVarJ.n(mq10.c1, range);
            int i2 = eq10.a[qi20Var.ordinal()];
            if (i2 == 1) {
                zglVarJ.n(mq10.h1, 1);
                zglVarJ.n(mq10.j1, 1);
            } else if (i2 == 2) {
                zglVarJ.n(mq10.h1, 0);
                zglVarJ.n(mq10.j1, 2);
            } else if (i2 == 3) {
                zglVarJ.n(mq10.h1, 2);
                zglVarJ.n(mq10.j1, 0);
            }
        }
        return t(i34Var, l(zglVarJ));
    }

    public final void o() {
        this.d = fq10.ACTIVE;
        q();
    }

    public final void p() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((gq10) it.next()).c(this);
        }
    }

    public final void q() {
        int iOrdinal = this.d.ordinal();
        HashSet hashSet = this.b;
        if (iOrdinal == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((gq10) it.next()).i(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((gq10) it2.next()).p(this);
            }
        }
    }

    public mq10 t(i34 i34Var, lq10 lq10Var) {
        HashSet<f8f> hashSet = this.g;
        boolean z = false;
        if (hashSet != null) {
            boolean z2 = false;
            for (f8f f8fVar : hashSet) {
                if (f8fVar instanceof obg) {
                    z2 = ((obg) f8fVar).a;
                }
            }
            lq10Var.r().n(ebg.g, Integer.valueOf(z2 ? 1 : 0));
        }
        if (i34Var.i().c(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            zgl zglVarR = lq10Var.r();
            er2 er2Var = ebg.i;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(zglVarR.b(er2Var, bool2))) {
                chj.c0("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                chj.K("ImageCapture", "Requesting software JPEG due to device quirk.");
                lq10Var.r().n(er2Var, bool2);
            }
        }
        zgl zglVarR2 = lq10Var.r();
        Boolean bool3 = Boolean.TRUE;
        er2 er2Var2 = ebg.i;
        Boolean bool4 = Boolean.FALSE;
        if (bool3.equals(zglVarR2.b(er2Var2, bool4))) {
            if (c() != null) {
                c().e().z();
            }
            Integer num = (Integer) zglVarR2.b(ebg.f, null);
            if (num == null || num.intValue() == 256) {
                z = true;
            } else {
                chj.c0("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z) {
                chj.c0("ImageCapture", "Unable to support software JPEG. Disabling.");
                zglVarR2.n(er2Var2, bool4);
            }
        }
        Integer num2 = (Integer) lq10Var.r().b(ebg.f, null);
        if (num2 != null) {
            if (c() != null) {
                c().e().z();
            }
            lq10Var.r().n(tbg.y0, Integer.valueOf(z ? 35 : num2.intValue()));
        } else {
            zgl zglVarR3 = lq10Var.r();
            er2 er2Var3 = ebg.g;
            if (Objects.equals(zglVarR3.b(er2Var3, null), 2)) {
                lq10Var.r().n(tbg.y0, 32);
            } else if (Objects.equals(lq10Var.r().b(er2Var3, null), 3)) {
                lq10Var.r().n(tbg.y0, 32);
                lq10Var.r().n(tbg.z0, 256);
            } else if (Objects.equals(lq10Var.r().b(er2Var3, null), 1)) {
                lq10Var.r().n(tbg.y0, 4101);
                lq10Var.r().n(tbg.A0, cx9.c);
            } else if (z) {
                lq10Var.r().n(tbg.y0, 35);
            } else {
                List list = (List) lq10Var.r().b(dcg.I0, null);
                if (list == null || dbg.F(256, list)) {
                    lq10Var.r().n(tbg.y0, 256);
                } else if (dbg.F(35, list)) {
                    lq10Var.r().n(tbg.y0, 35);
                }
            }
        }
        return lq10Var.N();
    }

    public void u() {
        this.a = true;
    }

    public void v() {
        this.a = false;
    }

    public abstract ev2 w(lq5 lq5Var);

    public abstract ev2 x(ev2 ev2Var, ev2 ev2Var2);

    public abstract void y();

    public void z(Rect rect) {
        this.k = rect;
    }

    public void r() {
    }

    public void s() {
    }
}
