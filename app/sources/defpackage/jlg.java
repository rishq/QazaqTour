package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.embrace.android.embracesdk.internal.config.instrumented.InstrumentedConfigImpl;
import io.embrace.android.embracesdk.internal.injection.SdkDisabledException;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jlg implements bal {
    public final long b;
    public final y0v c;
    public final zkg d;
    public final a9o e;
    public final ka30 f;
    public final n640 g;
    public final xs5 h;
    public final qua i;
    public final ijc j;
    public final gw7 k;
    public final gw7 l;
    public final ov9 m;
    public final ary n;
    public final itp o;
    public final skd p;
    public final g620 q;

    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:62:0x0115  */
    public jlg(Context context, hct hctVar, long j, y0v y0vVar, zkg zkgVar, a9o a9oVar, ka30 ka30Var, v2y v2yVar, x46 x46Var) {
        boolean z;
        String str;
        boolean z2;
        Integer num;
        context.getClass();
        zkgVar.getClass();
        a9oVar.getClass();
        this.b = j;
        this.c = y0vVar;
        this.d = zkgVar;
        this.e = a9oVar;
        this.f = ka30Var;
        a4a a4aVar = a4a.a;
        int i = Build.VERSION.SDK_INT;
        boolean z3 = i >= 29 && Trace.isEnabled();
        if (z3) {
            Trace.beginSection("emb-core-init".length() > 127 ? "emb-core-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-core-init");
        }
        try {
            n640 n640Var = new n640(context, g(), v2yVar);
            if (z3) {
                Trace.endSection();
            }
            this.g = n640Var;
            boolean z4 = i >= 29 && Trace.isEnabled();
            if (z4) {
                Trace.beginSection("emb-config-init".length() > 127 ? "emb-config-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-config-init");
            }
            if (i >= 29) {
                try {
                    if (Trace.isEnabled()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (Throwable th) {
                    if (z4) {
                        Trace.endSection();
                    }
                    throw th;
                }
            } else {
                z = false;
            }
            if (z) {
                Trace.beginSection("emb-config-service-init");
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                InstrumentedConfigImpl instrumentedConfigImpl = ((blg) g()).h;
                vy2 vy2VarA = b().a(da30.c);
                t7a t7aVarB = ((blg) g()).b();
                xvh xvhVar = ((blg) g()).i;
                q2e q2eVar = new q2e(((d9o) m()).a());
                String[] strArr = Build.SUPPORTED_ABIS;
                strArr.getClass();
                try {
                    str = "config-service-init";
                    try {
                        zs5 zs5Var = new zs5(instrumentedConfigImpl, x46Var, vy2VarA, t7aVarB, xvhVar, strArr, i, ((blg) g()).c(), q2eVar);
                        q8v q8vVar = a4a.b;
                        q8vVar.b(SystemClock.elapsedRealtime() - jElapsedRealtime, str);
                        if (z) {
                            Trace.endSection();
                        }
                        if (z4) {
                            Trace.endSection();
                        }
                        boolean z5 = i >= 29 && Trace.isEnabled();
                        if (z5) {
                            Trace.beginSection("emb-sdk-disable-check");
                        }
                        if (i >= 29) {
                            try {
                                if (Trace.isEnabled()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } catch (Throwable th2) {
                                if (z5) {
                                    Trace.endSection();
                                }
                                throw th2;
                            }
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            Trace.beginSection("emb-behavior-check");
                        }
                        try {
                            unm unmVar = zs5Var.s;
                            xp30 xp30Var = (xp30) unmVar.c;
                            mys mysVar = (mys) unmVar.d;
                            if (!xp30Var.C((mysVar == null || (num = mysVar.a) == null) ? 100 : num.intValue())) {
                                throw new SdkDisabledException();
                            }
                            Unit unit = Unit.a;
                            if (z2) {
                                Trace.endSection();
                            }
                            if (z5) {
                                Trace.endSection();
                            }
                            boolean z6 = i >= 29 && Trace.isEnabled();
                            if (z6) {
                                Trace.beginSection("emb-span-service-init");
                            }
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            try {
                                ((d9o) m()).r.c(f());
                                h18.p(jElapsedRealtime2, q8vVar, "span-service-init");
                                if (z6) {
                                    Trace.endSection();
                                }
                                this.h = zs5Var;
                                boolean z7 = i >= 29 && Trace.isEnabled();
                                if (z7) {
                                    Trace.beginSection("emb-essential-service-init".length() > 127 ? "emb-essential-service-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-essential-service-init");
                                }
                                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                try {
                                    rua ruaVar = new rua(g(), o(), m(), e(), b(), context, new ilg(this, (byte) 0));
                                    h18.p(jElapsedRealtime3, q8vVar, "essential-service-init");
                                    if (z7) {
                                        Trace.endSection();
                                    }
                                    this.i = ruaVar;
                                    boolean z8 = i >= 29 && Trace.isEnabled();
                                    if (z8) {
                                        Trace.beginSection("emb-storage-init".length() > 127 ? "emb-storage-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-storage-init");
                                    }
                                    try {
                                        zt9 zt9Var = new zt9(e().s(), ((blg) g()).d(), new a5x(e().s()));
                                        b().a(da30.d).a(new vke(zt9Var, (byte) 6), 1L, TimeUnit.MINUTES);
                                        if (z8) {
                                            Trace.endSection();
                                        }
                                        boolean z9 = i >= 29 && Trace.isEnabled();
                                        if (z9) {
                                            Trace.beginSection("emb-instrumentation-init".length() > 127 ? "emb-instrumentation-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-instrumentation-init");
                                        }
                                        long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                                        try {
                                            ijc ijcVar = new ijc(g(), m(), b(), o(), h(), e(), zt9Var, new ilg(this, (byte) 1), new ilg(this, (byte) 2));
                                            h18.p(jElapsedRealtime4, q8vVar, "instrumentation-init");
                                            if (z9) {
                                                Trace.endSection();
                                            }
                                            this.j = ijcVar;
                                            boolean z10 = i >= 29 && Trace.isEnabled();
                                            if (z10) {
                                                Trace.beginSection("emb-feature-init".length() > 127 ? "emb-feature-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-feature-init");
                                            }
                                            try {
                                                gw7 gw7Var = new gw7(d(), o(), zt9Var);
                                                if (z10) {
                                                    Trace.endSection();
                                                }
                                                this.k = gw7Var;
                                                boolean z11 = i >= 29 && Trace.isEnabled();
                                                if (z11) {
                                                    Trace.beginSection("emb-data-capture-service-init".length() > 127 ? "emb-data-capture-service-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-data-capture-service-init");
                                                }
                                                try {
                                                    gw7 gw7Var2 = new gw7(((blg) g()).a(), ((blg) g()).c(), d().h().b, o(), new ilg(this, (byte) 3), ((blg) g()).e, hctVar);
                                                    if (z11) {
                                                        Trace.endSection();
                                                    }
                                                    this.l = gw7Var2;
                                                    boolean z12 = i >= 29 && Trace.isEnabled();
                                                    if (z12) {
                                                        Trace.beginSection("emb-delivery-init".length() > 127 ? "emb-delivery-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-delivery-init");
                                                    }
                                                    long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                                                    try {
                                                        String str2 = ((zs5) o()).x;
                                                        ov9 ov9Var = str2 == null || str2.length() == 0 ? null : new ov9(o(), g(), m(), b(), e(), h());
                                                        h18.p(jElapsedRealtime5, q8vVar, "delivery-init");
                                                        if (z12) {
                                                            Trace.endSection();
                                                        }
                                                        this.m = ov9Var;
                                                        boolean z13 = i >= 29 && Trace.isEnabled();
                                                        if (z13) {
                                                            Trace.beginSection("emb-thread-blockage-init".length() > 127 ? "emb-thread-blockage-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-thread-blockage-init");
                                                        }
                                                        try {
                                                            bry bryVarL = qej.L(d().h());
                                                            if (z13) {
                                                                Trace.endSection();
                                                            }
                                                            this.n = bryVarL;
                                                            boolean z14 = i >= 29 && Trace.isEnabled();
                                                            if (z14) {
                                                                Trace.beginSection("emb-payload-source-init".length() > 127 ? "emb-payload-source-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-payload-source-init");
                                                            }
                                                            long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                                                            try {
                                                                ktp ktpVar = new ktp(g(), e(), b(), h(), o(), m(), q(), l());
                                                                h18.p(jElapsedRealtime6, q8vVar, "payload-source-init");
                                                                if (z14) {
                                                                    Trace.endSection();
                                                                }
                                                                this.o = ktpVar;
                                                                boolean z15 = i >= 29 && Trace.isEnabled();
                                                                if (z15) {
                                                                    Trace.beginSection("emb-log-init".length() > 127 ? "emb-log-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-log-init");
                                                                }
                                                                try {
                                                                    skd skdVar = new skd(g(), m(), h(), o(), l(), b(), n());
                                                                    if (z15) {
                                                                        Trace.endSection();
                                                                    }
                                                                    this.p = skdVar;
                                                                    boolean z16 = i >= 29 && Trace.isEnabled();
                                                                    if (z16) {
                                                                        Trace.beginSection("emb-user-session-orchestration-init".length() > 127 ? "emb-user-session-orchestration-init".substring(0, ModuleDescriptor.MODULE_VERSION) : "emb-user-session-orchestration-init");
                                                                    }
                                                                    long jElapsedRealtime7 = SystemClock.elapsedRealtime();
                                                                    try {
                                                                        g620 g620Var = new g620(g(), m(), e(), h(), o(), l(), d(), n(), new q2e((w4x) p().c, (byte) 29), new q2e((w4x) p().c, (byte) 28), k(), b());
                                                                        h18.p(jElapsedRealtime7, q8vVar, "user-session-orchestration-init");
                                                                        if (z16) {
                                                                            Trace.endSection();
                                                                        }
                                                                        this.q = g620Var;
                                                                    } catch (Throwable th3) {
                                                                        h18.p(jElapsedRealtime7, a4a.b, "user-session-orchestration-init");
                                                                        if (z16) {
                                                                            Trace.endSection();
                                                                        }
                                                                        throw th3;
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    if (z15) {
                                                                        Trace.endSection();
                                                                    }
                                                                    throw th4;
                                                                }
                                                            } catch (Throwable th5) {
                                                                h18.p(jElapsedRealtime6, a4a.b, "payload-source-init");
                                                                if (z14) {
                                                                    Trace.endSection();
                                                                }
                                                                throw th5;
                                                            }
                                                        } catch (Throwable th6) {
                                                            if (z13) {
                                                                Trace.endSection();
                                                            }
                                                            throw th6;
                                                        }
                                                    } catch (Throwable th7) {
                                                        h18.p(jElapsedRealtime5, a4a.b, "delivery-init");
                                                        if (z12) {
                                                            Trace.endSection();
                                                        }
                                                        throw th7;
                                                    }
                                                } catch (Throwable th8) {
                                                    if (z11) {
                                                        Trace.endSection();
                                                    }
                                                    throw th8;
                                                }
                                            } catch (Throwable th9) {
                                                if (z10) {
                                                    Trace.endSection();
                                                }
                                                throw th9;
                                            }
                                        } catch (Throwable th10) {
                                            h18.p(jElapsedRealtime4, a4a.b, "instrumentation-init");
                                            if (z9) {
                                                Trace.endSection();
                                            }
                                            throw th10;
                                        }
                                    } catch (Throwable th11) {
                                        if (z8) {
                                            Trace.endSection();
                                        }
                                        throw th11;
                                    }
                                } catch (Throwable th12) {
                                    h18.p(jElapsedRealtime3, a4a.b, "essential-service-init");
                                    if (z7) {
                                        Trace.endSection();
                                    }
                                    throw th12;
                                }
                            } catch (Throwable th13) {
                                h18.p(jElapsedRealtime2, a4a.b, "span-service-init");
                                if (z6) {
                                    Trace.endSection();
                                }
                                throw th13;
                            }
                        } catch (Throwable th14) {
                            if (z2) {
                                Trace.endSection();
                            }
                            throw th14;
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        a4a.b.b(SystemClock.elapsedRealtime() - jElapsedRealtime, str);
                        if (z) {
                            Trace.endSection();
                        }
                        throw th;
                    }
                } catch (Throwable th16) {
                    th = th16;
                    str = "config-service-init";
                }
            } catch (Throwable th17) {
                th = th17;
                str = "config-service-init";
            }
        } catch (Throwable th18) {
            if (z3) {
                Trace.endSection();
            }
            throw th18;
        }
    }

    @Override // defpackage.bal
    public final ka30 b() {
        return this.f;
    }

    @Override // defpackage.bal
    public final ijc d() {
        return this.j;
    }

    @Override // defpackage.bal
    public final n640 e() {
        return this.g;
    }

    @Override // defpackage.bal
    public final long f() {
        return this.b;
    }

    @Override // defpackage.bal
    public final zkg g() {
        return this.d;
    }

    @Override // defpackage.bal
    public final qua h() {
        return this.i;
    }

    @Override // defpackage.bal
    public final g620 i() {
        return this.q;
    }

    @Override // defpackage.bal
    public final skd k() {
        return this.p;
    }

    @Override // defpackage.bal
    public final ov9 l() {
        return this.m;
    }

    @Override // defpackage.bal
    public final a9o m() {
        return this.e;
    }

    @Override // defpackage.bal
    public final itp n() {
        return this.o;
    }

    @Override // defpackage.bal
    public final xs5 o() {
        return this.h;
    }

    @Override // defpackage.bal
    public final gw7 p() {
        return this.l;
    }

    @Override // defpackage.bal
    public final ary q() {
        return this.n;
    }

    @Override // defpackage.bal
    public final gw7 r() {
        return this.k;
    }

    @Override // defpackage.bal
    public final y0v t() {
        return this.c;
    }
}
