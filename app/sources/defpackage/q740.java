package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.measurement.internal.zzon;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q740 extends ro1 {
    public final ln60 a;
    public final uq60 b;

    public q740(ln60 ln60Var) {
        cn1.x(ln60Var);
        this.a = ln60Var;
        uq60 uq60Var = ln60Var.q;
        ln60.d(uq60Var);
        this.b = uq60Var;
    }

    @Override // defpackage.ut60
    public final long d() {
        qy60 qy60Var = this.a.m;
        ln60.c(qy60Var);
        return qy60Var.M1();
    }

    @Override // defpackage.ut60
    public final String e() {
        cu60 cu60Var = ((ln60) this.b.c).p;
        ln60.d(cu60Var);
        du60 du60Var = cu60Var.e;
        if (du60Var != null) {
            return du60Var.a;
        }
        return null;
    }

    @Override // defpackage.ut60
    public final String f() {
        return (String) this.b.i.get();
    }

    @Override // defpackage.ut60
    public final void g(String str, String str2, Bundle bundle) {
        uq60 uq60Var = this.a.q;
        ln60.d(uq60Var);
        uq60Var.h2(str, str2, bundle);
    }

    @Override // defpackage.ut60
    public final String h() {
        cu60 cu60Var = ((ln60) this.b.c).p;
        ln60.d(cu60Var);
        du60 du60Var = cu60Var.e;
        if (du60Var != null) {
            return du60Var.b;
        }
        return null;
    }

    @Override // defpackage.ut60
    public final void i(String str, String str2, Bundle bundle) {
        uq60 uq60Var = this.b;
        ((ln60) uq60Var.c).o.getClass();
        uq60Var.i2(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    @Override // defpackage.ut60
    public final String j() {
        return (String) this.b.i.get();
    }

    @Override // defpackage.ut60
    public final void j0(Bundle bundle) {
        uq60 uq60Var = this.b;
        ((ln60) uq60Var.c).o.getClass();
        uq60Var.w2(bundle, System.currentTimeMillis());
    }

    @Override // defpackage.ut60
    public final Map k(String str, String str2, boolean z) {
        uq60 uq60Var = this.b;
        if (uq60Var.m().f2()) {
            uq60Var.j().h.b("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (sju.k()) {
            uq60Var.j().h.b("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        dn60 dn60Var = ((ln60) uq60Var.c).k;
        ln60.e(dn60Var);
        dn60Var.Y1(atomicReference, 5000L, "get user properties", new jp60(uq60Var, atomicReference, str, str2, z, (byte) 1));
        List<zzon> list = (List) atomicReference.get();
        if (list == null) {
            uq60Var.j().h.a(Boolean.valueOf(z), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.EMPTY_MAP;
        }
        j52 j52Var = new j52(list.size());
        for (zzon zzonVar : list) {
            Object objB = zzonVar.b();
            if (objB != null) {
                j52Var.put(zzonVar.c, objB);
            }
        }
        return j52Var;
    }

    @Override // defpackage.ut60
    public final int l(String str) {
        cn1.u(str);
        return 25;
    }

    @Override // defpackage.ut60
    public final List m(String str, String str2) {
        uq60 uq60Var = this.b;
        if (uq60Var.m().f2()) {
            uq60Var.j().h.b("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (sju.k()) {
            uq60Var.j().h.b("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        dn60 dn60Var = ((ln60) uq60Var.c).k;
        ln60.e(dn60Var);
        dn60Var.Y1(atomicReference, 5000L, "get conditional user properties", new hb4(uq60Var, atomicReference, str, str2, HttpConstants.CR));
        List list = (List) atomicReference.get();
        if (list != null) {
            return qy60.Q2(list);
        }
        uq60Var.j().h.a(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // defpackage.ut60
    public final void t(String str) {
        ln60 ln60Var = this.a;
        r740 r740VarL = ln60Var.l();
        ln60Var.o.getClass();
        r740VarL.d2(SystemClock.elapsedRealtime(), str);
    }

    @Override // defpackage.ut60
    public final void z(String str) {
        ln60 ln60Var = this.a;
        r740 r740VarL = ln60Var.l();
        ln60Var.o.getClass();
        r740VarL.Z1(SystemClock.elapsedRealtime(), str);
    }
}
