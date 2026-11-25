package defpackage;

import android.app.Application;
import android.content.Context;
import ch.qos.logback.classic.Level;
import com.amplitude.android.plugins.AnalyticsConnectorIdentityPlugin;
import com.amplitude.android.plugins.AnalyticsConnectorPlugin;
import com.amplitude.android.plugins.AndroidContextPlugin;
import com.amplitude.android.plugins.AndroidLifecyclePlugin;
import com.amplitude.android.plugins.AndroidNetworkConnectivityCheckerPlugin;
import com.amplitude.core.platform.Plugin;
import com.amplitude.core.platform.plugins.AmplitudeDestination;
import com.amplitude.core.platform.plugins.GetAmpliExtrasPlugin;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class va0 {
    public final jt5 a;
    public final t5x b;
    public final to6 c;
    public final io6 d;
    public final io6 e;
    public final io6 f;
    public final zuy g;
    public dax i;
    public k930 j;
    public final et8 l;
    public final zt9 n;
    public final v2y q;
    public ji t;
    public AndroidContextPlugin u;
    public n640 v;
    public AtomicBoolean w;
    public final v2y h = myh.b(new na0(this, 6));
    public final v2y k = myh.b(new na0(this, 4));
    public final i550 m = new i550((byte) 25);
    public final v2y o = myh.b(new na0(this, 3));
    public final v2y p = myh.b(new na0(this, 5));
    public final e1s r = oo3.r(cn1.b(0, 1000, im3.DROP_OLDEST));
    public final v2y s = myh.b(new xh30((Object) this, (byte) 8));

    public va0(jt5 jt5Var, t5x t5xVar, to6 to6Var, io6 io6Var, io6 io6Var2, io6 io6Var3) {
        this.a = jt5Var;
        this.b = t5xVar;
        this.c = to6Var;
        this.d = io6Var;
        this.e = io6Var2;
        this.f = io6Var3;
        this.n = new zt9(t5xVar);
        byte b = 0;
        this.q = myh.b(new na0(this, b));
        Continuation continuation = null;
        if (StringsKt.T(jt5Var.a) || jt5Var.c <= 0 || jt5Var.d <= 0) {
            k530.l("invalid configuration");
            throw null;
        }
        zuy zuyVar = new zuy();
        zuyVar.d = this;
        this.g = zuyVar;
        this.w = new AtomicBoolean(false);
        this.t = new ji();
        this.u = new AndroidContextPlugin();
        jt5 jt5Var2 = this.a;
        this.v = new n640(jt5Var2.u, jt5Var2.q, jt5Var2.s ? (zys) this.p.getValue() : null, f(), c());
        tb0.a.a(this);
        to6 to6Var2 = this.c;
        io6 io6Var4 = this.d;
        yo6 yo6Var = yo6.LAZY;
        oa0 oa0Var = new oa0(this, this, continuation, b);
        CoroutineContext coroutineContextB = go6.b(to6Var2, io6Var4);
        et8 bwhVar = yo6Var.isLazy() ? new bwh(coroutineContextB, oa0Var) : new et8(coroutineContextB, true, true);
        yo6Var.invoke(oa0Var, bwhVar, bwhVar);
        this.l = bwhVar;
        bwhVar.start();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object a(va0 va0Var, nag nagVar, yk6 yk6Var) {
        pa0 pa0Var;
        oag oagVar;
        if (yk6Var instanceof pa0) {
            pa0Var = (pa0) yk6Var;
            int i = pa0Var.l;
            if ((i & Level.ALL_INT) != 0) {
                pa0Var.l = i - Level.ALL_INT;
            } else {
                pa0Var = new pa0(va0Var, yk6Var);
            }
        } else {
            pa0Var = new pa0(va0Var, yk6Var);
        }
        Object obj = pa0Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pa0Var.l;
        if (i2 == 0) {
            hzg.W(obj);
            if (!va0Var.i()) {
                return Unit.a;
            }
            uc50 uc50Var = new uc50(va0Var);
            pa0Var.h = va0Var;
            pa0Var.i = nagVar;
            pa0Var.l = 1;
            if (uc50Var.j(pa0Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nagVar = pa0Var.i;
            va0Var = pa0Var.h;
            hzg.W(obj);
        }
        if (!va0Var.i()) {
            return Unit.a;
        }
        nagVar.getClass();
        synchronized (oag.b) {
            try {
                LinkedHashMap linkedHashMap = oag.c;
                String str = nagVar.a;
                Object oagVar2 = linkedHashMap.get(str);
                if (oagVar2 == null) {
                    oagVar2 = new oag(nagVar);
                    linkedHashMap.put(str, oagVar2);
                }
                oagVar = (oag) oagVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        va0Var.n.c(oagVar.a);
        if (!va0Var.i()) {
            return Unit.a;
        }
        Continuation continuation = null;
        if (!Intrinsics.f(va0Var.a.p, null)) {
            va0Var.g.d(new AndroidNetworkConnectivityCheckerPlugin());
        }
        AndroidContextPlugin androidContextPlugin = va0Var.u;
        if (androidContextPlugin == null) {
            Intrinsics.l("androidContextPlugin");
            throw null;
        }
        va0Var.g.d(androidContextPlugin);
        va0Var.g.d(new GetAmpliExtrasPlugin());
        ji jiVar = va0Var.t;
        if (jiVar == null) {
            Intrinsics.l("activityLifecycleCallbacks");
            throw null;
        }
        va0Var.g.d(new AndroidLifecyclePlugin(jiVar));
        va0Var.g.d(new AnalyticsConnectorIdentityPlugin());
        va0Var.g.d(new AnalyticsConnectorPlugin());
        va0Var.g.d(new AmplitudeDestination());
        a3j.B(va0Var);
        zuy zuyVar = va0Var.g;
        zuyVar.getClass();
        va0 va0VarK = zuyVar.k();
        zuyVar.l = ln1.f0(va0VarK.c, va0VarK.f, null, new dpu((Object) va0VarK, false, (Object) zuyVar, continuation, (byte) 9), 2);
        return Unit.a;
    }

    public static void h(va0 va0Var, s39 s39Var) {
        LinkedHashMap linkedHashMapB;
        va0Var.getClass();
        z9g z9gVar = new z9g();
        synchronized (s39Var) {
            linkedHashMapB = p45.B((LinkedHashMap) s39Var.d);
        }
        z9gVar.P = linkedHashMapB;
        va0Var.m(z9gVar);
    }

    public static void q(va0 va0Var, d33 d33Var, eya eyaVar, int i) {
        if ((i & 2) != 0) {
            eyaVar = null;
        }
        va0Var.getClass();
        if (eyaVar != null) {
            String str = eyaVar.a;
            if (str != null) {
                d33Var.a = str;
            }
            String str2 = eyaVar.b;
            if (str2 != null) {
                d33Var.b = str2;
            }
            Long l = eyaVar.c;
            if (l != null) {
                d33Var.c = Long.valueOf(l.longValue());
            }
            Long l2 = eyaVar.d;
            if (l2 != null) {
                d33Var.d = Long.valueOf(l2.longValue());
            }
            String str3 = eyaVar.f;
            if (str3 != null) {
                d33Var.f = str3;
            }
            Double d = eyaVar.g;
            if (d != null) {
                d33Var.g = Double.valueOf(d.doubleValue());
            }
            Double d2 = eyaVar.h;
            if (d2 != null) {
                d33Var.h = Double.valueOf(d2.doubleValue());
            }
            String str4 = eyaVar.i;
            if (str4 != null) {
                d33Var.i = str4;
            }
            String str5 = eyaVar.j;
            if (str5 != null) {
                d33Var.j = str5;
            }
            String str6 = eyaVar.k;
            if (str6 != null) {
                d33Var.k = str6;
            }
            String str7 = eyaVar.l;
            if (str7 != null) {
                d33Var.l = str7;
            }
            String str8 = eyaVar.m;
            if (str8 != null) {
                d33Var.m = str8;
            }
            String str9 = eyaVar.n;
            if (str9 != null) {
                d33Var.n = str9;
            }
            String str10 = eyaVar.o;
            if (str10 != null) {
                d33Var.o = str10;
            }
            String str11 = eyaVar.p;
            if (str11 != null) {
                d33Var.p = str11;
            }
            String str12 = eyaVar.q;
            if (str12 != null) {
                d33Var.q = str12;
            }
            String str13 = eyaVar.r;
            if (str13 != null) {
                d33Var.r = str13;
            }
            String str14 = eyaVar.s;
            if (str14 != null) {
                d33Var.s = str14;
            }
            String str15 = eyaVar.t;
            if (str15 != null) {
                d33Var.t = str15;
            }
            String str16 = eyaVar.u;
            if (str16 != null) {
                d33Var.u = str16;
            }
            String str17 = eyaVar.v;
            if (str17 != null) {
                d33Var.v = str17;
            }
            String str18 = eyaVar.w;
            if (str18 != null) {
                d33Var.w = str18;
            }
            String str19 = eyaVar.x;
            if (str19 != null) {
                d33Var.x = str19;
            }
            String str20 = eyaVar.y;
            if (str20 != null) {
                d33Var.y = str20;
            }
            String str21 = eyaVar.z;
            if (str21 != null) {
                d33Var.z = str21;
            }
            String str22 = eyaVar.A;
            if (str22 != null) {
                d33Var.A = str22;
            }
            String str23 = eyaVar.B;
            if (str23 != null) {
                d33Var.B = str23;
            }
            String str24 = eyaVar.C;
            if (str24 != null) {
                d33Var.C = str24;
            }
            opv opvVar = eyaVar.D;
            if (opvVar != null) {
                d33Var.D = opvVar;
            }
            fzq fzqVar = eyaVar.E;
            if (fzqVar != null) {
                d33Var.E = fzqVar;
            }
            Double d3 = eyaVar.F;
            if (d3 != null) {
                d33Var.F = Double.valueOf(d3.doubleValue());
            }
            Double d4 = eyaVar.G;
            if (d4 != null) {
                d33Var.G = Double.valueOf(d4.doubleValue());
            }
            Integer num = eyaVar.H;
            if (num != null) {
                d33Var.H = Integer.valueOf(num.intValue());
            }
            String str25 = eyaVar.I;
            if (str25 != null) {
                d33Var.I = str25;
            }
            String str26 = eyaVar.J;
            if (str26 != null) {
                d33Var.J = str26;
            }
            String str27 = eyaVar.K;
            if (str27 != null) {
                d33Var.K = str27;
            }
            y3e y3eVar = eyaVar.L;
            if (y3eVar != null) {
                d33Var.L = y3eVar;
            }
            String str28 = eyaVar.M;
            if (str28 != null) {
                d33Var.M = str28;
            }
            Long l3 = eyaVar.e;
            if (l3 != null) {
                d33Var.e = Long.valueOf(l3.longValue());
            }
        }
        va0Var.m(d33Var);
    }

    public static void r(va0 va0Var, String str, Map map, int i) {
        if ((i & 2) != 0) {
            map = null;
        }
        va0Var.getClass();
        d33 d33Var = new d33();
        d33Var.N = str;
        d33Var.O = map != null ? new LinkedHashMap(map) : null;
        va0Var.m(d33Var);
    }

    public final Application b() {
        Context context = this.a.b;
        context.getClass();
        return (Application) context;
    }

    public final fc9 c() {
        return (fc9) this.o.getValue();
    }

    public final dax d() {
        dax daxVar = this.i;
        if (daxVar != null) {
            return daxVar;
        }
        Intrinsics.l("identifyInterceptStorage");
        throw null;
    }

    public final k930 e() {
        k930 k930Var = this.j;
        if (k930Var != null) {
            return k930Var;
        }
        Intrinsics.l("identityStorage");
        throw null;
    }

    public final zgj f() {
        return (zgj) this.k.getValue();
    }

    public final dax g() {
        return (dax) this.h.getValue();
    }

    public final boolean i() {
        AtomicBoolean atomicBoolean = this.w;
        if (atomicBoolean != null) {
            return !atomicBoolean.get();
        }
        Intrinsics.l("retired");
        throw null;
    }

    public final void j(long j) {
        vxr vxrVar = new vxr(j);
        Iterator it = l().iterator();
        while (it.hasNext()) {
            o((Plugin) it.next(), vxrVar);
        }
    }

    public final ArrayList k(Class cls) {
        ArrayList arrayList = new ArrayList();
        for (Plugin plugin : l()) {
            if (cls.isInstance(plugin)) {
                plugin.getClass();
                arrayList.add(plugin);
            }
        }
        return arrayList;
    }

    public final ArrayList l() {
        Collection collectionValues = ((Map) this.g.c).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, new ArrayList(((ktk) it.next()).a));
        }
        return arrayList;
    }

    public final void m(d33 d33Var) {
        if (StringsKt.T(d33Var.a())) {
            f().warn("Event has an empty event type, dropping it.");
            return;
        }
        if (d33Var.c == null) {
            d33Var.c = Long.valueOf(System.currentTimeMillis());
        }
        LinkedHashMap linkedHashMap = d33Var.O;
        d33Var.O = linkedHashMap != null ? p45.B(linkedHashMap) : null;
        LinkedHashMap linkedHashMap2 = d33Var.P;
        d33Var.P = linkedHashMap2 != null ? p45.B(linkedHashMap2) : null;
        LinkedHashMap linkedHashMap3 = d33Var.Q;
        d33Var.Q = linkedHashMap3 != null ? p45.B(linkedHashMap3) : null;
        LinkedHashMap linkedHashMap4 = d33Var.R;
        d33Var.R = linkedHashMap4 != null ? p45.B(linkedHashMap4) : null;
        f().debug("Logged event with type: " + d33Var.a());
        zuy zuyVar = this.g;
        if (!zuyVar.k().i()) {
            zuyVar.k().f().debug("Dropping event '" + d33Var.a() + "': this Amplitude instance was replaced.");
            return;
        }
        if (d33Var.c == null) {
            d33Var.c = Long.valueOf(System.currentTimeMillis());
        }
        if (zuyVar.g.mo44trySendJP2dKIU(new kya(d33Var)) instanceof rh4) {
            zuyVar.k().f().error("Failed to enqueue event: " + d33Var.a() + ". Channel is closed or full.");
        }
    }

    public final void n(Plugin plugin) {
        plugin.getClass();
        zuy zuyVar = this.g;
        zuyVar.getClass();
        Iterator it = ((Map) zuyVar.c).entrySet().iterator();
        while (it.hasNext()) {
            ktk ktkVar = (ktk) ((Map.Entry) it.next()).getValue();
            ktkVar.getClass();
            if (oz4.A(ktkVar.a, new mng(plugin, (byte) 10))) {
                plugin.b();
            }
        }
    }

    public final void o(Plugin plugin, Function1 function1) {
        String name;
        try {
            function1.invoke(plugin);
        } catch (Exception e) {
            zgj zgjVarF = f();
            StringBuilder sb = new StringBuilder("Plugin '");
            try {
                name = plugin.getClass().getName();
            } catch (Exception unused) {
                name = plugin.getClass().getName();
            }
            sb.append(name);
            sb.append("' threw during state callback: ");
            sb.append(e);
            zgjVarF.warn(sb.toString());
        }
    }

    public final void p(String str) {
        this.n.T(str);
        ArrayList arrayListL = l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListL) {
            if (obj instanceof Plugin) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o((Plugin) it.next(), new ua0(this, (byte) 1));
        }
        s2l s2lVar = new s2l(this);
        Iterator it2 = arrayListL.iterator();
        while (it2.hasNext()) {
            o((Plugin) it2.next(), new vxr((Object) s2lVar, (byte) 17));
        }
    }
}
