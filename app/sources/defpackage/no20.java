package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class no20 implements gq10 {
    public final HashSet b;
    public final pq10 f;
    public final k34 g;
    public final k34 h;
    public final HashSet j;
    public final HashMap k;
    public final j8t l;
    public final j8t m;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final g84 i = new g84(this);

    public no20(k34 k34Var, k34 k34Var2, HashSet hashSet, pq10 pq10Var, s3x s3xVar) {
        this.g = k34Var;
        this.h = k34Var2;
        this.f = pq10Var;
        this.b = hashSet;
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            iq10 iq10Var = (iq10) it.next();
            map.put(iq10Var, iq10Var.n(k34Var.g(), null, iq10Var.f(true, pq10Var)));
        }
        this.k = map;
        HashSet hashSet2 = new HashSet(map.values());
        this.j = hashSet2;
        this.l = new j8t(k34Var, hashSet2);
        if (this.h != null) {
            this.m = new j8t(this.h, hashSet2);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            iq10 iq10Var2 = (iq10) it2.next();
            this.e.put(iq10Var2, Boolean.FALSE);
            this.d.put(iq10Var2, new mo20(k34Var, this, s3xVar));
        }
    }

    public static void r(otx otxVar, bt8 bt8Var, gqv gqvVar) {
        otxVar.d();
        try {
            egj.R();
            otxVar.a();
            ntx ntxVar = otxVar.l;
            ntxVar.g(bt8Var, new jtx(ntxVar, (byte) 1));
        } catch (DeferrableSurface$SurfaceClosedException unused) {
            cqv cqvVar = gqvVar.f;
            if (cqvVar != null) {
                cqvVar.a(gqvVar, dqv.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    public static bt8 s(iq10 iq10Var) {
        List listB = iq10Var instanceof dbg ? iq10Var.o.b() : Collections.unmodifiableList(iq10Var.o.g.a);
        oo3.D(null, listB.size() <= 1);
        if (listB.size() == 1) {
            return (bt8) listB.get(0);
        }
        return null;
    }

    @Override // defpackage.gq10
    public final void c(iq10 iq10Var) {
        bt8 bt8VarS;
        egj.R();
        otx otxVarU = u(iq10Var);
        if (v(iq10Var) && (bt8VarS = s(iq10Var)) != null) {
            r(otxVarU, bt8VarS, iq10Var.o);
        }
    }

    @Override // defpackage.gq10
    public final void i(iq10 iq10Var) {
        egj.R();
        if (v(iq10Var)) {
            return;
        }
        this.e.put(iq10Var, Boolean.TRUE);
        bt8 bt8VarS = s(iq10Var);
        if (bt8VarS != null) {
            r(u(iq10Var), bt8VarS, iq10Var.o);
        }
    }

    @Override // defpackage.gq10
    public final void j(iq10 iq10Var) {
        egj.R();
        if (v(iq10Var)) {
            otx otxVarU = u(iq10Var);
            bt8 bt8VarS = s(iq10Var);
            if (bt8VarS != null) {
                r(otxVarU, bt8VarS, iq10Var.o);
                return;
            }
            egj.R();
            otxVarU.a();
            otxVarU.l.a();
        }
    }

    @Override // defpackage.gq10
    public final void p(iq10 iq10Var) {
        egj.R();
        if (v(iq10Var)) {
            this.e.put(iq10Var, Boolean.FALSE);
            otx otxVarU = u(iq10Var);
            egj.R();
            otxVarU.a();
            otxVarU.l.a();
        }
    }

    public final fu2 q(iq10 iq10Var, j8t j8tVar, k34 k34Var, otx otxVar, int i, boolean z) {
        int i2;
        int iP = k34Var.a().p(i);
        boolean zE = io00.e(otxVar.b);
        mq10 mq10Var = (mq10) this.k.get(iq10Var);
        Objects.requireNonNull(mq10Var);
        q0r q0rVarB = j8tVar.b(mq10Var, otxVar.d, io00.b(otxVar.b), z);
        Rect rect = q0rVarB.a;
        Size size = q0rVarB.b;
        int i3 = io00.i((otxVar.i + k34Var.a().p(((dcg) iq10Var.h).x())) - iP);
        boolean zM = iq10Var.m(k34Var) ^ zE;
        if (iq10Var instanceof h4r) {
            i2 = 1;
        } else {
            i2 = iq10Var instanceof dbg ? 4 : 2;
        }
        return new fu2(UUID.randomUUID(), i2, iq10Var instanceof dbg ? 256 : 34, rect, io00.g(size, i3), i3, zM);
    }

    public final HashMap t(otx otxVar, boolean z) {
        HashMap map = new HashMap();
        for (iq10 iq10Var : this.b) {
            mq10 mq10Var = (mq10) this.k.get(iq10Var);
            Objects.requireNonNull(mq10Var);
            Size size = this.l.b(mq10Var, otxVar.d, io00.b(otxVar.b), z).c;
            map.put(iq10Var, size);
            chj.D("VirtualCameraAdapter", "Selected child size: " + size + ", useCase: " + iq10Var);
        }
        return map;
    }

    public final otx u(iq10 iq10Var) {
        otx otxVar = (otx) this.c.get(iq10Var);
        Objects.requireNonNull(otxVar);
        return otxVar;
    }

    public final boolean v(iq10 iq10Var) {
        Boolean bool = (Boolean) this.e.get(iq10Var);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public final void w(HashMap map, HashMap map2) {
        HashMap map3 = this.c;
        map3.clear();
        map3.putAll(map);
        for (Map.Entry entry : map3.entrySet()) {
            iq10 iq10Var = (iq10) entry.getKey();
            otx otxVar = (otx) entry.getValue();
            iq10Var.z(otxVar.d);
            iq10Var.l = new Matrix(otxVar.b);
            ov9 ov9VarB = otxVar.g.b();
            Size size = (Size) map2.get(iq10Var);
            if (size != null) {
                ov9VarB.c = size;
            }
            iq10Var.i = iq10Var.x(ov9VarB.c(), null);
            iq10Var.q();
        }
    }
}
