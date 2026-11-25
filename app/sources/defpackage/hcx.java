package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hcx extends iq10 {
    public aqv A;
    public aqv B;
    public bqv C;
    public final icx q;
    public final no20 r;
    public final tb60 s;
    public final tb60 t;
    public hys u;
    public zt9 v;
    public otx w;
    public otx x;
    public otx y;
    public otx z;

    public hcx(k34 k34Var, k34 k34Var2, tb60 tb60Var, tb60 tb60Var2, HashSet hashSet, pq10 pq10Var) {
        super(H(hashSet));
        this.q = H(hashSet);
        this.s = tb60Var;
        this.t = tb60Var2;
        this.r = new no20(k34Var, k34Var2, hashSet, pq10Var, new s3x(this, (byte) 8));
        HashSet hashSet2 = ((iq10) hashSet.iterator().next()).g;
        this.g = hashSet2 != null ? new HashSet(hashSet2) : null;
    }

    public static ArrayList G(iq10 iq10Var) {
        ArrayList arrayList = new ArrayList();
        if (!(iq10Var instanceof hcx)) {
            arrayList.add(iq10Var.h.S());
            return arrayList;
        }
        Iterator it = ((hcx) iq10Var).r.b.iterator();
        while (it.hasNext()) {
            arrayList.add(((iq10) it.next()).h.S());
        }
        return arrayList;
    }

    public static icx H(HashSet hashSet) {
        zgl zglVarJ = zgl.j();
        new o54(zglVarJ);
        zglVarJ.n(tbg.y0, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            iq10 iq10Var = (iq10) it.next();
            if (iq10Var.h.e(mq10.g1)) {
                arrayList.add(iq10Var.h.S());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        zglVarJ.n(icx.c, arrayList);
        zglVarJ.n(dcg.E0, 2);
        zglVarJ.n(mq10.l1, kcx.PREVIEW_VIDEO_STILL);
        return new icx(ebo.i(zglVarJ));
    }

    public final void C() {
        bqv bqvVar = this.C;
        if (bqvVar != null) {
            bqvVar.b();
            this.C = null;
        }
        otx otxVar = this.w;
        if (otxVar != null) {
            otxVar.b();
            this.w = null;
        }
        otx otxVar2 = this.x;
        if (otxVar2 != null) {
            otxVar2.b();
            this.x = null;
        }
        otx otxVar3 = this.y;
        if (otxVar3 != null) {
            otxVar3.b();
            this.y = null;
        }
        otx otxVar4 = this.z;
        if (otxVar4 != null) {
            otxVar4.b();
            this.z = null;
        }
        hys hysVar = this.u;
        if (hysVar != null) {
            ((gr8) hysVar.c).release();
            egj.b0(new vke(hysVar, (byte) 29));
            this.u = null;
        }
        zt9 zt9Var = this.v;
        if (zt9Var != null) {
            ((utx) zt9Var.c).release();
            egj.b0(new ig5((Object) zt9Var, (byte) 21));
            this.v = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List D(String str, String str2, mq10 mq10Var, ev2 ev2Var, ev2 ev2Var2) {
        boolean z;
        cx9 cx9Var = ev2Var.c;
        egj.R();
        no20 no20Var = this.r;
        if (ev2Var2 == null) {
            otx otxVarE = E(str, str2, mq10Var, ev2Var, null);
            k34 k34VarC = c();
            Objects.requireNonNull(k34VarC);
            hys hysVar = new hys(k34VarC, new gr8(cx9Var));
            this.u = hysVar;
            boolean z2 = this.k != null;
            int iX = ((dcg) this.h).x();
            no20Var.getClass();
            HashMap map = new HashMap();
            for (iq10 iq10Var : no20Var.b) {
                j8t j8tVar = no20Var.l;
                k34 k34Var = no20Var.g;
                no20 no20Var2 = no20Var;
                boolean z3 = z2;
                fu2 fu2VarQ = no20Var2.q(iq10Var, j8tVar, k34Var, otxVarE, iX, z3);
                int iP = no20Var2.g.a().p(((dcg) iq10Var.h).x());
                mo20 mo20Var = (mo20) no20Var2.d.get(iq10Var);
                Objects.requireNonNull(mo20Var);
                mo20Var.d.c = iP;
                map.put(iq10Var, fu2VarQ);
                no20Var = no20Var2;
                z2 = z3;
            }
            no20 no20Var3 = no20Var;
            boolean z4 = z2;
            ArrayList arrayList = new ArrayList(map.values());
            if (otxVarE == null) {
                k530.j("Null surfaceEdge");
                return null;
            }
            egj.R();
            StringBuilder sb = new StringBuilder("SurfaceProcessorNode Transform (Processor=");
            gr8 gr8Var = (gr8) hysVar.c;
            sb.append(gr8Var);
            sb.append("\n   inputEdge = ");
            sb.append(otxVarE);
            chj.D("SurfaceProcessorNode", sb.toString());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                chj.D("SurfaceProcessorNode", "   outputConfig = " + ((fu2) it.next()));
            }
            hysVar.e = new tu9((byte) 2);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                fu2 fu2Var = (fu2) it2.next();
                tu9 tu9Var = (tu9) hysVar.e;
                Rect rect = fu2Var.d;
                int i = fu2Var.f;
                boolean z5 = fu2Var.g;
                Matrix matrix = new Matrix(otxVarE.b);
                RectF rectF = new RectF(rect);
                Size size = fu2Var.e;
                Iterator it3 = it2;
                matrix.postConcat(io00.a(rectF, io00.h(size), i, z5));
                oo3.x(io00.d(io00.g(io00.f(rect), i), false, size));
                HashMap map2 = map;
                Rect rect2 = new Rect(0, 0, size.getWidth(), size.getHeight());
                ov9 ov9VarB = otxVarE.g.b();
                ov9VarB.b = size;
                tu9Var.put(fu2Var, new otx(fu2Var.b, fu2Var.c, ov9VarB.c(), matrix, false, rect2, otxVarE.i - i, -1, otxVarE.e != z5));
                it2 = it3;
                map = map2;
            }
            HashMap map3 = map;
            gr8Var.b(otxVarE.c((k34) hysVar.d, true));
            for (Map.Entry entry : ((tu9) hysVar.e).entrySet()) {
                hysVar.h(otxVarE, entry);
                otx otxVar = (otx) entry.getValue();
                vtx vtxVar = new vtx(hysVar, otxVarE, entry, (byte) 0);
                otxVar.getClass();
                egj.R();
                otxVar.a();
                otxVar.m.add(vtxVar);
            }
            otxVarE.o.add(new wtx((tu9) hysVar.e, (byte) 0));
            tu9 tu9Var2 = (tu9) hysVar.e;
            HashMap map4 = new HashMap();
            for (Map.Entry entry2 : map3.entrySet()) {
                map4.put((iq10) entry2.getKey(), (otx) tu9Var2.get(entry2.getValue()));
            }
            no20Var3.w(map4, no20Var3.t(otxVarE, z4));
            Object[] objArr = {this.A.c()};
            ArrayList arrayList2 = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList2.add(obj);
            return Collections.unmodifiableList(arrayList2);
        }
        otx otxVarE2 = E(str, str2, mq10Var, ev2Var, ev2Var2);
        Matrix matrix2 = this.l;
        k34 k34VarI = i();
        Objects.requireNonNull(k34VarI);
        boolean zN = k34VarI.n();
        Size size2 = ev2Var2.a;
        Rect rect3 = this.k;
        if (rect3 != null) {
            z = false;
        } else {
            z = false;
            rect3 = new Rect(0, 0, size2.getWidth(), size2.getHeight());
        }
        k34 k34VarI2 = i();
        Objects.requireNonNull(k34VarI2);
        int iH = h(k34VarI2, z);
        k34 k34VarI3 = i();
        Objects.requireNonNull(k34VarI3);
        otx otxVar2 = new otx(3, 34, ev2Var2, matrix2, zN, rect3, iH, -1, m(k34VarI3));
        this.x = otxVar2;
        Objects.requireNonNull(i());
        this.z = otxVar2;
        aqv aqvVarF = F(this.x, mq10Var, ev2Var2);
        this.B = aqvVarF;
        bqv bqvVar = this.C;
        if (bqvVar != null) {
            bqvVar.b();
        }
        bqv bqvVar2 = new bqv(new gcx(this, str, str2, mq10Var, ev2Var, ev2Var2));
        this.C = bqvVar2;
        aqvVarF.f = bqvVar2;
        otx otxVar3 = this.z;
        this.v = new zt9(c(), i(), new su9(cx9Var, this.s, this.t));
        boolean z6 = this.k != null;
        int iX2 = ((dcg) this.h).x();
        no20Var.getClass();
        HashMap map5 = new HashMap();
        for (iq10 iq10Var2 : no20Var.b) {
            fu2 fu2VarQ2 = no20Var.q(iq10Var2, no20Var.l, no20Var.g, otxVarE2, iX2, z6);
            j8t j8tVar2 = no20Var.m;
            Objects.requireNonNull(j8tVar2);
            k34 k34Var2 = no20Var.h;
            Objects.requireNonNull(k34Var2);
            otx otxVar4 = otxVar3;
            fu2 fu2VarQ3 = no20Var.q(iq10Var2, j8tVar2, k34Var2, otxVar4, iX2, z6);
            int iP2 = no20Var.g.a().p(((dcg) iq10Var2.h).x());
            mo20 mo20Var2 = (mo20) no20Var.d.get(iq10Var2);
            Objects.requireNonNull(mo20Var2);
            mo20Var2.d.c = iP2;
            map5.put(iq10Var2, new us2(fu2VarQ2, fu2VarQ3));
            otxVar3 = otxVar4;
        }
        otx otxVar5 = otxVar3;
        zt9 zt9Var = this.v;
        ArrayList arrayList3 = new ArrayList(map5.values());
        vs2 vs2Var = new vs2(otxVarE2, otxVar5, arrayList3);
        zt9Var.getClass();
        egj.R();
        StringBuilder sb2 = new StringBuilder("DualSurfaceProcessorNode Transform Processor = ");
        utx utxVar = (utx) zt9Var.c;
        sb2.append(utxVar);
        sb2.append("\n   primary input = ");
        sb2.append(otxVarE2);
        sb2.append("\n   secondary input = ");
        sb2.append(otxVar5);
        chj.D("DualSurfaceProcessorNode", sb2.toString());
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            chj.D("SurfaceProcessorNode", "   outputConfig = " + ((us2) it4.next()));
        }
        zt9Var.g = vs2Var;
        zt9Var.f = new tu9((byte) 0);
        vs2 vs2Var2 = (vs2) zt9Var.g;
        otx otxVar6 = vs2Var2.a;
        otx otxVar7 = vs2Var2.b;
        Iterator it5 = vs2Var2.c.iterator();
        while (it5.hasNext()) {
            us2 us2Var = (us2) it5.next();
            tu9 tu9Var3 = (tu9) zt9Var.f;
            fu2 fu2Var2 = us2Var.a;
            Rect rect4 = fu2Var2.d;
            int i2 = fu2Var2.f;
            boolean z7 = fu2Var2.g;
            Iterator it6 = it5;
            HashMap map6 = map5;
            Matrix matrix3 = new Matrix(otxVar6.b);
            RectF rectF2 = new RectF(rect4);
            Size size3 = fu2Var2.e;
            matrix3.postConcat(io00.a(rectF2, io00.h(size3), i2, z7));
            oo3.x(io00.d(io00.g(io00.f(rect4), i2), false, size3));
            Rect rect5 = new Rect(0, 0, size3.getWidth(), size3.getHeight());
            ov9 ov9VarB2 = otxVar6.g.b();
            ov9VarB2.b = size3;
            tu9Var3.put(us2Var, new otx(fu2Var2.b, fu2Var2.c, ov9VarB2.c(), matrix3, false, rect5, otxVar6.i - i2, -1, otxVar6.e != z7));
            it5 = it6;
            map5 = map6;
        }
        HashMap map7 = map5;
        utxVar.b(otxVar6.c((k34) zt9Var.d, true));
        utxVar.b(otxVar7.c((k34) zt9Var.e, false));
        k34 k34Var3 = (k34) zt9Var.d;
        k34 k34Var4 = (k34) zt9Var.e;
        for (Map.Entry entry3 : ((tu9) zt9Var.f).entrySet()) {
            zt9 zt9Var2 = zt9Var;
            otx otxVar8 = otxVar6;
            otx otxVar9 = otxVar7;
            zt9Var2.e(k34Var3, k34Var4, otxVar8, otxVar9, entry3);
            otx otxVar10 = (otx) entry3.getValue();
            k34 k34Var5 = k34Var4;
            k34 k34Var6 = k34Var3;
            x83 x83Var = new x83(zt9Var2, k34Var6, k34Var5, otxVar8, otxVar9, entry3, (byte) 1);
            k34Var3 = k34Var6;
            k34Var4 = k34Var5;
            otxVar10.getClass();
            egj.R();
            otxVar10.a();
            otxVar10.m.add(x83Var);
            zt9Var = zt9Var2;
            otxVar6 = otxVar8;
            otxVar7 = otxVar9;
        }
        tu9 tu9Var4 = (tu9) zt9Var.f;
        HashMap map8 = new HashMap();
        for (Map.Entry entry4 : map7.entrySet()) {
            map8.put((iq10) entry4.getKey(), (otx) tu9Var4.get(entry4.getValue()));
        }
        no20Var.w(map8, no20Var.t(otxVarE2, z6));
        Object[] objArr2 = {this.A.c(), this.B.c()};
        ArrayList arrayList4 = new ArrayList(2);
        for (int i3 = 0; i3 < 2; i3++) {
            Object obj2 = objArr2[i3];
            Objects.requireNonNull(obj2);
            arrayList4.add(obj2);
        }
        return Collections.unmodifiableList(arrayList4);
    }

    public final otx E(String str, String str2, mq10 mq10Var, ev2 ev2Var, ev2 ev2Var2) {
        Matrix matrix = this.l;
        k34 k34VarC = c();
        Objects.requireNonNull(k34VarC);
        boolean zN = k34VarC.n();
        Size size = ev2Var.a;
        Rect rect = this.k;
        if (rect == null) {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        k34 k34VarC2 = c();
        Objects.requireNonNull(k34VarC2);
        int iH = h(k34VarC2, false);
        k34 k34VarC3 = c();
        Objects.requireNonNull(k34VarC3);
        otx otxVar = new otx(3, 34, ev2Var, matrix, zN, rect, iH, -1, m(k34VarC3));
        this.w = otxVar;
        Objects.requireNonNull(c());
        this.y = otxVar;
        aqv aqvVarF = F(this.w, mq10Var, ev2Var);
        this.A = aqvVarF;
        bqv bqvVar = this.C;
        if (bqvVar != null) {
            bqvVar.b();
        }
        bqv bqvVar2 = new bqv(new gcx(this, str, str2, mq10Var, ev2Var, ev2Var2));
        this.C = bqvVar2;
        aqvVarF.f = bqvVar2;
        return this.y;
    }

    public final aqv F(otx otxVar, mq10 mq10Var, ev2 ev2Var) {
        aqv aqvVarD = aqv.d(mq10Var, ev2Var.a);
        vz3 vz3Var = aqvVarD.b;
        no20 no20Var = this.r;
        Iterator it = no20Var.b.iterator();
        int i = -1;
        while (it.hasNext()) {
            int i2 = ((gqv) ((iq10) it.next()).h.g(mq10.W0)).g.c;
            List list = gqv.j;
            if (list.indexOf(Integer.valueOf(i)) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
        }
        if (i != -1) {
            vz3Var.a = i;
        }
        Size size = ev2Var.a;
        Iterator it2 = no20Var.b.iterator();
        while (it2.hasNext()) {
            gqv gqvVarC = aqv.d(((iq10) it2.next()).h, size).c();
            y74 y74Var = gqvVarC.g;
            vz3Var.a(y74Var.e);
            List<p14> list2 = gqvVarC.e;
            ArrayList arrayList = aqvVarD.e;
            for (p14 p14Var : list2) {
                vz3Var.b(p14Var);
                if (!arrayList.contains(p14Var)) {
                    arrayList.add(p14Var);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback : gqvVarC.d) {
                ArrayList arrayList2 = aqvVarD.d;
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraDevice.StateCallback stateCallback2 : gqvVarC.c) {
                ArrayList arrayList3 = aqvVarD.c;
                if (!arrayList3.contains(stateCallback2)) {
                    arrayList3.add(stateCallback2);
                }
            }
            vz3Var.c(y74Var.b);
        }
        otxVar.getClass();
        egj.R();
        otxVar.a();
        oo3.D("Consumer can only be linked once.", !otxVar.j);
        otxVar.j = true;
        aqvVarD.b(otxVar.l, ev2Var.c, -1);
        vz3Var.b(no20Var.i);
        lq5 lq5Var = ev2Var.f;
        if (lq5Var != null) {
            vz3Var.c(lq5Var);
        }
        aqvVarD.h = ev2Var.d;
        a(aqvVarD, ev2Var);
        return aqvVarD;
    }

    @Override // defpackage.iq10
    public final mq10 f(boolean z, pq10 pq10Var) {
        icx icxVar = this.q;
        lq5 lq5VarA = pq10Var.a(icxVar.S(), 1);
        if (z) {
            lq5VarA = lq5.O(lq5VarA, icxVar.b);
        }
        if (lq5VarA == null) {
            return null;
        }
        return ((o54) l(lq5VarA)).N();
    }

    @Override // defpackage.iq10
    public final Set j(i34 i34Var) {
        HashSet hashSet = this.r.b;
        HashSet hashSet2 = null;
        if (hashSet.isEmpty()) {
            return null;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Set setJ = ((iq10) it.next()).j(i34Var);
            if (setJ != null) {
                if (hashSet2 == null) {
                    hashSet2 = new HashSet(setJ);
                } else {
                    hashSet2.retainAll(setJ);
                }
            }
        }
        return hashSet2;
    }

    @Override // defpackage.iq10
    public final HashSet k() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // defpackage.iq10
    public final lq10 l(lq5 lq5Var) {
        return new o54(zgl.k(lq5Var));
    }

    @Override // defpackage.iq10
    public final void r() {
        no20 no20Var = this.r;
        for (iq10 iq10Var : no20Var.b) {
            mo20 mo20Var = (mo20) no20Var.d.get(iq10Var);
            Objects.requireNonNull(mo20Var);
            iq10Var.b(mo20Var, null, null, iq10Var.f(true, no20Var.f));
        }
    }

    @Override // defpackage.iq10
    public final void s() {
        Iterator it = this.r.b.iterator();
        while (it.hasNext()) {
            ((iq10) it.next()).s();
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:91:0x0216  */
    /* JADX WARN: Code duplicated, block: B:94:0x021d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    @Override // defpackage.iq10
    public final mq10 t(i34 i34Var, lq10 lq10Var) {
        mq10 mq10Var;
        mq10 mq10Var2;
        Object cx9Var;
        boolean zEquals;
        ?? r5;
        ?? r4;
        List arrayList;
        i8t i8tVar;
        zgl zglVarR = lq10Var.r();
        no20 no20Var = this.r;
        HashSet hashSet = no20Var.j;
        j8t j8tVar = no20Var.l;
        i34 i34Var2 = j8tVar.f;
        List listJ = i34Var2.j(34);
        HashSet hashSet2 = j8tVar.d;
        Iterator it = hashSet2.iterator();
        while (true) {
            mq10Var = null;
            if (!it.hasNext()) {
                break;
            }
            mq10 mq10Var3 = (mq10) it.next();
            if (!((Boolean) mq10Var3.b(mq10.f1, Boolean.FALSE)).booleanValue() && (mq10Var3 instanceof dcg) && (i8tVar = (i8t) ((dcg) mq10Var3).b(dcg.J0, null)) != null && i8tVar.c == 1) {
                ArrayList arrayList2 = new ArrayList(listJ);
                arrayList2.addAll(i34Var2.g(34));
                listJ = arrayList2;
                break;
            }
        }
        List list = (List) zglVarR.b(dcg.I0, null);
        if (list != null) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    arrayList = new ArrayList();
                    break;
                }
                Pair pair = (Pair) it2.next();
                if (((Integer) pair.first).equals(34)) {
                    arrayList = Arrays.asList((Size[]) pair.second);
                    break;
                }
            }
            listJ = arrayList;
        }
        Rational rational = j8tVar.c;
        ArrayList arrayList3 = new ArrayList();
        HashSet hashSet3 = new HashSet();
        Iterator it3 = hashSet2.iterator();
        while (it3.hasNext()) {
            hashSet3.addAll(j8tVar.c((mq10) it3.next()));
        }
        Iterator it4 = hashSet3.iterator();
        while (it4.hasNext()) {
            if (!p62.a(rational, (Size) it4.next())) {
                arrayList3.addAll(j8tVar.g(j8tVar.b, listJ, false));
                break;
            }
        }
        int size = arrayList3.size();
        if (!hashSet2.isEmpty()) {
            Iterator it5 = hashSet2.iterator();
            loop9: while (true) {
                if (!it5.hasNext()) {
                    mq10Var2 = mq10Var;
                    size = 0;
                    break;
                }
                Iterator it6 = j8tVar.c((mq10) it5.next()).iterator();
                boolean z = false;
                boolean z2 = false;
                while (it6.hasNext()) {
                    mq10Var2 = mq10Var;
                    boolean zA = p62.a(rational, (Size) it6.next());
                    if (zA) {
                        z = true;
                    }
                    if (z2 && zA) {
                        break loop9;
                    }
                    if (!zA) {
                        z2 = true;
                    }
                    mq10Var = mq10Var2;
                }
                mq10Var2 = mq10Var;
                if (!z) {
                    break;
                }
                mq10Var = mq10Var2;
            }
        } else {
            mq10Var2 = null;
        }
        arrayList3.addAll(size, j8tVar.g(rational, listJ, false));
        arrayList3.addAll(j8tVar.f(listJ, false));
        if (arrayList3.isEmpty()) {
            chj.c0("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList3.addAll(j8tVar.f(listJ, true));
        }
        chj.D("ResolutionsMerger", "Parent resolutions: " + arrayList3);
        zglVarR.n(dcg.K0, arrayList3);
        er2 er2Var = mq10.a1;
        Iterator it7 = hashSet.iterator();
        int iMax = 0;
        while (it7.hasNext()) {
            iMax = Math.max(iMax, ((Integer) ((mq10) it7.next()).b(mq10.a1, 0)).intValue());
        }
        zglVarR.n(er2Var, Integer.valueOf(iMax));
        ArrayList arrayList4 = new ArrayList();
        Iterator it8 = hashSet.iterator();
        while (it8.hasNext()) {
            cx9 cx9Var2 = (cx9) ((mq10) it8.next()).b(tbg.A0, cx9.c);
            cx9Var2.getClass();
            arrayList4.add(cx9Var2);
        }
        if (!arrayList4.isEmpty()) {
            cx9 cx9Var3 = (cx9) arrayList4.get(0);
            Integer numValueOf = Integer.valueOf(cx9Var3.a);
            int i = 1;
            ?? ValueOf = Integer.valueOf(cx9Var3.b);
            ?? r6 = numValueOf;
            while (true) {
                if (i >= arrayList4.size()) {
                    cx9Var = new cx9(r6.intValue(), ValueOf.intValue());
                    break;
                }
                cx9 cx9Var4 = (cx9) arrayList4.get(i);
                Integer numValueOf2 = Integer.valueOf(cx9Var4.a);
                if (r6.equals(0)) {
                    r5 = numValueOf2;
                } else {
                    r5 = r6;
                    if (!numValueOf2.equals(0)) {
                        if (r6.equals(2) && !numValueOf2.equals(1)) {
                            r5 = numValueOf2;
                        } else if (numValueOf2.equals(2)) {
                            boolean zEquals2 = r6.equals(1);
                            r5 = r6;
                            if (zEquals2) {
                                zEquals = r6.equals(numValueOf2);
                                r5 = r6;
                                if (!zEquals) {
                                    r5 = mq10Var2;
                                }
                            }
                        } else {
                            zEquals = r6.equals(numValueOf2);
                            r5 = r6;
                            if (!zEquals) {
                                r5 = mq10Var2;
                            }
                        }
                    }
                }
                Integer numValueOf3 = Integer.valueOf(cx9Var4.b);
                if (ValueOf.equals(0)) {
                    r4 = numValueOf3;
                } else {
                    r4 = ValueOf;
                    if (!numValueOf3.equals(0)) {
                        boolean zEquals3 = ValueOf.equals(numValueOf3);
                        r4 = ValueOf;
                        if (!zEquals3) {
                            r4 = mq10Var2;
                        }
                    }
                }
                if (r5 == 0 || r4 == 0) {
                    cx9Var = mq10Var2;
                    break;
                }
                i++;
                ValueOf = r4;
                r6 = r5;
            }
        } else {
            cx9Var = mq10Var2;
            break;
        }
        if (cx9Var == null) {
            k530.l("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
            return mq10Var2;
        }
        zglVarR.n(tbg.A0, cx9Var);
        er2 er2Var2 = mq10.c1;
        Range rangeExtend = ev2.h;
        Iterator it9 = hashSet.iterator();
        while (it9.hasNext()) {
            Range range = (Range) ((mq10) it9.next()).b(mq10.c1, rangeExtend);
            Objects.requireNonNull(range);
            if (ev2.h.equals(rangeExtend)) {
                rangeExtend = range;
            } else {
                try {
                    rangeExtend = rangeExtend.intersect(range);
                } catch (IllegalArgumentException unused) {
                    chj.D("VirtualCameraAdapter", "No intersected frame rate can be found from the target frame rate settings of the UseCases! Resolved: " + rangeExtend + " <<>> " + range);
                    rangeExtend = rangeExtend.extend(range);
                }
            }
        }
        zglVarR.n(er2Var2, rangeExtend);
        Iterator it10 = no20Var.b.iterator();
        while (it10.hasNext()) {
            mq10 mq10Var4 = (mq10) no20Var.k.get((iq10) it10.next());
            Objects.requireNonNull(mq10Var4);
            er2 er2Var3 = mq10.j1;
            if (((Integer) mq10Var4.b(er2Var3, 0)).intValue() != 0) {
                Integer num = (Integer) mq10Var4.b(er2Var3, 0);
                num.intValue();
                zglVarR.n(er2Var3, num);
            }
            if (mq10Var4.C() != 0) {
                zglVarR.n(mq10.h1, Integer.valueOf(mq10Var4.C()));
            }
        }
        return lq10Var.N();
    }

    @Override // defpackage.iq10
    public final void u() {
        this.a = true;
        Iterator it = this.r.b.iterator();
        while (it.hasNext()) {
            ((iq10) it.next()).u();
        }
    }

    @Override // defpackage.iq10
    public final void v() {
        this.a = false;
        Iterator it = this.r.b.iterator();
        while (it.hasNext()) {
            ((iq10) it.next()).v();
        }
    }

    @Override // defpackage.iq10
    public final ev2 w(lq5 lq5Var) {
        this.A.a(lq5Var);
        Object[] objArr = {this.A.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        B(Collections.unmodifiableList(arrayList));
        ov9 ov9VarB = this.i.b();
        ov9VarB.h = lq5Var;
        return ov9VarB.c();
    }

    @Override // defpackage.iq10
    public final ev2 x(ev2 ev2Var, ev2 ev2Var2) {
        chj.D("StreamSharing", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + ev2Var + ", secondaryStreamSpec " + ev2Var2);
        B(D(e(), i() == null ? null : i().g().c(), this.h, ev2Var, ev2Var2));
        o();
        return ev2Var;
    }

    @Override // defpackage.iq10
    public final void y() {
        C();
        no20 no20Var = this.r;
        for (iq10 iq10Var : no20Var.b) {
            mo20 mo20Var = (mo20) no20Var.d.get(iq10Var);
            Objects.requireNonNull(mo20Var);
            iq10Var.A(mo20Var);
        }
    }
}
