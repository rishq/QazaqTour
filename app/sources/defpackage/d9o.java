package defpackage;

import android.os.Build;
import android.os.Trace;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d9o implements a9o {
    public final blg a;
    public final xp30 b;
    public final hrm c;
    public zrv d;
    public u0v e;
    public u0v f;
    public volatile zdk g;
    public ptr h;
    public al3 i;
    public final sxn j;
    public boolean k;
    public final euw l;
    public final skd m;
    public final v2y n;
    public final v2y o;
    public final ox50 p;
    public final p27 q;
    public final l44 r;
    public final hpk s;

    public d9o(blg blgVar) {
        xp30 xp30Var = new xp30(blgVar.b);
        this.a = blgVar;
        this.b = xp30Var;
        this.c = new hrm(0, u9g.b, t9g.class, "generateLaunchInstanceId", "generateLaunchInstanceId()Ljava/lang/String;", 0, (byte) 21);
        euw euwVar = new euw((byte) 1);
        this.l = euwVar;
        this.m = new skd();
        this.n = myh.b(new b9o(this, (byte) 0));
        this.o = myh.b(new b9o(this, (byte) 3));
        int i = 0;
        Class<d9o> cls = d9o.class;
        c9o c9oVar = new c9o(this, d9o.class, "bypassLimitsValidation", "getBypassLimitsValidation()Z", 0, (byte) 0);
        g8a g8aVar = blgVar.f;
        pl40 pl40Var = new pl40(c9oVar, g8aVar);
        ox50 ox50Var = new ox50(xp30Var, euwVar, pl40Var, new sxn(1, this, cls, "spanStopCallbackWrapper", "spanStopCallbackWrapper(Ljava/lang/String;)V", i, (byte) 6), new mth(2, this, cls, "redactionFunction", "redactionFunction(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", i, (byte) 11), g8aVar);
        this.p = ox50Var;
        p27 p27Var = new p27(xp30Var, g8aVar, euwVar, new b9o(this, (byte) 4), new b9o(this, (byte) 5), new b9o(this, (byte) 6), blgVar.d, new b9o(this, (byte) 7), new b9o(this, (byte) 8));
        int i2 = 0;
        this.j = new sxn(1, p27Var, p27.class, "spanStopCallback", "spanStopCallback(Ljava/lang/String;)V", i2, (byte) 5);
        this.q = p27Var;
        byte b = 7;
        Class<n27> cls2 = n27.class;
        l44 l44Var = new l44(euwVar, pl40Var, new q31(3, p27Var, cls2, "canStartNewSpan", "canStartNewSpan(Lio/embrace/android/embracesdk/spans/EmbraceSpan;ZLio/embrace/android/embracesdk/internal/arch/schema/EmbType;)Z", i2, b), new sxn(1, p27Var, cls2, "initializeService", "initializeService(J)V", i2, b), ox50Var, new b9o(this, (byte) 9), new b9o(this, (byte) 10));
        this.r = l44Var;
        this.s = new hpk(l44Var, (byte) 18);
    }

    public static final lco d(d9o d9oVar) {
        a4a a4aVar = a4a.a;
        boolean zBooleanValue = false;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-otel-sdk-wrapper-init");
        }
        try {
            try {
                xp30 xp30Var = d9oVar.b;
                gco gcoVarA = d9oVar.a();
                l44 l44Var = d9oVar.r;
                zdk zdkVar = d9oVar.g;
                if (zdkVar != null) {
                    xp30 xp30Var2 = (xp30) zdkVar.b;
                    dco dcoVar = (dco) zdkVar.d;
                    Boolean boolB = xp30Var2.B(dcoVar != null ? dcoVar.a : null);
                    zBooleanValue = boolB != null ? boolB.booleanValue() : ((EnabledFeatureConfig) zdkVar.c).isOtelKotlinSdkEnabled();
                }
                lco lcoVar = new lco(xp30Var, gcoVarA, l44Var, zBooleanValue);
                if (z) {
                    Trace.endSection();
                }
                return lcoVar;
            } catch (NoClassDefFoundError e) {
                throw new LinkageError("Please enable library desugaring in your project to use the Embrace SDK. This is required if you target API levels below 24. For instructions, please see https://developer.android.com/studio/write/java8-support#library-desugaring", e);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.endSection();
            }
            throw th;
        }
    }

    public final gco a() {
        return (gco) this.n.getValue();
    }

    public final lco b() {
        return (lco) this.o.getValue();
    }

    public final hpk c() {
        return this.s;
    }
}
