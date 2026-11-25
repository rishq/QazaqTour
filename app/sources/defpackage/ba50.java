package defpackage;

import android.os.SystemClock;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ba50 implements xr50 {
    public final /* synthetic */ byte b = 0;
    public final Object c;
    public final Object d;

    public ba50(i840 i840Var, Map map) {
        this.c = map;
        this.d = i840Var;
    }

    @Override // defpackage.xr50
    public final void a(ur50 ur50Var, String str) {
        switch (this.b) {
            case 0:
                Map map = (Map) this.c;
                if (map.containsKey(ur50Var)) {
                    ((i840) this.d).b(((aa50) map.get(ur50Var)).b);
                    return;
                }
                return;
            default:
                te50 te50Var = (te50) this.c;
                if (((Boolean) qb40.d.c.a(xa40.Q5)).booleanValue() && ur50.RENDERER == ur50Var && te50Var.a() != 0) {
                    g470.A.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - te50Var.a();
                    synchronized (te50Var) {
                        try {
                            synchronized (te50Var.j) {
                                try {
                                    te50Var.e = jElapsedRealtime;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return;
                }
                return;
        }
    }

    @Override // defpackage.xr50
    public final void b(ur50 ur50Var, String str, Throwable th) {
        switch (this.b) {
            case 0:
                Map map = (Map) this.c;
                if (map.containsKey(ur50Var)) {
                    ((i840) this.d).b(((aa50) map.get(ur50Var)).c);
                    return;
                }
                return;
            default:
                te50 te50Var = (te50) this.c;
                if (((Boolean) qb40.d.c.a(xa40.Q5)).booleanValue() && ur50.RENDERER == ur50Var && te50Var.a() != 0) {
                    g470.A.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - te50Var.a();
                    synchronized (te50Var) {
                        try {
                            synchronized (te50Var.j) {
                                try {
                                    te50Var.e = jElapsedRealtime;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                    return;
                }
                return;
        }
    }

    @Override // defpackage.xr50
    public final void g(String str) {
        byte b = this.b;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0036 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0073 */
    @Override // defpackage.xr50
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(defpackage.ur50 r3, java.lang.String r4) {
        /*
            r2 = this;
            byte r4 = r2.b
            switch(r4) {
                case 0: goto L76;
                default: goto L5;
            }
        L5:
            qa40 r4 = defpackage.xa40.Q5
            qb40 r0 = defpackage.qb40.d
            wa40 r0 = r0.c
            java.lang.Object r4 = r0.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L18
            goto L6f
        L18:
            ur50 r4 = defpackage.ur50.RENDERER
            if (r4 != r3) goto L39
            java.lang.Object r2 = r2.c
            r4 = r2
            te50 r4 = (defpackage.te50) r4
            g470 r2 = defpackage.g470.A
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            monitor-enter(r4)
            java.lang.Object r0 = r4.i     // Catch: java.lang.Throwable -> L36
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L36
            r4.d = r2     // Catch: java.lang.Throwable -> L33
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r4)
            goto L6f
        L33:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L33
            throw r2     // Catch: java.lang.Throwable -> L36
        L36:
            r2 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L36
            throw r2
        L39:
            ur50 r4 = defpackage.ur50.PRELOADED_LOADER
            if (r4 == r3) goto L41
            ur50 r4 = defpackage.ur50.SERVER_TRANSACTION
            if (r4 != r3) goto L6f
        L41:
            java.lang.Object r3 = r2.c
            r4 = r3
            te50 r4 = (defpackage.te50) r4
            g470 r3 = defpackage.g470.A
            r3.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            monitor-enter(r4)
            java.lang.Object r3 = r4.f     // Catch: java.lang.Throwable -> L73
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L73
            r4.a = r0     // Catch: java.lang.Throwable -> L70
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r4)
            java.lang.Object r3 = r2.d
            ue50 r3 = (defpackage.ue50) r3
            java.lang.Object r2 = r2.c
            te50 r2 = (defpackage.te50) r2
            long r0 = r2.b()
            edj r2 = new edj
            r2.<init>(r3, r0)
            java.lang.Object r3 = r3.b
            ne20 r3 = (defpackage.ne20) r3
            r3.w(r2)
        L6f:
            return
        L70:
            r2 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            throw r2     // Catch: java.lang.Throwable -> L73
        L73:
            r2 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L73
            throw r2
        L76:
            java.lang.Object r4 = r2.c
            java.util.Map r4 = (java.util.Map) r4
            boolean r0 = r4.containsKey(r3)
            if (r0 == 0) goto L8f
            java.lang.Object r2 = r2.d
            i840 r2 = (defpackage.i840) r2
            java.lang.Object r3 = r4.get(r3)
            aa50 r3 = (defpackage.aa50) r3
            short r3 = r3.a
            r2.b(r3)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba50.l(ur50, java.lang.String):void");
    }

    public ba50(te50 te50Var, ue50 ue50Var) {
        this.c = te50Var;
        this.d = ue50Var;
    }

    private final void c(String str) {
    }

    private final void d(String str) {
    }
}
