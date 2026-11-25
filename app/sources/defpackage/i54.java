package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.internal.CameraUseCaseAdapter$CameraException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i54 implements i04 {
    public final bq b;
    public final bq c;
    public final pq10 d;
    public final h34 e;
    public final ly3 h;
    public final h24 k;
    public iq10 o;
    public hcx p;
    public final tb60 q;
    public final tb60 r;
    public final zxm t;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public List i = Collections.EMPTY_LIST;
    public Range j = ev2.h;
    public final Object l = new Object();
    public boolean m = true;
    public lq5 n = null;
    public final unm s = new unm((byte) 22);

    public i54(k34 k34Var, k34 k34Var2, aq aqVar, aq aqVar2, tb60 tb60Var, tb60 tb60Var2, ly3 ly3Var, zxm zxmVar, pq10 pq10Var) {
        h24 h24Var = aqVar.c;
        this.k = h24Var;
        this.b = new bq(k34Var, aqVar);
        if (k34Var2 == null || aqVar2 == null) {
            this.c = null;
        } else {
            this.c = new bq(k34Var2, aqVar2);
        }
        this.q = tb60Var;
        this.r = tb60Var2;
        this.h = ly3Var;
        this.d = pq10Var;
        String strC = aqVar2 != null ? aqVar2.a.c() : null;
        gt2 gt2Var = ((j24) h24Var).b;
        String strC2 = aqVar.a.c();
        strC2.getClass();
        ArrayList arrayListL = iz4.l(strC2);
        if (strC != null) {
            arrayListL.add(strC);
        }
        this.e = new h34(arrayListL, gt2Var);
        this.t = zxmVar;
    }

    public static void A(HashMap map) {
        HashSet hashSet;
        for (Map.Entry entry : map.entrySet()) {
            iq10 iq10Var = (iq10) entry.getKey();
            Set set = (Set) entry.getValue();
            if (set != null) {
                iq10Var.getClass();
                hashSet = new HashSet(set);
            } else {
                hashSet = null;
            }
            iq10Var.g = hashSet;
        }
    }

    public static ArrayList B(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((iq10) it.next()).getClass();
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                throw u.e(it2);
            }
        }
        return arrayList2;
    }

    public static HashMap j(LinkedHashSet linkedHashSet, xi50 xi50Var) {
        HashMap map = new HashMap();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            iq10 iq10Var = (iq10) it.next();
            map.put(iq10Var, iq10Var.g);
            HashSet hashSet = null;
            LinkedHashSet linkedHashSet2 = xi50Var != null ? (LinkedHashSet) xi50Var.c : null;
            if (linkedHashSet2 != null) {
                hashSet = new HashSet(linkedHashSet2);
            }
            iq10Var.g = hashSet;
        }
        return map;
    }

    public static Matrix r(Rect rect, Size size) {
        oo3.w("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static HashMap u(ArrayList arrayList, pq10 pq10Var, pq10 pq10Var2, Range range) {
        mq10 mq10VarF;
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iq10 iq10Var = (iq10) it.next();
            if (iq10Var instanceof hcx) {
                hcx hcxVar = (hcx) iq10Var;
                k4r k4rVar = new k4r(ebo.i(new c04((byte) 1).c));
                dcg.H(k4rVar);
                h4r h4rVar = new h4r(k4rVar);
                h4rVar.r = h4r.y;
                mq10 mq10VarF2 = h4rVar.f(false, pq10Var);
                if (mq10VarF2 == null) {
                    mq10VarF = null;
                } else {
                    zgl zglVarK = zgl.k(mq10VarF2);
                    zglVarK.b.remove(bey.U0);
                    mq10VarF = ((o54) hcxVar.l(zglVarK)).N();
                }
            } else {
                mq10VarF = iq10Var.f(false, pq10Var);
            }
            mq10 mq10VarF3 = iq10Var.f(true, pq10Var2);
            zgl zglVarK2 = mq10VarF3 != null ? zgl.k(mq10VarF3) : zgl.j();
            zglVarK2.n(mq10.b1, 0);
            if (!ev2.h.equals(range)) {
                zglVarK2.l(mq10.c1, jq5.HIGH_PRIORITY_REQUIRED, range);
                zglVarK2.n(mq10.d1, Boolean.TRUE);
            }
            mq10 mq10VarN = iq10Var.l(zglVarK2).N();
            h54 h54Var = new h54();
            h54Var.a = mq10VarF;
            h54Var.b = mq10VarN;
            map.put(iq10Var, h54Var);
        }
        return map;
    }

    public static boolean y(iq10 iq10Var) {
        if (iq10Var != null) {
            if (iq10Var.h.e(mq10.g1)) {
                return iq10Var.h.S() == oq10.VIDEO_CAPTURE;
            }
            Log.e("CameraUseCaseAdapter", iq10Var + " UseCase does not have capture type.");
        }
        return false;
    }

    @Override // defpackage.i04
    public final i34 a() {
        return this.b.c;
    }

    public final void c(Collection collection, xi50 xi50Var) {
        chj.D("CameraUseCaseAdapter", "addUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + xi50Var);
        synchronized (this.l) {
            try {
                bq bqVar = this.b;
                h24 h24Var = this.k;
                bqVar.b(h24Var);
                bq bqVar2 = this.c;
                if (bqVar2 != null) {
                    bqVar2.b(h24Var);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f);
                linkedHashSet.addAll(collection);
                HashMap mapJ = j(linkedHashSet, xi50Var);
                try {
                    i(q(linkedHashSet, this.c != null));
                } catch (IllegalArgumentException e) {
                    A(mapJ);
                    throw new CameraUseCaseAdapter$CameraException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(uv3 uv3Var) {
        Map map = uv3Var.i.a;
        ArrayList<iq10> arrayList = uv3Var.b;
        synchronized (this.l) {
            try {
                for (iq10 iq10Var : arrayList) {
                    Rect rectE = this.b.c.a.e();
                    ev2 ev2Var = (ev2) map.get(iq10Var);
                    ev2Var.getClass();
                    Matrix matrixR = r(rectE, ev2Var.a);
                    iq10Var.getClass();
                    iq10Var.l = new Matrix(matrixR);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        List list = this.i;
        ArrayList arrayList2 = uv3Var.b;
        LinkedHashSet linkedHashSet = uv3Var.a;
        ArrayList arrayListB = B(arrayList2, list);
        ArrayList arrayList3 = new ArrayList(linkedHashSet);
        arrayList3.removeAll(arrayList2);
        ArrayList arrayListB2 = B(arrayList3, arrayListB);
        if (!arrayListB2.isEmpty()) {
            chj.c0("CameraUseCaseAdapter", "Unused effects: " + arrayListB2);
        }
        Iterator it = uv3Var.e.iterator();
        while (it.hasNext()) {
            ((iq10) it.next()).A(this.b);
        }
        this.b.k(uv3Var.e);
        if (this.c != null) {
            for (iq10 iq10Var2 : uv3Var.e) {
                bq bqVar = this.c;
                Objects.requireNonNull(bqVar);
                iq10Var2.A(bqVar);
            }
            bq bqVar2 = this.c;
            Objects.requireNonNull(bqVar2);
            bqVar2.k(uv3Var.e);
        }
        if (uv3Var.e.isEmpty()) {
            for (iq10 iq10Var3 : uv3Var.d) {
                Map map2 = uv3Var.i.a;
                if (map2.containsKey(iq10Var3)) {
                    ev2 ev2Var2 = (ev2) map2.get(iq10Var3);
                    Objects.requireNonNull(ev2Var2);
                    lq5 lq5Var = ev2Var2.f;
                    if (lq5Var != null) {
                        gqv gqvVar = iq10Var3.o;
                        ebo eboVar = gqvVar.g.b;
                        Objects.requireNonNull(lq5Var);
                        if (lq5Var.c().size() == gqvVar.g.b.c().size()) {
                            Iterator it2 = lq5Var.c().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    er2 er2Var = (er2) it2.next();
                                    if (!eboVar.b.containsKey(er2Var) || !Objects.equals(eboVar.g(er2Var), lq5Var.g(er2Var))) {
                                    }
                                }
                            }
                        }
                        iq10Var3.i = iq10Var3.w(lq5Var);
                        if (this.m) {
                            this.b.j(iq10Var3);
                            bq bqVar3 = this.c;
                            if (bqVar3 != null) {
                                bqVar3.j(iq10Var3);
                            }
                        }
                    }
                }
            }
        }
        for (iq10 iq10Var4 : uv3Var.c) {
            h54 h54Var = (h54) uv3Var.h.get(iq10Var4);
            Objects.requireNonNull(h54Var);
            bq bqVar4 = this.c;
            bq bqVar5 = this.b;
            mq10 mq10Var = h54Var.a;
            if (bqVar4 != null) {
                iq10Var4.b(bqVar5, bqVar4, mq10Var, h54Var.b);
                ev2 ev2Var3 = (ev2) uv3Var.i.a.get(iq10Var4);
                ev2Var3.getClass();
                jcx jcxVar = uv3Var.j;
                jcxVar.getClass();
                iq10Var4.i = iq10Var4.x(ev2Var3, (ev2) jcxVar.a.get(iq10Var4));
            } else {
                iq10Var4.b(bqVar5, null, mq10Var, h54Var.b);
                ev2 ev2Var4 = (ev2) uv3Var.i.a.get(iq10Var4);
                ev2Var4.getClass();
                iq10Var4.i = iq10Var4.x(ev2Var4, null);
            }
        }
        if (this.m) {
            this.b.l(uv3Var.c);
            bq bqVar6 = this.c;
            if (bqVar6 != null) {
                bqVar6.l(uv3Var.c);
            }
        }
        Iterator it3 = uv3Var.c.iterator();
        while (it3.hasNext()) {
            ((iq10) it3.next()).q();
        }
        this.f.clear();
        this.f.addAll(uv3Var.a);
        this.g.clear();
        this.g.addAll(uv3Var.b);
        this.o = uv3Var.g;
        this.p = uv3Var.f;
    }

    public final void p() {
        synchronized (this.l) {
            try {
                if (!this.m) {
                    if (!this.g.isEmpty()) {
                        this.b.b(this.k);
                        bq bqVar = this.c;
                        if (bqVar != null) {
                            bqVar.b(this.k);
                        }
                    }
                    this.b.l(this.g);
                    bq bqVar2 = this.c;
                    if (bqVar2 != null) {
                        bqVar2.l(this.g);
                    }
                    synchronized (this.l) {
                        try {
                            lq5 lq5Var = this.n;
                            if (lq5Var != null) {
                                this.b.d.a(lq5Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Iterator it = this.g.iterator();
                    while (it.hasNext()) {
                        ((iq10) it.next()).q();
                    }
                    this.m = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x02f5  */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0164, code lost:
    
        if (r3 != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x016a, code lost:
    
        return q(r25, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.uv3 q(java.util.LinkedHashSet r25, boolean r26) {
        /*
            Method dump skipped, instruction units count: 979
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i54.q(java.util.LinkedHashSet, boolean):uv3");
    }

    public final void s() {
        synchronized (this.l) {
            try {
                if (this.m) {
                    this.b.k(new ArrayList(this.g));
                    bq bqVar = this.c;
                    if (bqVar != null) {
                        bqVar.k(new ArrayList(this.g));
                    }
                    synchronized (this.l) {
                        zp zpVar = this.b.d;
                        this.n = zpVar.b.e();
                        zpVar.h();
                    }
                    this.m = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int t() {
        synchronized (this.l) {
            try {
                return this.h.b() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet v(LinkedHashSet linkedHashSet, boolean z) {
        int i;
        HashSet hashSet = new HashSet();
        synchronized (this.l) {
            Iterator it = this.i.iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
            i = z ? 3 : 0;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            iq10 iq10Var = (iq10) it2.next();
            oo3.w("Only support one level of sharing for now.", !(iq10Var instanceof hcx));
            Iterator it3 = iq10Var.k().iterator();
            while (it3.hasNext()) {
                int iIntValue = ((Integer) it3.next()).intValue();
                if ((i & iIntValue) == iIntValue) {
                    hashSet.add(iq10Var);
                    break;
                }
            }
        }
        return hashSet;
    }

    public final List w() {
        ArrayList arrayList;
        synchronized (this.l) {
            arrayList = new ArrayList(this.f);
        }
        return arrayList;
    }

    public final void x() {
        synchronized (this.l) {
            this.k.z();
        }
    }

    public final void z(ArrayList arrayList) {
        synchronized (this.l) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((iq10) it.next()).g = null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f);
            linkedHashSet.removeAll(arrayList);
            i(q(linkedHashSet, this.c != null));
        }
    }
}
