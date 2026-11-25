package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.embrace.android.embracesdk.internal.config.instrumented.InstrumentedConfigImpl;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.NetworkCaptureConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zs5 implements xs5 {
    public final v2y A;
    public final InstrumentedConfig a;
    public final x46 b;
    public final t7a c;
    public final int d;
    public final xxg e;
    public final ov9 f;
    public final v2y g;
    public final v2y h;
    public final pl40 i;
    public final bp2 j;
    public final al3 k;
    public final ptr l;
    public final pej m;
    public final ecf n;
    public final pp20 o;
    public final mxt p;
    public final nwm q;
    public final owm r;
    public final unm s;
    public final ko40 t;
    public final d9b u;
    public final zdk v;
    public final zdk w;
    public final String x;
    public final mo1 y;
    public final ip6 z;

    /* JADX WARN: Code duplicated, block: B:60:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:69:0x0215  */
    public zs5(InstrumentedConfigImpl instrumentedConfigImpl, x46 x46Var, vy2 vy2Var, t7a t7aVar, xvh xvhVar, String[] strArr, int i, xxg xxgVar, q2e q2eVar) {
        String str;
        String str2;
        mo1 mo1Var;
        tym tymVar;
        instrumentedConfigImpl.getClass();
        t7aVar.getClass();
        xvhVar.getClass();
        strArr.getClass();
        xxgVar.getClass();
        this.a = instrumentedConfigImpl;
        this.b = x46Var;
        this.c = t7aVar;
        this.d = i;
        this.e = xxgVar;
        ProjectConfig project = instrumentedConfigImpl.getProject();
        String buildId = project.getBuildId();
        String buildType = project.getBuildType();
        String buildFlavor = project.getBuildFlavor();
        String reactNativeBundleId = project.getReactNativeBundleId();
        String versionName = project.getVersionName();
        versionName = versionName == null ? "UNKNOWN" : versionName;
        String versionCode = project.getVersionCode();
        versionCode = versionCode == null ? "UNKNOWN" : versionCode;
        String packageName = project.getPackageName();
        if (packageName == null) {
            String str3 = versionCode;
            str2 = "UNKNOWN";
            str = str3;
        } else {
            str = versionCode;
            str2 = packageName;
        }
        this.f = new ov9(buildId, buildType, buildFlavor, reactNativeBundleId, versionName, str, str2);
        ftg ftgVar = (ftg) x46Var.c;
        final byte b = 0;
        Object obj = null;
        n640 n640Var = ftgVar == null ? null : new n640(ftgVar, (dbx) x46Var.d, myh.b(new Function0(this) { // from class: ys5
            public final /* synthetic */ zs5 c;

            {
                this.c = this;
            }

            /* JADX WARN: Code duplicated, block: B:6:0x0014  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                hml hmlVar;
                byte b2 = b;
                Map map = null;
                zs5 zs5Var = this.c;
                switch (b2) {
                    case 0:
                        f3o f3oVar = (f3o) zs5Var.h.getValue();
                        if (f3oVar != null) {
                            return f3oVar;
                        }
                        k530.f("Required value was null.");
                        return null;
                    case 1:
                        return (String) ((v2y) zs5Var.b.f).getValue();
                    default:
                        try {
                            String base64SharedObjectFilesMap = zs5Var.a.getSymbols().getBase64SharedObjectFilesMap();
                            if (base64SharedObjectFilesMap == null) {
                                hmlVar = null;
                            } else {
                                cs3 cs3Var = cs3.e;
                                cs3 cs3VarO = hct.o(base64SharedObjectFilesMap);
                                if (cs3VarO != null) {
                                    String strR = cs3VarO.r();
                                    t7a t7aVar2 = zs5Var.c;
                                    egh eghVarSerializer = hml.Companion.serializer();
                                    t7aVar2.getClass();
                                    eghVarSerializer.getClass();
                                    hmlVar = (hml) c7a.a().b(eghVarSerializer, strR);
                                } else {
                                    hmlVar = null;
                                }
                            }
                            break;
                        } catch (Exception e) {
                            ((zxg) zs5Var.e).c(xwg.d, e);
                        }
                        if (hmlVar == null) {
                            return null;
                        }
                        Map map2 = hmlVar.a;
                        String archName = zs5Var.z.getArchName();
                        if (map2.containsKey(archName)) {
                            map = (Map) map2.get(archName);
                        } else if (Intrinsics.f(archName, "arm64-v8a")) {
                            map = (Map) map2.get("armeabi-v7a");
                        } else if (Intrinsics.f(archName, "x86_64")) {
                            map = (Map) map2.get("x86");
                        }
                        if (map != null) {
                            return map;
                        }
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        return aaaVar;
                }
            }
        }), vy2Var);
        final byte b2 = 1;
        this.g = myh.b(new Function0(this) { // from class: ys5
            public final /* synthetic */ zs5 c;

            {
                this.c = this;
            }

            /* JADX WARN: Code duplicated, block: B:6:0x0014  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                hml hmlVar;
                byte b3 = b2;
                Map map = null;
                zs5 zs5Var = this.c;
                switch (b3) {
                    case 0:
                        f3o f3oVar = (f3o) zs5Var.h.getValue();
                        if (f3oVar != null) {
                            return f3oVar;
                        }
                        k530.f("Required value was null.");
                        return null;
                    case 1:
                        return (String) ((v2y) zs5Var.b.f).getValue();
                    default:
                        try {
                            String base64SharedObjectFilesMap = zs5Var.a.getSymbols().getBase64SharedObjectFilesMap();
                            if (base64SharedObjectFilesMap == null) {
                                hmlVar = null;
                            } else {
                                cs3 cs3Var = cs3.e;
                                cs3 cs3VarO = hct.o(base64SharedObjectFilesMap);
                                if (cs3VarO != null) {
                                    String strR = cs3VarO.r();
                                    t7a t7aVar2 = zs5Var.c;
                                    egh eghVarSerializer = hml.Companion.serializer();
                                    t7aVar2.getClass();
                                    eghVarSerializer.getClass();
                                    hmlVar = (hml) c7a.a().b(eghVarSerializer, strR);
                                } else {
                                    hmlVar = null;
                                }
                            }
                            break;
                        } catch (Exception e) {
                            ((zxg) zs5Var.e).c(xwg.d, e);
                        }
                        if (hmlVar == null) {
                            return null;
                        }
                        Map map2 = hmlVar.a;
                        String archName = zs5Var.z.getArchName();
                        if (map2.containsKey(archName)) {
                            map = (Map) map2.get(archName);
                        } else if (Intrinsics.f(archName, "arm64-v8a")) {
                            map = (Map) map2.get("armeabi-v7a");
                        } else if (Intrinsics.f(archName, "x86_64")) {
                            map = (Map) map2.get("x86");
                        }
                        if (map != null) {
                            return map;
                        }
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        return aaaVar;
                }
            }
        });
        this.h = myh.b(new bp5(this, xvhVar, b2));
        mys mysVar = (mys) x46Var.e;
        if (n640Var != null) {
            ((vy2) n640Var.e).a.scheduleWithFixedDelay(new a7(n640Var, (byte) 27), 0L, CoreConstants.MILLIS_IN_ONE_HOUR, TimeUnit.MILLISECONDS);
        }
        xp30 xp30Var = (xp30) x46Var.g;
        this.i = new pl40(xp30Var, instrumentedConfigImpl, mysVar);
        this.j = new bp2(xp30Var, instrumentedConfigImpl, mysVar);
        this.k = new al3(instrumentedConfigImpl, mysVar);
        this.l = new ptr(instrumentedConfigImpl);
        this.m = new pej(mysVar);
        this.n = new ecf(xp30Var, mysVar);
        this.o = new pp20(xp30Var, mysVar);
        final mxt mxtVar = new mxt();
        mxtVar.b = mysVar;
        mxtVar.c = myh.b(new Function0() { // from class: b620
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                k620 k620Var;
                k620 k620Var2;
                byte b3 = b;
                Integer num = null;
                mxt mxtVar2 = mxtVar;
                switch (b3) {
                    case 0:
                        mys mysVar2 = (mys) mxtVar2.b;
                        if (mysVar2 != null && (k620Var = mysVar2.y) != null) {
                            num = k620Var.a;
                        }
                        return Integer.valueOf((num == null || num.intValue() < 3600 || num.intValue() > 86400) ? 43200 : num.intValue());
                    default:
                        mys mysVar3 = (mys) mxtVar2.b;
                        if (mysVar3 != null && (k620Var2 = mysVar3.y) != null) {
                            num = k620Var2.b;
                        }
                        return Integer.valueOf((num == null || num.intValue() < 30 || num.intValue() > 86400) ? 1800 : num.intValue());
                }
            }
        });
        mxtVar.d = myh.b(new Function0() { // from class: b620
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                k620 k620Var;
                k620 k620Var2;
                byte b3 = b2;
                Integer num = null;
                mxt mxtVar2 = mxtVar;
                switch (b3) {
                    case 0:
                        mys mysVar2 = (mys) mxtVar2.b;
                        if (mysVar2 != null && (k620Var = mysVar2.y) != null) {
                            num = k620Var.a;
                        }
                        return Integer.valueOf((num == null || num.intValue() < 3600 || num.intValue() > 86400) ? 43200 : num.intValue());
                    default:
                        mys mysVar3 = (mys) mxtVar2.b;
                        if (mysVar3 != null && (k620Var2 = mysVar3.y) != null) {
                            num = k620Var2.b;
                        }
                        return Integer.valueOf((num == null || num.intValue() < 30 || num.intValue() > 86400) ? 1800 : num.intValue());
                }
            }
        });
        this.p = mxtVar;
        this.q = new nwm(instrumentedConfigImpl, mysVar);
        this.r = new owm(mysVar);
        this.s = new unm(xp30Var, mysVar);
        this.t = new ko40(xp30Var, instrumentedConfigImpl, mysVar);
        xp30Var.getClass();
        instrumentedConfigImpl.getClass();
        d9b d9bVar = new d9b();
        d9bVar.c = xp30Var;
        d9bVar.d = instrumentedConfigImpl.getEnabledFeatures();
        NetworkCaptureConfig networkCapture = instrumentedConfigImpl.getNetworkCapture();
        d9bVar.e = networkCapture;
        d9bVar.f = mysVar != null ? mysVar.r : null;
        d9bVar.g = new jkh(networkCapture.getTraceparentOnlyAllowDomains(), (byte) 3);
        d9bVar.b = (mysVar == null || mysVar.q != null || (tymVar = mysVar.p) == null) ? false : Intrinsics.f(xp30Var.B(tymVar.a), Boolean.TRUE);
        this.u = d9bVar;
        this.v = new zdk(d9bVar, xp30Var, instrumentedConfigImpl, mysVar);
        this.w = (zdk) x46Var.h;
        String appId = instrumentedConfigImpl.getProject().getAppId();
        if ((appId == null || appId.length() == 0) && !((Boolean) q2eVar.invoke()).booleanValue()) {
            k530.l("No appId supplied in embrace-config.json. This is required if you want to send data to Embrace, unless you configure an OTel exporter and add embrace.disableMappingFileUpload=true to gradle.properties.");
            throw null;
        }
        this.x = appId;
        String appFramework = instrumentedConfigImpl.getProject().getAppFramework();
        if (appFramework != null) {
            mo1.Companion.getClass();
            switch (appFramework) {
                case "react_native":
                    mo1Var = mo1.REACT_NATIVE;
                    break;
                case "native":
                    mo1Var = mo1.NATIVE;
                    break;
                case "flutter":
                    mo1Var = mo1.FLUTTER;
                    break;
                case "unity":
                    mo1Var = mo1.UNITY;
                    break;
                default:
                    mo1Var = null;
                    break;
            }
            mo1Var = mo1Var == null ? mo1.NATIVE : mo1Var;
        }
        this.y = mo1Var;
        ip6.Companion.getClass();
        String str4 = strArr[0];
        str4.getClass();
        for (Object obj2 : ip6.getEntries()) {
            if (Intrinsics.f(((ip6) obj2).getArchName(), str4)) {
                obj = obj2;
                ip6 ip6Var = (ip6) obj;
                this.z = ip6Var == null ? ip6.UNKNOWN : ip6Var;
                final byte b3 = 2;
                this.A = myh.b(new Function0(this) { // from class: ys5
                    public final /* synthetic */ zs5 c;

                    {
                        this.c = this;
                    }

                    /* JADX WARN: Code duplicated, block: B:6:0x0014  */
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        hml hmlVar;
                        byte b4 = b3;
                        Map map = null;
                        zs5 zs5Var = this.c;
                        switch (b4) {
                            case 0:
                                f3o f3oVar = (f3o) zs5Var.h.getValue();
                                if (f3oVar != null) {
                                    return f3oVar;
                                }
                                k530.f("Required value was null.");
                                return null;
                            case 1:
                                return (String) ((v2y) zs5Var.b.f).getValue();
                            default:
                                try {
                                    String base64SharedObjectFilesMap = zs5Var.a.getSymbols().getBase64SharedObjectFilesMap();
                                    if (base64SharedObjectFilesMap == null) {
                                        hmlVar = null;
                                    } else {
                                        cs3 cs3Var = cs3.e;
                                        cs3 cs3VarO = hct.o(base64SharedObjectFilesMap);
                                        if (cs3VarO != null) {
                                            String strR = cs3VarO.r();
                                            t7a t7aVar2 = zs5Var.c;
                                            egh eghVarSerializer = hml.Companion.serializer();
                                            t7aVar2.getClass();
                                            eghVarSerializer.getClass();
                                            hmlVar = (hml) c7a.a().b(eghVarSerializer, strR);
                                        } else {
                                            hmlVar = null;
                                        }
                                    }
                                    break;
                                } catch (Exception e) {
                                    ((zxg) zs5Var.e).c(xwg.d, e);
                                }
                                if (hmlVar == null) {
                                    return null;
                                }
                                Map map2 = hmlVar.a;
                                String archName = zs5Var.z.getArchName();
                                if (map2.containsKey(archName)) {
                                    map = (Map) map2.get(archName);
                                } else if (Intrinsics.f(archName, "arm64-v8a")) {
                                    map = (Map) map2.get("armeabi-v7a");
                                } else if (Intrinsics.f(archName, "x86_64")) {
                                    map = (Map) map2.get("x86");
                                }
                                if (map != null) {
                                    return map;
                                }
                                aaa aaaVar = aaa.b;
                                aaaVar.getClass();
                                return aaaVar;
                        }
                    }
                });
            }
        }
        ip6 ip6Var2 = (ip6) obj;
        this.z = ip6Var2 == null ? ip6.UNKNOWN : ip6Var2;
        final byte b4 = 2;
        this.A = myh.b(new Function0(this) { // from class: ys5
            public final /* synthetic */ zs5 c;

            {
                this.c = this;
            }

            /* JADX WARN: Code duplicated, block: B:6:0x0014  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                hml hmlVar;
                byte b5 = b4;
                Map map = null;
                zs5 zs5Var = this.c;
                switch (b5) {
                    case 0:
                        f3o f3oVar = (f3o) zs5Var.h.getValue();
                        if (f3oVar != null) {
                            return f3oVar;
                        }
                        k530.f("Required value was null.");
                        return null;
                    case 1:
                        return (String) ((v2y) zs5Var.b.f).getValue();
                    default:
                        try {
                            String base64SharedObjectFilesMap = zs5Var.a.getSymbols().getBase64SharedObjectFilesMap();
                            if (base64SharedObjectFilesMap == null) {
                                hmlVar = null;
                            } else {
                                cs3 cs3Var = cs3.e;
                                cs3 cs3VarO = hct.o(base64SharedObjectFilesMap);
                                if (cs3VarO != null) {
                                    String strR = cs3VarO.r();
                                    t7a t7aVar2 = zs5Var.c;
                                    egh eghVarSerializer = hml.Companion.serializer();
                                    t7aVar2.getClass();
                                    eghVarSerializer.getClass();
                                    hmlVar = (hml) c7a.a().b(eghVarSerializer, strR);
                                } else {
                                    hmlVar = null;
                                }
                            }
                            break;
                        } catch (Exception e) {
                            ((zxg) zs5Var.e).c(xwg.d, e);
                        }
                        if (hmlVar == null) {
                            return null;
                        }
                        Map map2 = hmlVar.a;
                        String archName = zs5Var.z.getArchName();
                        if (map2.containsKey(archName)) {
                            map = (Map) map2.get(archName);
                        } else if (Intrinsics.f(archName, "arm64-v8a")) {
                            map = (Map) map2.get("armeabi-v7a");
                        } else if (Intrinsics.f(archName, "x86_64")) {
                            map = (Map) map2.get("x86");
                        }
                        if (map != null) {
                            return map;
                        }
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        return aaaVar;
                }
            }
        });
    }

    public final String a() {
        return (String) this.g.getValue();
    }

    public final nwm b() {
        return this.q;
    }

    public final zdk c() {
        return this.v;
    }
}
