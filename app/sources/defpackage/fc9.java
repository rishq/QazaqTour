package defpackage;

import android.content.Context;
import android.os.Build;
import ch.qos.logback.core.net.SyslogConstants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fc9 {
    public final String a;
    public final vnv b;
    public final zgj c;
    public final to6 d;
    public final io6 e;
    public final io6 f;
    public final anc g;
    public final i51 h;
    public boolean i;
    public final ov9 j;
    public final String k;
    public double l;
    public boolean m;
    public boolean n;
    public boolean o;
    public Long p;
    public Long q;
    public final sm3 r;
    public final ay3 s;

    public fc9(String str, vnv vnvVar, String str2, File file, zgj zgjVar, to6 to6Var, io6 io6Var, io6 io6Var2, zys zysVar, anc ancVar, i51 i51Var, boolean z) {
        vnvVar.getClass();
        str2.getClass();
        zgjVar.getClass();
        this.a = str;
        this.b = vnvVar;
        this.c = zgjVar;
        this.d = to6Var;
        this.e = io6Var;
        this.f = io6Var2;
        this.g = ancVar;
        this.h = i51Var;
        this.i = z;
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000.0d);
        this.k = strValueOf;
        double dB = ixr.b(0.0d, 0.0d, 1.0d);
        this.l = dB;
        byte b = 0;
        byte b2 = 1;
        this.m = this.i && t2j.R(dB, strValueOf);
        Continuation continuation = null;
        sm3 sm3VarI = ut3.I(Integer.MAX_VALUE, null, null, 6);
        this.r = sm3VarI;
        this.s = new ay3((byte) 1);
        uv2 uv2Var = zysVar != null ? new uv2(this, b2) : null;
        ln1.f0(to6Var, null, null, new gw(this, continuation, (byte) 24), 3);
        str2.getClass();
        strValueOf.getClass();
        zgjVar.getClass();
        ov9 ov9Var = new ov9();
        ov9Var.b = file;
        ov9Var.c = strValueOf;
        ov9Var.d = zgjVar;
        ov9Var.f = to6Var;
        ov9Var.g = io6Var2;
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        bytes.getClass();
        long j = -3750763034362895579L;
        for (long j2 : bytes) {
            k610 k610Var = l610.c;
            j = (j ^ (j2 & 255)) * 1099511628211L;
        }
        ov9Var.h = StringsKt.X(h.a(j), 16, '0');
        ov9Var.e = ut3.I(8192, null, null, 6);
        ln1.f0((to6) ov9Var.f, (io6) ov9Var.g, null, new ym7(ov9Var, continuation, (byte) 19), 2);
        this.j = ov9Var;
        if (uv2Var != null && zysVar != null) {
            zys.g(zysVar, oys.b, uv2Var);
        }
        sm3VarI.mo44trySendJP2dKIU(yb9.a);
        try {
            Runtime.getRuntime().addShutdownHook(new ec9(new WeakReference(this), b));
        } catch (Exception unused) {
        }
    }

    public static void f(fc9 fc9Var, String str) {
        fc9Var.r.mo44trySendJP2dKIU(new xb9(str, 1L));
    }

    public final void a() {
        if (this.m && this.q == null) {
            this.q = Long.valueOf(System.currentTimeMillis() + 300000);
        }
    }

    public final void b() {
        if (this.m && this.p == null) {
            this.p = Long.valueOf(System.currentTimeMillis() + 1000);
        }
    }

    public final void c() {
        if (!this.i || this.o) {
            return;
        }
        this.o = true;
        ln1.f0(this.d, this.f, null, new cx1(this, this.l, (Continuation) null), 2);
    }

    public final void d() {
        LinkedHashMap linkedHashMap;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = this.q;
        boolean z = l != null && l.longValue() <= jCurrentTimeMillis;
        Long l2 = this.p;
        boolean z2 = l2 != null ? l2.longValue() <= jCurrentTimeMillis : false;
        ov9 ov9Var = this.j;
        ay3 ay3Var = this.s;
        if (z) {
            this.q = null;
            if (this.m) {
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) ay3Var.d;
                x42 x42Var = (x42) ay3Var.f;
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) ay3Var.e;
                if (!linkedHashMap2.isEmpty() || !linkedHashMap3.isEmpty() || !x42Var.isEmpty()) {
                    LinkedHashMap linkedHashMap4 = (LinkedHashMap) ay3Var.d;
                    LinkedHashMap linkedHashMap5 = (LinkedHashMap) ay3Var.c;
                    Map mapM = !linkedHashMap5.isEmpty() ? sjk.m(linkedHashMap5) : null;
                    Map mapM2 = !linkedHashMap4.isEmpty() ? sjk.m(linkedHashMap4) : null;
                    if (linkedHashMap3.isEmpty()) {
                        linkedHashMap = null;
                    } else {
                        linkedHashMap = new LinkedHashMap(rjk.a(linkedHashMap3.size()));
                        for (Map.Entry entry : linkedHashMap3.entrySet()) {
                            Object key = entry.getKey();
                            ((tuf) entry.getValue()).getClass();
                            linkedHashMap.put(key, new suf(0L, 0.0d, 0.0d, 0.0d));
                        }
                    }
                    jc9 jc9Var = new jc9(mapM, mapM2, linkedHashMap, !x42Var.isEmpty() ? CollectionsKt.M0(x42Var) : null);
                    linkedHashMap4.clear();
                    linkedHashMap3.clear();
                    x42Var.clear();
                    ((x42) ay3Var.g).clear();
                    ay3Var.b = false;
                    ay3Var.a = false;
                    ((sm3) ov9Var.e).mo44trySendJP2dKIU(lc9.a);
                    ln1.f0(this.d, this.e, null, new dc9(this, jc9Var, this.l, null, (byte) 0), 2);
                }
            }
        }
        if (z2) {
            this.p = null;
            if (this.m) {
                boolean z3 = ay3Var.a;
                x42 x42Var2 = (x42) ay3Var.g;
                if (z3 || ay3Var.b || !x42Var2.isEmpty()) {
                    jc9 jc9Var2 = new jc9(ay3Var.a ? sjk.m((LinkedHashMap) ay3Var.c) : null, ay3Var.b ? sjk.m((LinkedHashMap) ay3Var.d) : null, null, !x42Var2.isEmpty() ? CollectionsKt.M0(x42Var2) : null);
                    x42Var2.clear();
                    ay3Var.a = false;
                    ay3Var.b = false;
                    ov9Var.getClass();
                    ((sm3) ov9Var.e).mo44trySendJP2dKIU(new mc9(jc9Var2));
                }
            }
        }
    }

    public final void e(cc9 cc9Var) {
        boolean z = cc9Var instanceof zb9;
        ay3 ay3Var = this.s;
        if (z) {
            zb9 zb9Var = (zb9) cc9Var;
            ((LinkedHashMap) ay3Var.c).put(zb9Var.a, zb9Var.b);
            ay3Var.a = true;
            b();
            a();
            return;
        }
        if (cc9Var instanceof ac9) {
            ((LinkedHashMap) ay3Var.c).putAll(((ac9) cc9Var).a);
            ay3Var.a = true;
            b();
            a();
            return;
        }
        if (cc9Var instanceof xb9) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) ay3Var.d;
            xb9 xb9Var = (xb9) cc9Var;
            String str = xb9Var.a;
            Long l = (Long) linkedHashMap.get(str);
            linkedHashMap.put(str, Long.valueOf((l != null ? l.longValue() : 0L) + xb9Var.b));
            ay3Var.b = true;
            b();
            a();
            return;
        }
        if (cc9Var instanceof wb9) {
            x42 x42Var = (x42) ay3Var.f;
            if (x42Var.d < 10) {
                hc9 hc9Var = ((wb9) cc9Var).a;
                x42Var.addLast(hc9Var);
                ((x42) ay3Var.g).addLast(hc9Var);
                b();
                a();
                return;
            }
            return;
        }
        String str2 = null;
        if (cc9Var instanceof bc9) {
            boolean z2 = this.i;
            boolean z3 = this.m;
            bc9 bc9Var = (bc9) cc9Var;
            Boolean bool = bc9Var.a;
            this.i = bool != null ? bool.booleanValue() : z2;
            Double d = bc9Var.b;
            double dB = d != null ? ixr.b(d.doubleValue(), 0.0d, 1.0d) : this.l;
            this.l = dB;
            this.m = this.i && t2j.R(dB, this.k);
            if (!z2 && this.i) {
                c();
            }
            if (!z3 && this.m) {
                b();
                a();
                return;
            } else {
                if (!z3 || this.m) {
                    return;
                }
                this.p = null;
                this.q = null;
                return;
            }
        }
        if (cc9Var instanceof yb9) {
            c();
            if (this.n) {
                return;
            }
            this.n = true;
            if (this.m) {
                f(this, "sampled.in.and.enabled");
            }
            Build.MANUFACTURER.getClass();
            Build.MODEL.getClass();
            Build.VERSION.RELEASE.getClass();
            Context context = this.h.b;
            try {
                str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception unused) {
            }
            String str3 = Build.MANUFACTURER;
            String str4 = Build.MODEL;
            String str5 = Build.VERSION.RELEASE;
            str3.getClass();
            str4.getClass();
            str5.getClass();
            bqj bqjVar = new bqj();
            if (str2 == null) {
                str2 = "";
            }
            bqjVar.put("version_name", str2);
            String str6 = Build.MANUFACTURER;
            if (str6 == null) {
                str6 = "";
            }
            bqjVar.put("device_manufacturer", str6);
            String str7 = Build.MODEL;
            if (str7 == null) {
                str7 = "";
            }
            bqjVar.put("device_model", str7);
            bqjVar.put("os_name", "Android");
            String str8 = Build.VERSION.RELEASE;
            bqjVar.put("os_version", str8 != null ? str8 : "");
            bqjVar.put("platform", "Android");
            bqjVar.put("sdk.amplitude-kotlin.version", "0.0.1");
            this.r.mo44trySendJP2dKIU(new ac9(bqjVar.b()));
        }
    }

    public final Long g(long j) {
        Long l = this.p;
        Long lValueOf = l != null ? Long.valueOf(Math.max(0L, l.longValue() - j)) : null;
        Long l2 = this.q;
        Long lValueOf2 = l2 != null ? Long.valueOf(Math.max(0L, l2.longValue() - j)) : null;
        if (lValueOf == null && lValueOf2 == null) {
            return null;
        }
        if (lValueOf == null) {
            return lValueOf2;
        }
        return lValueOf2 == null ? lValueOf : Long.valueOf(Math.min(lValueOf.longValue(), lValueOf2.longValue()));
    }

    public final void h(String str, String str2) {
        str2.getClass();
        this.r.mo44trySendJP2dKIU(new zb9(str, str2));
    }

    public final Unit i(jc9 jc9Var, double d) {
        LinkedHashMap linkedHashMap;
        Object fctVar;
        zgj zgjVar = this.c;
        Map map = jc9Var.a;
        Map map2 = jc9Var.b;
        Map map3 = jc9Var.c;
        if (map3 != null) {
            linkedHashMap = new LinkedHashMap(rjk.a(map3.size()));
            for (Map.Entry entry : map3.entrySet()) {
                Object key = entry.getKey();
                suf sufVar = (suf) entry.getValue();
                long j = sufVar.a;
                linkedHashMap.put(key, new ruf(j, sufVar.b, sufVar.c, j > 0 ? sufVar.d / j : 0.0d));
            }
        } else {
            linkedHashMap = null;
        }
        ic9 ic9Var = new ic9(map, map2, linkedHashMap, jc9Var.d);
        try {
            ect ectVar = gct.c;
            String strA = ic9Var.a();
            g4g g4gVarS = this.g.s(new f4g(this.b == vnv.EU ? "https://diagnostics.prod.eu-central-1.amplitude.com/v1/capture" : "https://diagnostics.prod.us-west-2.amplitude.com/v1/capture", e4g.POST, sjk.e(new Pair("X-ApiKey", this.a), new Pair("X-Client-Sample-Rate", String.valueOf(d))), strA, false, SyslogConstants.LOG_ALERT));
            int i = g4gVarS.a;
            boolean z = false;
            if (200 <= i && i < 300) {
                z = true;
            }
            if (z) {
                zgjVar.debug("DiagnosticsClient: Uploaded diagnostics : " + strA);
            } else {
                String str = g4gVarS.b;
                if (str == null || str.length() == 0) {
                    zgjVar.error("DiagnosticsClient: Failed to upload diagnostics: " + i);
                } else {
                    zgjVar.error("DiagnosticsClient: Failed to upload diagnostics: " + i + ": " + str);
                }
            }
            fctVar = Unit.a;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            zgjVar.error("DiagnosticsClient: Failed to upload diagnostics: " + thB.getMessage());
        }
        return Unit.a;
    }
}
