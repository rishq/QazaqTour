package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import io.embrace.android.embracesdk.internal.injection.SdkDisabledException;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cal implements bal {
    public final zkg b;
    public final a9o c;
    public volatile bal d;

    public cal() {
        a4a a4aVar = a4a.a;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        boolean z2 = i >= 29 && Trace.isEnabled();
        if (z2) {
            Trace.beginSection("emb-init-module");
        }
        try {
            blg blgVar = new blg();
            if (z2) {
                Trace.endSection();
            }
            if (i >= 29 && Trace.isEnabled()) {
                z = true;
            }
            if (z) {
                Trace.beginSection("emb-otel-module");
            }
            try {
                d9o d9oVar = new d9o(blgVar);
                if (z) {
                    Trace.endSection();
                }
                this.b = blgVar;
                this.c = d9oVar;
                this.d = elv.u;
            } catch (Throwable th) {
                if (z) {
                    Trace.endSection();
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (z2) {
                Trace.endSection();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0149  */
    /* JADX WARN: Code duplicated, block: B:72:0x0154 A[DONT_GENERATE] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [long] */
    /* JADX WARN: Type inference failed for: r13v5, types: [long] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    public static boolean a(cal calVar, Context context) throws Throwable {
        ?? r13;
        ?? r16;
        ?? r17;
        ?? r14;
        boolean z;
        ?? r18;
        hct hctVar = hct.c;
        calVar.getClass();
        context.getClass();
        a4a a4aVar = a4a.a;
        int i = Build.VERSION.SDK_INT;
        ?? r15 = 1;
        ?? r19 = 1;
        boolean z2 = i >= 29 && Trace.isEnabled();
        if (z2) {
            Trace.beginSection("emb-modules-init");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            bal balVar = calVar.d;
            elv elvVar = elv.u;
            if (Intrinsics.f(balVar, elvVar)) {
                long jD = ((blg) calVar.b).b.d();
                r18 = jElapsedRealtime;
                try {
                    y0v y0vVar = new y0v();
                    y0vVar.b();
                    v2y v2yVarB = myh.b(new xfi((Object) context, (Object) calVar, (byte) 22));
                    boolean z3 = i >= 29 && Trace.isEnabled();
                    if (z3) {
                        Trace.beginSection("emb-persisted-config-load");
                    }
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    try {
                        try {
                            t7a t7aVarB = ((blg) calVar.b).b();
                            File filesDir = context.getFilesDir();
                            filesDir.getClass();
                            zkg zkgVar = calVar.b;
                            x46 x46Var = new x46(t7aVarB, filesDir, ((blg) zkgVar).h, v2yVarB, ((blg) zkgVar).d);
                            boolean z4 = z3;
                            a4a.b.b(SystemClock.elapsedRealtime() - jElapsedRealtime2, "persisted-config-load");
                            if (z4) {
                                Trace.endSection();
                            }
                            a9o a9oVar = calVar.c;
                            zdk zdkVar = (zdk) x46Var.h;
                            d9o d9oVar = (d9o) a9oVar;
                            d9oVar.getClass();
                            zdkVar.getClass();
                            d9oVar.g = zdkVar;
                            boolean z5 = i >= 29 && Trace.isEnabled();
                            if (z5) {
                                Trace.beginSection("emb-workerthread-init");
                            }
                            try {
                                ka30 ka30Var = new ka30();
                                if (z5) {
                                    Trace.endSection();
                                }
                                ka30Var.a(da30.d).a.submit(new tk1(context, r15 == true ? (byte) 1 : (byte) 0)).getClass();
                                r14 = r18;
                                r17 = z2;
                                calVar.d = new jlg(context, hctVar, jD, y0vVar, calVar.b, calVar.c, ka30Var, v2yVarB, x46Var);
                                z = !Intrinsics.f(calVar.d, elvVar);
                            } finally {
                                if (z5) {
                                    Trace.endSection();
                                }
                            }
                        } catch (Throwable th) {
                            boolean z6 = z3;
                            a4a.b.b(SystemClock.elapsedRealtime() - jElapsedRealtime2, "persisted-config-load");
                            if (z6) {
                                Trace.endSection();
                            }
                            throw th;
                        }
                    } catch (SdkDisabledException unused) {
                        z = false;
                        r14 = r19;
                        r17 = r18;
                    } catch (Throwable th2) {
                        th = th2;
                        r16 = r18;
                        h18.p(r15, a4a.b, "modules-init");
                        if (r16 != 0) {
                            Trace.endSection();
                        }
                        throw th;
                    }
                } catch (SdkDisabledException unused2) {
                    r19 = r18;
                    r18 = z2;
                } catch (Throwable th3) {
                    th = th3;
                    r13 = r18;
                    r16 = z2;
                    r15 = r13;
                    h18.p(r15, a4a.b, "modules-init");
                    if (r16 != 0) {
                        Trace.endSection();
                    }
                    throw th;
                }
                h18.p(r14, a4a.b, "modules-init");
                return z;
            }
            r19 = jElapsedRealtime;
        } catch (SdkDisabledException unused3) {
            r19 = jElapsedRealtime;
        } catch (Throwable th4) {
            th = th4;
            r13 = jElapsedRealtime;
        }
        r18 = z2;
        z = false;
        r14 = r19;
        r17 = r18;
        h18.p(r14, a4a.b, "modules-init");
        return z;
    }

    @Override // defpackage.bal
    public final ka30 b() {
        return this.d.b();
    }

    public final void c() throws IOException {
        bal balVar = this.d;
        elv elvVar = elv.u;
        if (Intrinsics.f(balVar, elvVar)) {
            return;
        }
        ((rua) this.d.h()).c.close();
        v2y v2yVar = (v2y) ((d9o) this.c).a().k.c;
        if (v2yVar.a()) {
            Object value = v2yVar.getValue();
            l0b l0bVar = value instanceof l0b ? (l0b) value : null;
            if (l0bVar != null) {
                l0bVar.close();
            }
        }
        this.d.b().close();
        this.d = elvVar;
    }

    @Override // defpackage.bal
    public final ijc d() {
        return this.d.d();
    }

    @Override // defpackage.bal
    public final n640 e() {
        return this.d.e();
    }

    @Override // defpackage.bal
    public final long f() {
        return this.d.f();
    }

    @Override // defpackage.bal
    public final zkg g() {
        return this.b;
    }

    @Override // defpackage.bal
    public final qua h() {
        return this.d.h();
    }

    @Override // defpackage.bal
    public final g620 i() {
        return this.d.i();
    }

    @Override // defpackage.bal
    public final skd k() {
        return this.d.k();
    }

    @Override // defpackage.bal
    public final ov9 l() {
        return this.d.l();
    }

    @Override // defpackage.bal
    public final a9o m() {
        return this.c;
    }

    @Override // defpackage.bal
    public final itp n() {
        return this.d.n();
    }

    @Override // defpackage.bal
    public final xs5 o() {
        return this.d.o();
    }

    @Override // defpackage.bal
    public final gw7 p() {
        return this.d.p();
    }

    @Override // defpackage.bal
    public final ary q() {
        return this.d.q();
    }

    @Override // defpackage.bal
    public final gw7 r() {
        return this.d.r();
    }

    @Override // defpackage.bal
    public final y0v t() {
        return this.d.t();
    }
}
