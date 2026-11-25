package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.f;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qaj {
    public final w9j a;
    public final ycd b;
    public final g0r c;
    public final tbj d;
    public final y4d e;
    public final qvu f;
    public final it9 g;
    public final Context h;
    public final ofy i;
    public final tuc j;
    public final lj4 k;
    public final io6 l;
    public final zez m;
    public final c3f n;
    public final xme o;
    public rbj p;
    public boolean q;
    public boolean r;
    public final nbj s;
    public mj6 t;
    public final laj u;

    public qaj(w9j w9jVar, ycd ycdVar, g0r g0rVar, tbj tbjVar, y4d y4dVar, qvu qvuVar, it9 it9Var, Context context, ofy ofyVar, tuc tucVar, lj4 lj4Var, io6 io6Var, zez zezVar, c3f c3fVar) {
        w9jVar.getClass();
        ycdVar.getClass();
        g0rVar.getClass();
        tbjVar.getClass();
        y4dVar.getClass();
        qvuVar.getClass();
        it9Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        c3fVar.getClass();
        this.a = w9jVar;
        this.b = ycdVar;
        this.c = g0rVar;
        this.d = tbjVar;
        this.e = y4dVar;
        this.f = qvuVar;
        this.g = it9Var;
        this.h = context;
        this.i = ofyVar;
        this.j = tucVar;
        this.k = lj4Var;
        this.l = io6Var;
        this.m = zezVar;
        this.n = c3fVar;
        this.o = new xme((byte) 12);
        this.s = new nbj(this);
        this.t = b();
        this.u = new laj(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(Context context, yk6 yk6Var) {
        jaj jajVar;
        rbj rbjVar;
        Context context2;
        rbj q5eVar;
        boolean z;
        if (yk6Var instanceof jaj) {
            jajVar = (jaj) yk6Var;
            int i = jajVar.l;
            if ((i & Level.ALL_INT) != 0) {
                jajVar.l = i - Level.ALL_INT;
            } else {
                jajVar = new jaj(this, yk6Var);
            }
        } else {
            jajVar = new jaj(this, yk6Var);
        }
        Object obj = jajVar.j;
        Enum r3 = vo6.COROUTINE_SUSPENDED;
        int i2 = jajVar.l;
        g0r g0rVar = this.c;
        ofy ofyVar = this.i;
        if (i2 == 0) {
            hzg.W(obj);
            tfj.b(ofyVar.a(), "LocationProvider", "constructLocationVendors - override vendor: " + this.q + ", use gps only: " + g0rVar.l(), null, 12);
            rbj rbjVar2 = this.p;
            jajVar.h = context;
            jajVar.i = rbjVar2;
            jajVar.l = 1;
            Enum enumD = d(jajVar);
            if (enumD == r3) {
                return r3;
            }
            rbjVar = rbjVar2;
            obj = enumD;
            context2 = context;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rbjVar = jajVar.i;
            Context context3 = jajVar.h;
            hzg.W(obj);
            context2 = context3;
        }
        qbj qbjVar = (qbj) obj;
        boolean zL = g0rVar.l();
        tbj tbjVar = this.d;
        if (rbjVar != null) {
            boolean z2 = this.q;
            tbjVar.getClass();
            if (qbjVar == qbj.GpsBatching) {
                z = rbjVar instanceof d2f;
            } else if (zL && z2) {
                z = rbjVar instanceof q5e;
            } else {
                z = (zL || z2) ? rbjVar instanceof i2f : rbjVar instanceof q5e;
            }
            if (z) {
                return Unit.a;
            }
            tfj.b(ofyVar.a(), "LocationProvider", "constructLocationVendors - Shutting down existing location vendor", null, 12);
            rbjVar.d();
            this.p = null;
        }
        List listJ = iz4.j(this.a, this.u);
        mj6 mj6Var = this.t;
        tbjVar.getClass();
        context2.getClass();
        listJ.getClass();
        xme xmeVar = this.o;
        xmeVar.getClass();
        qvu qvuVar = this.f;
        qvuVar.getClass();
        y4d y4dVar = this.e;
        y4dVar.getClass();
        ofyVar.getClass();
        mj6Var.getClass();
        io6 io6Var = this.l;
        io6Var.getClass();
        int i3 = qbjVar == null ? -1 : sbj.a[qbjVar.ordinal()];
        tuc tucVar = this.j;
        zez zezVar = this.m;
        if (i3 == -1) {
            q5eVar = new q5e(context2, listJ, xmeVar, qvuVar, ofyVar, y4dVar, tucVar, this.k, zezVar);
            tfj.b(ofyVar.a(), "LocationVendorFactoryImpl", "Create FusedLocationVendor for type: " + qbjVar, null, 12);
        } else if (i3 == 1) {
            q5eVar = new d2f(context2, listJ, xmeVar, ofyVar, zezVar, tucVar, mj6Var, io6Var);
            tfj.b(ofyVar.a(), "LocationVendorFactoryImpl", "Create GpsBatchingLocationVendor for type: " + qbjVar, null, 12);
        } else if (i3 != 2) {
            if (i3 != 3) {
                k530.a();
                return null;
            }
            q5eVar = new q5e(context2, listJ, xmeVar, qvuVar, ofyVar, y4dVar, tucVar, this.k, zezVar);
            tfj.b(ofyVar.a(), "LocationVendorFactoryImpl", "Create FusedLocationVendor for type: " + qbjVar, null, 12);
        } else {
            q5eVar = new i2f(context2, listJ, xmeVar, ofyVar, zezVar);
            tfj.b(ofyVar.a(), "LocationVendorFactoryImpl", "Create GpsOnlyLocationVendor for type: " + qbjVar, null, 12);
        }
        this.p = q5eVar;
        String strB = q5eVar.b();
        if (strB == null) {
            strB = "none";
        }
        nbj nbjVar = this.s;
        nbjVar.getClass();
        nbjVar.g = strB;
        return Unit.a;
    }

    public final mj6 b() {
        try {
            ect ectVar = gct.c;
            al6.Z(this.t, null);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
        return al6.J(f.d(ln1.f(), new kaj(this)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (r10 == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.pbj r9, defpackage.yk6 r10) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qaj.c(pbj, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum d(yk6 yk6Var) {
        oaj oajVar;
        if (yk6Var instanceof oaj) {
            oajVar = (oaj) yk6Var;
            int i = oajVar.j;
            if ((i & Level.ALL_INT) != 0) {
                oajVar.j = i - Level.ALL_INT;
            } else {
                oajVar = new oaj(this, yk6Var);
            }
        } else {
            oajVar = new oaj(this, yk6Var);
        }
        Object objA = oajVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = oajVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            oajVar.j = 1;
            objA = this.n.a(oajVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        if (((Boolean) objA).booleanValue()) {
            return qbj.GpsBatching;
        }
        boolean zL = this.c.l();
        boolean z = this.q;
        if (zL) {
            return z ? qbj.Fused : qbj.GpsOnly;
        }
        return z ? qbj.GpsOnly : qbj.Fused;
    }
}
