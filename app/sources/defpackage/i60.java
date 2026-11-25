package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import com.alltrails.alltrails.R;
import com.google.gson.Gson;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i60 implements fn2 {
    public Object b;
    public Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;
    public final Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;

    public i60(mgl mglVar, l8i l8iVar, Context context) {
        l8iVar.getClass();
        context.getClass();
        mgl mglVar2 = new mgl("");
        sm30.z(mglVar2, l8iVar, l3j.J(mglVar, new y89((byte) 9)));
        this.b = mglVar2;
        mgl mglVar3 = new mgl("");
        sm30.z(mglVar3, l8iVar, l3j.J(mglVar, new y89((byte) 12)));
        this.d = mglVar3;
        mgl mglVar4 = new mgl("");
        sm30.z(mglVar4, l8iVar, l3j.J(mglVar, new y89(HttpConstants.CR)));
        this.e = mglVar4;
        mgl mglVar5 = new mgl("");
        sm30.z(mglVar5, l8iVar, l3j.J(mglVar, new y89((byte) 14)));
        this.f = mglVar5;
        mgl mglVar6 = new mgl(y9a.b);
        sm30.z(mglVar6, l8iVar, l3j.J(mglVar, new y89((byte) 15)));
        this.g = mglVar6;
        this.h = l3j.J(mglVar, new c9(context, (byte) 1));
        this.i = l3j.J(mglVar, new y89((byte) 16));
        this.c = l3j.J(mglVar, new y89((byte) 17));
        this.j = l3j.J(mglVar, new y89((byte) 18));
        this.k = l3j.J(mglVar, new y89((byte) 10));
        this.l = l3j.J(mglVar, new y89((byte) 11));
    }

    public static final boolean h(uxs uxsVar, cil cilVar) {
        Object[] objArr = cilVar.b;
        int i = cilVar.d;
        for (int i2 = 0; i2 < i; i2++) {
            txs txsVar = ((ade) ((uxs) objArr[i2])).a;
            if (txsVar instanceof bsp) {
                cil cilVar2 = ((bsp) txsVar).c;
                if (cilVar2.l(uxsVar) || h(uxsVar, cilVar2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void a() {
        this.b = null;
        this.d = null;
        cil cilVar = (cil) this.e;
        cilVar.i();
        ((ohl) this.f).b();
        this.g = cilVar;
        ((cil) this.h).i();
        ((cil) this.i).i();
        this.c = null;
        this.j = null;
        this.k = null;
    }

    @Override // defpackage.fn2
    public n6t b(wwt wwtVar, kbt kbtVar) {
        ofy ofyVar = (ofy) this.i;
        kbtVar.getClass();
        Continuation continuation = null;
        if (!((i2h) this.f).e) {
            tfj.b(ofyVar.a(), "AlltrailsReactiveAuthenticator", "[Reactive Authentication] - Identity service is off, skipping id service authenticator", null, 12);
            return null;
        }
        s9 s9Var = (s9) this.g;
        s9Var.getClass();
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        if (!ws10Var.t()) {
            tfj.b(ofyVar.a(), "AlltrailsReactiveAuthenticator", "[Reactive Authentication] - No logged in user, skipping id service authenticator", null, 12);
            return null;
        }
        if (!((s0o) this.h).isConnected()) {
            tfj.b(ofyVar.a(), "AlltrailsReactiveAuthenticator", "[Reactive Authentication] - No internet connection, cannot refresh", null, 12);
            return null;
        }
        tfj tfjVarA = ofyVar.a();
        String strConcat = "[Reactive Authentication] - ".concat("Problem authenticating with Identity Service, response code: " + kbtVar.e);
        pfj pfjVar = pfj.a;
        tfj.h(tfjVarA, "AlltrailsReactiveAuthenticator", strConcat, null, null, luv.b(pfjVar), 12);
        int i = ((AtomicInteger) this.l).get();
        if (i < 3) {
            m6t m6tVarB = kbtVar.b.b();
            gn1.V(new gw(this, m6tVarB, continuation, (byte) 1));
            return m6tVarB.b();
        }
        tfj.k(ofyVar.a(), "AlltrailsReactiveAuthenticator", "[Reactive Authentication] - ".concat("Failing after " + i + " attempts"), null, null, luv.b(pfjVar), 12);
        return null;
    }

    public qhn c(i43 i43Var, String str) {
        t43 t43Var = (t43) this.j;
        i43Var.getClass();
        if (str != null) {
            return k(str);
        }
        switch (j43.a[i43Var.ordinal()]) {
            case 1:
                return k(t43Var.a);
            case 2:
                return k(t43Var.b);
            case 3:
                return k("mapbox/streets-v10");
            case 4:
                return k("alltrails/cjpbskuvg2f622smu19gk59y7");
            case 5:
                return m("alltrails_offline_base.json");
            case 6:
                return m("osm.json");
            case 7:
                return m("ocm.json");
            case 8:
                return m("topo_render.json");
            case 9:
                return m("worldTopo.json");
            case 10:
                return m("alltrails_legacy.json");
            case 11:
                return m("satellite_legacy.json");
            case 12:
                return m("road_legacy.json");
            case 13:
                return m("world_parks_legacy.json");
            case 14:
                return m("osm_legacy.json");
            case 15:
                return m("ocm_legacy.json");
            case 16:
                return m("topo_legacy.json");
            case 17:
                return m("world_topo_legacy.json");
            case 18:
                return m("ign-plan.json");
            case 19:
                return m("ign-scan25.json");
            case 20:
                return m("os-gb.json");
            default:
                k530.a();
                return null;
        }
    }

    public void d() {
        Set set = (Set) this.b;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                txs txsVar = (txs) it.next();
                it.remove();
                txsVar.i();
            }
            Unit unit = Unit.a;
        } finally {
            Trace.endSection();
        }
    }

    public void e() {
        cil cilVar = (cil) this.e;
        cil cilVar2 = (cil) this.h;
        Set set = (Set) this.b;
        if (set == null) {
            return;
        }
        this.l = null;
        if (cilVar2.d != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                ohl ohlVar = (ohl) this.c;
                int i = cilVar2.d;
                while (true) {
                    i--;
                    if (-1 >= i) {
                        break;
                    }
                    Object obj = cilVar2.b[i];
                    try {
                        if (obj instanceof uxs) {
                            txs txsVar = ((ade) ((uxs) obj)).a;
                            set.remove(txsVar);
                            txsVar.k();
                        }
                        if (obj instanceof sj5) {
                            if (ohlVar == null || !ohlVar.c(obj)) {
                                ((sj5) obj).a();
                            } else {
                                ((sj5) obj).f();
                            }
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        zl5 zl5Var = (zl5) this.d;
                        if (zl5Var != null) {
                            ((am5) zl5Var).k(obj, th);
                        }
                        throw th;
                    }
                }
                Unit unit2 = Unit.a;
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
        if (cilVar.d != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set set2 = (Set) this.b;
                if (set2 != null) {
                    Object[] objArr = cilVar.b;
                    int i2 = cilVar.d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        uxs uxsVar = (uxs) objArr[i3];
                        txs txsVar2 = ((ade) uxsVar).a;
                        set2.remove(txsVar2);
                        try {
                            txsVar2.d();
                            Unit unit3 = Unit.a;
                        } catch (Throwable th3) {
                            zl5 zl5Var2 = (zl5) this.d;
                            if (zl5Var2 != null) {
                                ((am5) zl5Var2).k(uxsVar, th3);
                            }
                            throw th3;
                        }
                    }
                }
                Unit unit4 = Unit.a;
                Trace.endSection();
            } catch (Throwable th4) {
                Trace.endSection();
                throw th4;
            }
        }
    }

    public void f() {
        cil cilVar = (cil) this.i;
        if (cilVar.d != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = cilVar.b;
                int i = cilVar.d;
                for (int i2 = 0; i2 < i; i2++) {
                    ((Function0) objArr[i2]).invoke();
                }
                cilVar.i();
                Unit unit = Unit.a;
            } finally {
                Trace.endSection();
            }
        }
    }

    public void g(uxs uxsVar) {
        cil cilVar = (cil) this.e;
        if (!((ohl) this.f).c(uxsVar)) {
            ohl ohlVar = (ohl) this.l;
            if (ohlVar == null || !ohlVar.c(uxsVar)) {
                ((cil) this.h).c(uxsVar);
                return;
            }
            return;
        }
        ((ohl) this.f).l(uxsVar);
        if (!((cil) this.g).l(uxsVar) && !cilVar.l(uxsVar)) {
            h(uxsVar, cilVar);
        }
        Set set = (Set) this.b;
        if (set == null) {
            return;
        }
        set.add(((ade) uxsVar).a);
    }

    public qgn i(String str) {
        return new dfw(((tuc) this.f).K(), new pe(new lr((Object) str, (Object) this, this.l, (byte) 8), (byte) 16)).s(new pe(new e43(!((String) this.h).equals("en") || ((n030) this.g).k() == vok.Metric, this, str, (byte) 0), (byte) 15), Integer.MAX_VALUE);
    }

    public qgn j(i43 i43Var, String str) {
        t43 t43Var = (t43) this.j;
        if (str != null) {
            return i(str);
        }
        switch (j43.a[i43Var.ordinal()]) {
            case 1:
                return i(t43Var.a);
            case 2:
                return i(t43Var.b);
            case 3:
                return i("mapbox/streets-v10");
            case 4:
                return i("alltrails/cjpbskuvg2f622smu19gk59y7");
            case 5:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/alltrails_offline_base.json");
            case 6:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/osm.json");
            case 7:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/ocm.json");
            case 8:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/topo_download.json");
            case 9:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/worldTopo.json");
            case 10:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/alltrails_legacy.json");
            case 11:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/satellite_legacy.json");
            case 12:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/road_legacy.json");
            case 13:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/world_parks_legacy.json");
            case 14:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/osm_legacy.json");
            case 15:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/ocm_legacy.json");
            case 16:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/topo_legacy.json");
            case 17:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/world_topo_legacy.json");
            case 18:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/ign-plan.json");
            case 19:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/ign-scan25.json");
            case 20:
                return qgn.u("file://android_asset/mapboxBaseLayerStyles/os-gb.json");
            default:
                k530.a();
                return null;
        }
    }

    public qhn k(String str) {
        byte b = 19;
        dfw dfwVar = new dfw(((tuc) this.f).K(), new pe(new uk(this, str), b));
        ddw<String> ddwVarA = ((a7g) ((v2y) this.c).getValue()).a(str, (String) this.l);
        pe peVar = new pe(new f43(this, str), (byte) 20);
        ddwVarA.getClass();
        byte b2 = 0;
        return new qin(new nhn(qgn.k(dfwVar, new bfw(ddwVarA, peVar, b2).m().y(whn.b)), b2), new pe(new w1(this, b), (byte) 21), b2).E((q0b) this.e);
    }

    public String l(String str) {
        Resources resources = (Resources) this.i;
        String string = resources.getString(R.string.mapbox_style_name_key);
        string.getClass();
        String strQ = c.q(str, "name_en", string, false);
        String string2 = resources.getString(R.string.mapbox_style_n_key);
        string2.getClass();
        String strQ2 = c.q(c.q(strQ, "n:en", string2, false), "private", "PRIVATE", true);
        if (((n030) this.g).k() != vok.Metric) {
            return strQ2;
        }
        return new Regex("\\[\"\\*\",\\[\"get\",\"ele\"],3\\.28084]").replace(new Regex("\\[\"\\*\",\\[\"get\",\"ele\"],3\\.281]").replace(new Regex("\\[\"get\",\"l\"]").replace(c.q(c.q(strQ2, "elevation_ft", "elevation_m", false), " ft", " m", false), "[\"/\",[\"round\",[\"*\",[\"get\",\"l\"],16.1]],10]"), "[\"get\",\"ele\"]"), "[\"get\",\"ele\"]");
    }

    public qhn m(String str) {
        return new iin(new d43(this, str, (byte) 0)).E((q0b) this.e);
    }

    public void n(Set set, am5 am5Var) {
        a();
        this.b = set;
        this.d = am5Var;
    }

    public void o(k040 k040Var) {
        k040Var.i = this;
        synchronized (((HashSet) this.b)) {
            ((HashSet) this.b).add(k040Var);
        }
        k040Var.h = Integer.valueOf(((AtomicInteger) this.l).incrementAndGet());
        k040Var.d("add-to-queue");
        p();
        ((PriorityBlockingQueue) this.d).add(k040Var);
    }

    public void p() {
        synchronized (((ArrayList) this.j)) {
            try {
                Iterator it = ((ArrayList) this.j).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q() {
        f040 f040Var = (f040) this.i;
        if (f040Var != null) {
            f040Var.e = true;
            f040Var.interrupt();
        }
        i040[] i040VarArr = (i040[]) this.h;
        for (int i = 0; i < 4; i++) {
            i040 i040Var = i040VarArr[i];
            if (i040Var != null) {
                i040Var.e = true;
                i040Var.interrupt();
            }
        }
        f040 f040Var2 = new f040((PriorityBlockingQueue) this.d, (PriorityBlockingQueue) this.e, (w040) this.f, (qvy) this.k);
        this.i = f040Var2;
        f040Var2.start();
        for (int i2 = 0; i2 < 4; i2++) {
            i040 i040Var2 = new i040((PriorityBlockingQueue) this.e, (gfz) this.g, (w040) this.f, (qvy) this.k);
            ((i040[]) this.h)[i2] = i040Var2;
            i040Var2.start();
        }
    }

    public i60(w040 w040Var, gfz gfzVar) {
        qvy qvyVar = new qvy(new Handler(Looper.getMainLooper()));
        this.l = new AtomicInteger();
        this.b = new HashSet();
        this.d = new PriorityBlockingQueue();
        this.e = new PriorityBlockingQueue();
        this.c = new ArrayList();
        this.j = new ArrayList();
        this.f = w040Var;
        this.g = gfzVar;
        this.h = new i040[4];
        this.k = qvyVar;
    }

    public i60(wvh wvhVar, wvh wvhVar2, wvh wvhVar3, i2h i2hVar, s9 s9Var, s0o s0oVar, ofy ofyVar) {
        wvhVar.getClass();
        wvhVar2.getClass();
        wvhVar3.getClass();
        i2hVar.getClass();
        s9Var.getClass();
        s0oVar.getClass();
        ofyVar.getClass();
        this.b = wvhVar;
        this.d = wvhVar2;
        this.e = wvhVar3;
        this.f = i2hVar;
        this.g = s9Var;
        this.h = s0oVar;
        this.i = ofyVar;
        final byte b = 0;
        this.c = myh.b(new Function0(this) { // from class: f60
            public final /* synthetic */ i60 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                i60 i60Var = this.c;
                switch (b2) {
                    case 0:
                        return (x92) ((wvh) i60Var.b).get();
                    case 1:
                        return (ghf) ((wvh) i60Var.d).get();
                    default:
                        return (ir1) ((wvh) i60Var.e).get();
                }
            }
        });
        final byte b2 = 1;
        this.j = myh.b(new Function0(this) { // from class: f60
            public final /* synthetic */ i60 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                i60 i60Var = this.c;
                switch (b3) {
                    case 0:
                        return (x92) ((wvh) i60Var.b).get();
                    case 1:
                        return (ghf) ((wvh) i60Var.d).get();
                    default:
                        return (ir1) ((wvh) i60Var.e).get();
                }
            }
        });
        final byte b3 = 2;
        this.k = myh.b(new Function0(this) { // from class: f60
            public final /* synthetic */ i60 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                i60 i60Var = this.c;
                switch (b4) {
                    case 0:
                        return (x92) ((wvh) i60Var.b).get();
                    case 1:
                        return (ghf) ((wvh) i60Var.d).get();
                    default:
                        return (ir1) ((wvh) i60Var.e).get();
                }
            }
        });
        this.l = new AtomicInteger(0);
    }

    public i60(Gson gson, q0b q0bVar, cv5 cv5Var, tuc tucVar, n030 n030Var, String str, Resources resources, wvh wvhVar, t43 t43Var, String str2) {
        gson.getClass();
        resources.getClass();
        wvhVar.getClass();
        t43Var.getClass();
        this.d = gson;
        this.e = q0bVar;
        this.f = tucVar;
        this.g = n030Var;
        this.h = str;
        this.i = resources;
        this.b = wvhVar;
        this.j = t43Var;
        this.k = str2;
        this.l = z7v.a("ESxoFiB5XT8IBlgyDiAfHgQdPlE2PywwMyAvKh8RUiYMFjoVAhl8OVFkJxAlGjQUNUFNFwJ3d30NJVoDAAwZOnQlHwQ4HxghCV8AeA86alkEIhYPIn4QCg8IIBY=");
        this.c = myh.b(new u8(this, (byte) 27));
    }

    public i60() {
        cil cilVar = new cil(new uxs[16]);
        this.e = cilVar;
        ohl ohlVar = kuu.a;
        this.f = new ohl();
        this.g = cilVar;
        this.h = new cil(new Object[16]);
        this.i = new cil(new Function0[16]);
    }

    public i60(kho khoVar, xak xakVar, aqu aquVar, el20 el20Var, wvh wvhVar, jiu jiuVar, r7s r7sVar, g4y g4yVar, xyb xybVar, io6 io6Var, ofy ofyVar) {
        xakVar.getClass();
        aquVar.getClass();
        wvhVar.getClass();
        jiuVar.getClass();
        r7sVar.getClass();
        g4yVar.getClass();
        xybVar.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.d = khoVar;
        this.e = xakVar;
        this.f = aquVar;
        this.g = el20Var;
        this.b = wvhVar;
        this.h = jiuVar;
        this.c = r7sVar;
        this.j = g4yVar;
        this.k = xybVar;
        this.l = io6Var;
        this.i = ofyVar;
    }
}
