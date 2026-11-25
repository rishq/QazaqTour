package defpackage;

import com.amplitude.experiment.util.FetchException;
import com.appsflyer.AdRevenueScheme;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.text.Charsets;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xm8 {
    public final String a;
    public final a4b b;
    public final OkHttpClient c;
    public final ScheduledExecutorService d;
    public v5b e;
    public final un8 f;
    public final f1j g;
    public final f1j h;
    public final Object i;
    public jx2 j;
    public final short k;
    public final xy2 l;
    public final e0a m;
    public final n5g n;
    public final c9j o;
    public final w5b p;
    public final opv q;
    public final Object r;
    public boolean s;

    public xm8(String str, a4b a4bVar, OkHttpClient okHttpClient, a61 a61Var, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        str.getClass();
        okHttpClient.getClass();
        scheduledThreadPoolExecutor.getClass();
        this.a = str;
        this.b = a4bVar;
        this.c = okHttpClient;
        this.d = scheduledThreadPoolExecutor;
        this.f = new un8((byte) 11);
        this.g = new f1j("amp-exp-$default_instance-".concat(sdx.K(6, str)), a61Var, st3.b, tt3.b, null);
        this.h = new f1j(d6e.B("amp-exp-$default_instance-", sdx.K(6, str), "-flags"), a61Var, qt3.b, rt3.b, new ui7(this));
        final byte b = 0;
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: sm8
            public final /* synthetic */ xm8 c;

            {
                this.c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                xm8 xm8Var = this.c;
                switch (b2) {
                    case 0:
                        synchronized (xm8Var.g) {
                            xm8Var.g.a();
                            Unit unit = Unit.a;
                        }
                        return;
                    default:
                        synchronized (xm8Var.h) {
                            xm8Var.h.a();
                            Unit unit2 = Unit.a;
                        }
                        return;
                }
            }
        });
        final byte b2 = 1;
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: sm8
            public final /* synthetic */ xm8 c;

            {
                this.c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                xm8 xm8Var = this.c;
                switch (b3) {
                    case 0:
                        synchronized (xm8Var.g) {
                            xm8Var.g.a();
                            Unit unit = Unit.a;
                        }
                        return;
                    default:
                        synchronized (xm8Var.h) {
                            xm8Var.h.a();
                            Unit unit2 = Unit.a;
                        }
                        return;
                }
            }
        });
        this.i = new Object();
        this.k = (short) 10000;
        this.l = new xy2();
        this.m = new e0a(scheduledThreadPoolExecutor, new wm8(0, this, xm8.class, "doFlags", "doFlags()Ljava/util/concurrent/Future;", 8), 300000L);
        this.n = z3b.d == unv.EU ? pk5.C("https://api.lab.eu.amplitude.com/") : pk5.C("https://api.lab.amplitude.com/");
        this.o = new c9j(str, z3b.d == unv.EU ? pk5.C("https://flag.lab.eu.amplitude.com/") : pk5.C("https://flag.lab.amplitude.com/"), okHttpClient);
        this.p = a4bVar.f;
        s0f s0fVar = a4bVar.g;
        opv opvVar = null;
        if (s0fVar != null) {
            s0fVar.getClass();
            opv opvVar2 = new opv();
            opvVar2.b = s0fVar;
            opvVar2.c = new Object();
            opvVar2.d = new LinkedHashSet();
            opvVar2.e = new kag((String) null, (String) null, 7);
            opvVar = opvVar2;
        }
        this.q = opvVar;
        this.r = new Object();
    }

    public static LinkedHashMap h(kbt kbtVar) {
        String strString;
        try {
            if (!kbtVar.b()) {
                throw new IOException("fetch error response: " + kbtVar);
            }
            pbt pbtVar = kbtVar.h;
            if (pbtVar == null || (strString = pbtVar.string()) == null) {
                strString = "";
            }
            JSONObject jSONObject = new JSONObject(strString);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            itKeys.getClass();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                tc20 tc20VarK = dpy.k(jSONObject.getJSONObject(next));
                if (tc20VarK != null) {
                    next.getClass();
                    linkedHashMap.put(next, tc20VarK);
                }
            }
            kbtVar.close();
            return linkedHashMap;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(kbtVar, th);
                throw th2;
            }
        }
    }

    public final e72 a(v5b v5bVar, long j) {
        String str = v5bVar.a;
        String str2 = v5bVar.b;
        if (str == null && str2 == null) {
            cb60.M(ofj.r, "user id and device id are null; amplitude may not resolve identity");
        }
        v5bVar.toString();
        cs3 cs3Var = cs3.e;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("user_id", str);
            jSONObject.put("device_id", str2);
            jSONObject.put(AdRevenueScheme.COUNTRY, v5bVar.c);
            jSONObject.put("city", v5bVar.f);
            jSONObject.put("region", v5bVar.d);
            jSONObject.put("dma", v5bVar.e);
            jSONObject.put("language", v5bVar.g);
            jSONObject.put("platform", v5bVar.h);
            jSONObject.put("version", v5bVar.i);
            jSONObject.put("os", v5bVar.j);
            jSONObject.put("device_brand", v5bVar.l);
            jSONObject.put("device_manufacturer", v5bVar.k);
            jSONObject.put("device_model", v5bVar.m);
            jSONObject.put("carrier", v5bVar.n);
            jSONObject.put("library", v5bVar.o);
            Map map = v5bVar.p;
            jSONObject.put("user_properties", new JSONObject(map != null ? new LinkedHashMap(map) : new LinkedHashMap()));
            Map map2 = v5bVar.q;
            jSONObject.put("groups", map2 != null ? uq50.l0(map2) : null);
            Map map3 = v5bVar.r;
            jSONObject.put("group_properties", map3 != null ? uq50.l0(map3) : null);
        } catch (JSONException unused) {
            ofj ofjVar = ofj.s;
            if (ofjVar != null) {
                cb60.M(ofjVar, "Error converting SkylabUser to JSONObject");
            }
        }
        String string = jSONObject.toString();
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        String strA = a.a(hct.B(-1234567890, bytes).b, a.b);
        m5g m5gVarF = this.n.f();
        m5gVarF.a("sdk/v2/vardata");
        n5g n5gVarC = m5gVarF.c();
        m6t m6tVar = new m6t();
        m6tVar.d();
        m6tVar.a = n5gVarC;
        m6tVar.a("Authorization", "Api-Key " + this.a);
        m6tVar.a("X-Amp-Exp-User", strA);
        xv3 xv3VarNewCall = this.c.newCall(m6tVar.b());
        ((n1s) xv3VarNewCall).g.g(j, TimeUnit.MILLISECONDS);
        e72 e72Var = new e72((2 & 1) != 0 ? null : xv3VarNewCall, null);
        FirebasePerfOkHttpClient.enqueue(xv3VarNewCall, new um8(this, e72Var));
        return e72Var;
    }

    public final e72 b() {
        vm8 vm8Var = new vm8(this, (byte) 0);
        c9j c9jVar = this.o;
        m5g m5gVarF = ((n5g) c9jVar.c).f();
        m5gVarF.a("sdk/v2/flags");
        m5gVarF.b("v", "0");
        n5g n5gVarC = m5gVarF.c();
        m6t m6tVar = new m6t();
        m6tVar.d();
        m6tVar.a = n5gVarC;
        m6tVar.a("Authorization", "Api-Key " + ((String) c9jVar.d));
        m6tVar.a("X-Amp-Exp-Library", "experiment-android-client/1.13.1");
        xv3 xv3VarNewCall = ((OkHttpClient) c9jVar.e).newCall(m6tVar.b());
        ((n1s) xv3VarNewCall).g.g(10000L, TimeUnit.MILLISECONDS);
        e72 e72Var = new e72(xv3VarNewCall, vm8Var);
        FirebasePerfOkHttpClient.enqueue(xv3VarNewCall, new um8(e72Var));
        return e72Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    public final void c(String str, uc20 uc20Var) {
        String str2;
        mc0 mc0Var;
        tc20 tc20Var = uc20Var.a;
        bd20 bd20Var = uc20Var.b;
        new fzq(e(), str, tc20Var, bd20Var);
        if (!bd20Var.isFallback()) {
            String str3 = tc20Var.d;
        }
        bd20 bd20Var2 = uc20Var.b;
        boolean z = bd20Var2 == null || bd20Var2.isFallback();
        if (!z || uc20Var.c) {
            tc20 tc20Var2 = uc20Var.a;
            String str4 = tc20Var2.c;
            Map map = tc20Var2.e;
            if (z) {
                str2 = null;
            } else {
                Object obj = map != null ? map.get("default") : null;
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                if (bool != null ? bool.booleanValue() : false) {
                    str2 = null;
                } else {
                    tc20 tc20Var3 = uc20Var.a;
                    str2 = tc20Var3.d;
                    if (str2 == null) {
                        str2 = tc20Var3.a;
                    }
                }
            }
            w4c w4cVar = new w4c(str, str2, str4, map);
            opv opvVar = this.q;
            if (opvVar != null) {
                synchronized (opvVar.c) {
                    kag kagVar = new kag((String) null, (String) null, 4);
                    kag kagVar2 = (kag) opvVar.e;
                    if (!Intrinsics.f(kagVar2.a, kagVar.a) || !Intrinsics.f(kagVar2.b, kagVar.b)) {
                        ((LinkedHashSet) opvVar.d).clear();
                    }
                    opvVar.e = kagVar;
                    if (((LinkedHashSet) opvVar.d).contains(w4cVar)) {
                        return;
                    }
                    ((LinkedHashSet) opvVar.d).add(w4cVar);
                    s0f s0fVar = (s0f) opvVar.b;
                    s0fVar.getClass();
                    rt60 rt60Var = (rt60) s0fVar.c;
                    Map mapE = sjk.e(new Pair("flag_key", str), new Pair("variant", str2), new Pair("experiment_key", str4), new Pair("metadata", map));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : mapE.entrySet()) {
                        if (entry.getValue() != null) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        Object key = entry2.getKey();
                        Object value = entry2.getValue();
                        value.getClass();
                        linkedHashMap2.put(key, value);
                    }
                    ry0 ry0Var = new ry0(linkedHashMap2);
                    synchronized (rt60Var.b) {
                        try {
                            if (((mc0) rt60Var.c) == null) {
                                ((ArrayBlockingQueue) rt60Var.d).offer(ry0Var);
                            }
                            mc0Var = (mc0) rt60Var.c;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (mc0Var == null) {
                        return;
                    }
                    mc0Var.invoke(ry0Var);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a A[Catch: all -> 0x005e, TryCatch #1 {all -> 0x005e, blocks: (B:31:0x0056, B:33:0x005a, B:36:0x0060), top: B:44:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void d(v5b v5bVar, long j, boolean z) {
        jx2 jx2Var;
        if (z) {
            synchronized (this.i) {
                jx2 jx2Var2 = this.j;
                if (jx2Var2 != null) {
                    jx2Var2.n();
                    Unit unit = Unit.a;
                }
            }
        }
        try {
            j((Map) a(v5bVar, j).get());
        } catch (Exception e) {
            if (z) {
                if ((e instanceof ExecutionException) && (e.getCause() instanceof FetchException)) {
                    Throwable cause = e.getCause();
                    cause.getClass();
                    FetchException fetchException = (FetchException) cause;
                    if (fetchException.getB() < 400 || fetchException.getB() >= 500 || fetchException.getB() == 429) {
                        synchronized (this.i) {
                            jx2Var = this.j;
                            if (jx2Var != null) {
                                jx2Var.n();
                            }
                            this.j = oy2.w(this.d, this.l, new ge(this, v5bVar, (byte) 8));
                            Unit unit2 = Unit.a;
                        }
                    }
                } else {
                    synchronized (this.i) {
                        try {
                            jx2Var = this.j;
                            if (jx2Var != null) {
                                jx2Var.n();
                            }
                            this.j = oy2.w(this.d, this.l, new ge(this, v5bVar, (byte) 8));
                            Unit unit3 = Unit.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            throw e;
        }
    }

    public final v5b e() {
        v5b v5bVar = this.e;
        if (v5bVar == null) {
            v5bVar = new v5b();
        }
        u5b u5bVarA = v5bVar.a();
        u5bVarA.o = "experiment-android-client/1.13.1";
        v5b v5bVarA = u5bVarA.a();
        w5b w5bVar = this.b.f;
        return ghz.d(v5bVarA, w5bVar != null ? w5bVar.getUser() : null);
    }

    public final v5b f() {
        w5b w5bVar = this.p;
        v5b v5bVarA = null;
        if (w5bVar instanceof q66) {
            try {
                v5bVarA = ((q66) w5bVar).a();
            } catch (TimeoutException e) {
                bwm.r(e);
                return null;
            }
        } else if (w5bVar != null) {
            v5bVarA = w5bVar.getUser();
        }
        v5b v5bVar = this.e;
        if (v5bVar == null) {
            v5bVar = new v5b();
        }
        u5b u5bVarA = v5bVar.a();
        u5bVarA.o = "experiment-android-client/1.13.1";
        return ghz.d(u5bVarA.a(), v5bVarA);
    }

    public final void g() {
        String str = this.b.a;
        if (str != null) {
            t9h t9hVar = wva.a;
            xzo xzoVar = t9hVar.b;
            mgh mghVar = KTypeProjection.c;
            fgh fghVarB = tos.b(sva.class);
            mghVar.getClass();
            for (sva svaVar : (List) t9hVar.b(jq6.i0(xzoVar, tos.c(List.class, mgh.a(fghVarB))), str)) {
                String str2 = svaVar.a;
                f1j f1jVar = this.h;
                f1jVar.getClass();
                LinkedHashMap linkedHashMap = f1jVar.f;
                str2.getClass();
                if (!f1jVar.g) {
                    f1jVar.a();
                }
                if (linkedHashMap.get(str2) == null) {
                    String str3 = svaVar.a;
                    str3.getClass();
                    linkedHashMap.put(str3, svaVar);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:139:0x0408  */
    /* JADX WARN: Code duplicated, block: B:151:0x0432 A[PHI: r0 r2 r7 r20
  0x0432: PHI (r0v72 java.lang.String) = 
  (r0v35 java.lang.String)
  (r0v35 java.lang.String)
  (r0v36 java.lang.String)
  (r0v65 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r0v99 java.lang.String)
  (r0v105 java.lang.String)
 binds: [B:287:0x060b, B:290:0x0613, B:284:0x05ea, B:230:0x053d, B:312:0x0688, B:315:0x0690, B:350:0x06ff, B:353:0x0707, B:346:0x06f3, B:340:0x06e4, B:343:0x06eb, B:331:0x06c5, B:500:0x0432, B:327:0x06b9, B:318:0x0699, B:497:0x0432, B:150:0x0427, B:206:0x04dd] A[DONT_GENERATE, DONT_INLINE]
  0x0432: PHI (r2v72 java.lang.String) = 
  (r2v58 java.lang.String)
  (r2v58 java.lang.String)
  (r2v60 java.lang.String)
  (r2v65 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r2v75 java.lang.String)
  (r2v77 java.lang.String)
 binds: [B:287:0x060b, B:290:0x0613, B:284:0x05ea, B:230:0x053d, B:312:0x0688, B:315:0x0690, B:350:0x06ff, B:353:0x0707, B:346:0x06f3, B:340:0x06e4, B:343:0x06eb, B:331:0x06c5, B:500:0x0432, B:327:0x06b9, B:318:0x0699, B:497:0x0432, B:150:0x0427, B:206:0x04dd] A[DONT_GENERATE, DONT_INLINE]
  0x0432: PHI (r7v49 un8) = 
  (r7v37 un8)
  (r7v37 un8)
  (r7v38 un8)
  (r7v42 un8)
  (r32v1 un8)
  (r32v1 un8)
  (r32v1 un8)
  (r32v1 un8)
  (r32v1 un8)
  (r32v1 un8)
  (r32v1 un8)
  (r32v1 un8)
  (r32v1 un8)
  (r32v1 un8)
  (r32v1 un8)
  (r32v1 un8)
  (r7v51 un8)
  (r7v53 un8)
 binds: [B:287:0x060b, B:290:0x0613, B:284:0x05ea, B:230:0x053d, B:312:0x0688, B:315:0x0690, B:350:0x06ff, B:353:0x0707, B:346:0x06f3, B:340:0x06e4, B:343:0x06eb, B:331:0x06c5, B:500:0x0432, B:327:0x06b9, B:318:0x0699, B:497:0x0432, B:150:0x0427, B:206:0x04dd] A[DONT_GENERATE, DONT_INLINE]
  0x0432: PHI (r20v11 gva) = 
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v6 gva)
  (r20v13 gva)
  (r20v15 gva)
 binds: [B:287:0x060b, B:290:0x0613, B:284:0x05ea, B:230:0x053d, B:312:0x0688, B:315:0x0690, B:350:0x06ff, B:353:0x0707, B:346:0x06f3, B:340:0x06e4, B:343:0x06eb, B:331:0x06c5, B:500:0x0432, B:327:0x06b9, B:318:0x0699, B:497:0x0432, B:150:0x0427, B:206:0x04dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0443  */
    /* JADX WARN: Code duplicated, block: B:205:0x04da A[PHI: r0 r2 r7 r20
  0x04da: PHI (r0v69 java.lang.String) = 
  (r0v35 java.lang.String)
  (r0v54 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r35v2 java.lang.String)
  (r0v94 java.lang.String)
 binds: [B:290:0x0613, B:250:0x057c, B:353:0x0707, B:343:0x06eb, B:501:0x04da, B:498:0x04da, B:204:0x04d5] A[DONT_GENERATE, DONT_INLINE]
  0x04da: PHI (r2v69 java.lang.String) = 
  (r2v58 java.lang.String)
  (r2v63 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r34v2 java.lang.String)
  (r2v74 java.lang.String)
 binds: [B:290:0x0613, B:250:0x057c, B:353:0x0707, B:343:0x06eb, B:501:0x04da, B:498:0x04da, B:204:0x04d5] A[DONT_GENERATE, DONT_INLINE]
  0x04da: PHI (r7v46 un8) = (r7v37 un8), (r7v40 un8), (r32v1 un8), (r32v1 un8), (r32v1 un8), (r32v1 un8), (r7v50 un8) binds: [B:290:0x0613, B:250:0x057c, B:353:0x0707, B:343:0x06eb, B:501:0x04da, B:498:0x04da, B:204:0x04d5] A[DONT_GENERATE, DONT_INLINE]
  0x04da: PHI (r20v7 gva) = (r20v6 gva), (r20v6 gva), (r20v6 gva), (r20v6 gva), (r20v6 gva), (r20v6 gva), (r20v12 gva) binds: [B:290:0x0613, B:250:0x057c, B:353:0x0707, B:343:0x06eb, B:501:0x04da, B:498:0x04da, B:204:0x04d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:213:0x050b  */
    /* JADX WARN: Code duplicated, block: B:228:0x0537  */
    /* JADX WARN: Code duplicated, block: B:230:0x053d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0545  */
    /* JADX WARN: Code duplicated, block: B:234:0x054d  */
    /* JADX WARN: Code duplicated, block: B:237:0x0554  */
    /* JADX WARN: Code duplicated, block: B:240:0x055b  */
    /* JADX WARN: Code duplicated, block: B:243:0x0562  */
    /* JADX WARN: Code duplicated, block: B:245:0x056f  */
    /* JADX WARN: Code duplicated, block: B:248:0x0576  */
    /* JADX WARN: Code duplicated, block: B:251:0x0584  */
    /* JADX WARN: Code duplicated, block: B:255:0x058f  */
    /* JADX WARN: Code duplicated, block: B:258:0x0596  */
    /* JADX WARN: Code duplicated, block: B:261:0x059d  */
    /* JADX WARN: Code duplicated, block: B:262:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:265:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:269:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:272:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:273:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:276:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:279:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:282:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:284:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:285:0x05f0 A[PHI: r0
  0x05f0: PHI (r0v51 java.lang.String) = (r0v36 java.lang.String), (r0v52 java.lang.String) binds: [B:283:0x05e8, B:254:0x058b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:286:0x0601  */
    /* JADX WARN: Code duplicated, block: B:289:0x060f  */
    /* JADX WARN: Code duplicated, block: B:295:0x0623  */
    /* JADX WARN: Code duplicated, block: B:298:0x0634  */
    /* JADX WARN: Code duplicated, block: B:302:0x0647  */
    /* JADX WARN: Code duplicated, block: B:307:0x0674  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e A[PHI: r8
  0x007e: PHI (r8v5 uc20) = (r8v4 uc20), (r8v35 uc20) binds: [B:60:0x00ed, B:29:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:314:0x068c  */
    /* JADX WARN: Code duplicated, block: B:317:0x0695  */
    /* JADX WARN: Code duplicated, block: B:320:0x069d  */
    /* JADX WARN: Code duplicated, block: B:323:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:326:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:329:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:330:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:333:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:336:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:339:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:342:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:345:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:348:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:349:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:352:0x0703  */
    /* JADX WARN: Code duplicated, block: B:431:0x090b  */
    /* JADX WARN: Code duplicated, block: B:434:0x0910  */
    /* JADX WARN: Code duplicated, block: B:435:0x0914  */
    /* JADX WARN: Code duplicated, block: B:442:0x092e  */
    /* JADX WARN: Code duplicated, block: B:443:0x0935  */
    /* JADX WARN: Code duplicated, block: B:446:0x0948  */
    /* JADX WARN: Code duplicated, block: B:493:0x063e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x062e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:497:0x0432 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x04da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:? A[LOOP:8: B:321:0x06a1->B:499:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:500:0x0432 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x04da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:? A[LOOP:9: B:334:0x06cc->B:502:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:0x067e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x066e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:514:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0412, code lost:
    
        if (r5.equals("version less or equal") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0415, code lost:
    
        r0 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x041d, code lost:
    
        if (r5.equals("set contains any") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0424, code lost:
    
        if (r5.equals("version greater or equal") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0439, code lost:
    
        if (r5.equals("set contains") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x044d, code lost:
    
        if (r5.equals("regex does not match") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0450, code lost:
    
        r1 = r33;
        r0 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x045a, code lost:
    
        if (r5.equals("greater") != false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0461, code lost:
    
        if (r5.equals("less") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0468, code lost:
    
        if (r5.equals("is") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x046f, code lost:
    
        if (r5.equals("version less") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0476, code lost:
    
        if (r5.equals("version greater") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0488, code lost:
    
        if (r5.equals("contains") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0492, code lost:
    
        if (r5.equals("set is") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x04a6, code lost:
    
        if (r5.equals("less or equal") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04b0, code lost:
    
        if (r5.equals("set is not") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x04d3, code lost:
    
        if (r12 == false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x04d5, code lost:
    
        r2 = r1;
        r20 = r4;
        r7 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0551, code lost:
    
        if (r5.equals("version less or equal") == false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0558, code lost:
    
        if (r5.equals("version greater or equal") == false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x057a, code lost:
    
        if (defpackage.un8.J(r1, r12) == false) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x057c, code lost:
    
        r7 = r32;
        r2 = r34;
        r0 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0588, code lost:
    
        if (r5.equals("greater") == false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x058b, code lost:
    
        r0 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0593, code lost:
    
        if (r5.equals("less") == false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x05a6, code lost:
    
        if (r5.equals("version less") == false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x05af, code lost:
    
        if (r5.equals("version greater") == false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x05b2, code lost:
    
        r0 = defpackage.un8.E(r1, r5, r12, defpackage.ja1.z);
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x05d5, code lost:
    
        if (defpackage.un8.I(r1, r12) == false) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x05de, code lost:
    
        if (r5.equals("less or equal") == false) goto L230;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:138:0x0405. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:232:0x0549. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.uc20 i(java.lang.String r45) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 2576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xm8.i(java.lang.String):uc20");
    }

    public final void j(Map map) {
        ArrayList<String> arrayList = new ArrayList();
        synchronized (this.g) {
            try {
                this.g.f.clear();
                for (Map.Entry entry : map.entrySet()) {
                    f1j f1jVar = this.g;
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    f1jVar.getClass();
                    str.getClass();
                    f1jVar.f.put(str, value);
                    arrayList.remove(entry.getKey());
                }
                for (String str2 : arrayList) {
                    f1j f1jVar2 = this.g;
                    f1jVar2.getClass();
                    str2.getClass();
                    f1jVar2.f.remove(str2);
                }
                f1j.b(this.g);
                map.toString();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final tc20 k(String str) throws JSONException {
        str.getClass();
        uc20 uc20VarI = i(str);
        if (this.b.c) {
            c(str, uc20VarI);
        }
        return uc20VarI.a;
    }
}
