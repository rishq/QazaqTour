package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h4r extends iq10 {
    public static final f4r x = new f4r();
    public static final ScheduledExecutorService y = doj.D();
    public g4r q;
    public Executor r;
    public aqv s;
    public ffg t;
    public otx u;
    public cux v;
    public bqv w;

    public final void C() {
        bqv bqvVar = this.w;
        if (bqvVar != null) {
            bqvVar.b();
            this.w = null;
        }
        ffg ffgVar = this.t;
        if (ffgVar != null) {
            ffgVar.a();
            this.t = null;
        }
        otx otxVar = this.u;
        if (otxVar != null) {
            otxVar.b();
            this.u = null;
        }
        cux cuxVar = this.v;
        if (cuxVar != null) {
            synchronized (cuxVar.a) {
                cuxVar.m = null;
                cuxVar.n = null;
            }
        }
        this.v = null;
    }

    public final void D(g4r g4rVar) {
        egj.R();
        if (g4rVar == null) {
            this.q = null;
            this.d = fq10.INACTIVE;
            q();
            return;
        }
        this.q = g4rVar;
        this.r = y;
        ev2 ev2Var = this.i;
        if ((ev2Var != null ? ev2Var.a : null) != null) {
            E((k4r) this.h, ev2Var);
            p();
        }
        o();
    }

    public final void E(k4r k4rVar, ev2 ev2Var) {
        egj.R();
        k34 k34VarC = c();
        Objects.requireNonNull(k34VarC);
        C();
        oo3.D(null, this.u == null);
        Matrix matrix = this.l;
        boolean zN = k34VarC.n();
        Size size = ev2Var.a;
        Rect rect = this.k;
        if (rect == null) {
            rect = size != null ? new Rect(0, 0, size.getWidth(), size.getHeight()) : null;
        }
        Objects.requireNonNull(rect);
        int iH = h(k34VarC, m(k34VarC));
        dcg dcgVar = (dcg) this.h;
        er2 er2Var = dcg.D0;
        otx otxVar = new otx(1, 34, ev2Var, matrix, zN, rect, iH, ((Integer) dcgVar.b(er2Var, -1)).intValue(), k34VarC.n() && m(k34VarC));
        this.u = otxVar;
        vke vkeVar = new vke(this, (byte) 20);
        egj.R();
        otxVar.a();
        otxVar.m.add(vkeVar);
        cux cuxVarC = this.u.c(k34VarC, true);
        this.v = cuxVarC;
        this.t = cuxVarC.k;
        if (this.q != null) {
            k34 k34VarC2 = c();
            otx otxVar2 = this.u;
            if (k34VarC2 != null && otxVar2 != null) {
                egj.b0(new ra6(otxVar2, h(k34VarC2, m(k34VarC2)), ((Integer) ((dcg) this.h).b(er2Var, -1)).intValue()));
            }
            g4r g4rVar = this.q;
            g4rVar.getClass();
            cux cuxVar = this.v;
            cuxVar.getClass();
            this.r.execute(new c9i(g4rVar, cuxVar, (byte) 22));
        }
        aqv aqvVarD = aqv.d(k4rVar, ev2Var.a);
        vz3 vz3Var = aqvVarD.b;
        aqvVarD.h = ev2Var.d;
        a(aqvVarD, ev2Var);
        int iC = k4rVar.C();
        if (iC != 0 && iC != 0) {
            ((zgl) vz3Var.e).n(mq10.h1, Integer.valueOf(iC));
        }
        lq5 lq5Var = ev2Var.f;
        if (lq5Var != null) {
            vz3Var.c(lq5Var);
        }
        if (this.q != null) {
            aqvVarD.b(this.t, ev2Var.c, ((Integer) ((dcg) this.h).b(dcg.E0, -1)).intValue());
        }
        bqv bqvVar = this.w;
        if (bqvVar != null) {
            bqvVar.b();
        }
        bqv bqvVar2 = new bqv(new zag(this, (byte) 2));
        this.w = bqvVar2;
        aqvVarD.f = bqvVar2;
        this.s = aqvVarD;
        Object[] objArr = {aqvVarD.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        B(Collections.unmodifiableList(arrayList));
    }

    @Override // defpackage.iq10
    public final mq10 f(boolean z, pq10 pq10Var) {
        x.getClass();
        k4r k4rVar = f4r.a;
        lq5 lq5VarA = pq10Var.a(k4rVar.S(), 1);
        if (z) {
            lq5VarA = lq5.O(lq5VarA, k4rVar);
        }
        if (lq5VarA == null) {
            return null;
        }
        return new k4r(ebo.i(((c04) l(lq5VarA)).c));
    }

    @Override // defpackage.iq10
    public final HashSet k() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // defpackage.iq10
    public final lq10 l(lq5 lq5Var) {
        return new c04(zgl.k(lq5Var));
    }

    @Override // defpackage.iq10
    public final mq10 t(i34 i34Var, lq10 lq10Var) {
        lq10Var.r().n(tbg.y0, 34);
        return lq10Var.N();
    }

    public final String toString() {
        return "Preview:".concat(g());
    }

    @Override // defpackage.iq10
    public final ev2 w(lq5 lq5Var) {
        this.s.a(lq5Var);
        Object[] objArr = {this.s.c()};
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
        chj.D("Preview", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + ev2Var + ", secondaryStreamSpec " + ev2Var2);
        E((k4r) this.h, ev2Var);
        return ev2Var;
    }

    @Override // defpackage.iq10
    public final void y() {
        C();
    }

    @Override // defpackage.iq10
    public final void z(Rect rect) {
        this.k = rect;
        k34 k34VarC = c();
        otx otxVar = this.u;
        if (k34VarC == null || otxVar == null) {
            return;
        }
        egj.b0(new ra6(otxVar, h(k34VarC, m(k34VarC)), ((Integer) ((dcg) this.h).b(dcg.D0, -1)).intValue()));
    }
}
