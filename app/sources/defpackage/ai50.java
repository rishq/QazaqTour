package defpackage;

import android.os.SystemClock;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzduh;
import com.google.android.gms.internal.ads.zzebk;
import com.google.android.gms.internal.ads.zzeed;
import com.google.android.gms.internal.ads.zzfaw;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ai50 implements c660 {
    public final /* synthetic */ long b;
    public final /* synthetic */ hp50 c;
    public final /* synthetic */ fp50 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ ht50 f;
    public final /* synthetic */ zp50 g;
    public final /* synthetic */ ci50 h;

    public ai50(ci50 ci50Var, long j, hp50 hp50Var, fp50 fp50Var, String str, ht50 ht50Var, zp50 zp50Var) {
        this.b = j;
        this.c = hp50Var;
        this.d = fp50Var;
        this.e = str;
        this.f = ht50Var;
        this.g = zp50Var;
        this.h = ci50Var;
    }

    @Override // defpackage.c660
    public final void c(Object obj) {
        long j;
        boolean z;
        this.h.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        synchronized (this.h) {
            try {
                ci50 ci50Var = this.h;
                if (ci50Var.e) {
                    ci50Var.b.y(this.c, this.d, 0, null, jElapsedRealtime);
                    j = jElapsedRealtime;
                } else {
                    j = jElapsedRealtime;
                }
                ci50 ci50Var2 = this.h;
                if (ci50Var2.g) {
                    return;
                }
                fp50 fp50Var = this.d;
                synchronized (ci50Var2) {
                    bi50 bi50Var = (bi50) ci50Var2.d.get(fp50Var);
                    z = false;
                    if (bi50Var != null && bi50Var.c == 8) {
                        z = true;
                    }
                }
                ci50 ci50Var3 = this.h;
                if (z) {
                    ((bi50) ci50Var3.d.get(this.d)).d = j;
                } else {
                    LinkedHashMap linkedHashMap = ci50Var3.d;
                    fp50 fp50Var2 = this.d;
                    linkedHashMap.put(fp50Var2, new bi50(this.e, fp50Var2.f0, 0, j, null));
                }
                this.h.f.d(this.d, j, null, true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0069 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:31:0x0063, B:33:0x0069, B:35:0x0074, B:39:0x007f, B:41:0x0086, B:43:0x0098, B:44:0x00af, B:46:0x00b5, B:48:0x00b7, B:56:0x00ed, B:57:0x00f9, B:51:0x00d2, B:53:0x00d6, B:55:0x00e0), top: B:61:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:31:0x0063, B:33:0x0069, B:35:0x0074, B:39:0x007f, B:41:0x0086, B:43:0x0098, B:44:0x00af, B:46:0x00b5, B:48:0x00b7, B:56:0x00ed, B:57:0x00f9, B:51:0x00d2, B:53:0x00d6, B:55:0x00e0), top: B:61:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x0098 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:31:0x0063, B:33:0x0069, B:35:0x0074, B:39:0x007f, B:41:0x0086, B:43:0x0098, B:44:0x00af, B:46:0x00b5, B:48:0x00b7, B:56:0x00ed, B:57:0x00f9, B:51:0x00d2, B:53:0x00d6, B:55:0x00e0), top: B:61:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5 A[Catch: all -> 0x007b, DONT_GENERATE, TryCatch #0 {all -> 0x007b, blocks: (B:31:0x0063, B:33:0x0069, B:35:0x0074, B:39:0x007f, B:41:0x0086, B:43:0x0098, B:44:0x00af, B:46:0x00b5, B:48:0x00b7, B:56:0x00ed, B:57:0x00f9, B:51:0x00d2, B:53:0x00d6, B:55:0x00e0), top: B:61:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b7 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:31:0x0063, B:33:0x0069, B:35:0x0074, B:39:0x007f, B:41:0x0086, B:43:0x0098, B:44:0x00af, B:46:0x00b5, B:48:0x00b7, B:56:0x00ed, B:57:0x00f9, B:51:0x00d2, B:53:0x00d6, B:55:0x00e0), top: B:61:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.c660
    public final void s(Throwable th) {
        int i;
        zze zzeVar;
        Integer numValueOf;
        ci50 ci50Var;
        long j;
        int i2;
        ci50 ci50Var2;
        zze zzeVarA;
        int i3;
        zze zzeVar2;
        this.h.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        if (th instanceof TimeoutException) {
            i = 2;
        } else if (th instanceof zzeed) {
            i = 3;
        } else if (th instanceof CancellationException) {
            i = 4;
        } else if (th instanceof zzfaw) {
            i = 5;
        } else {
            if (th instanceof zzduh) {
                i = qq50.a(th).b == 3 ? 1 : 6;
                if (((Boolean) qb40.d.c.a(xa40.B1)).booleanValue() && (th instanceof zzebk) && (zzeVar = ((zzebk) th).c) != null) {
                    numValueOf = Integer.valueOf(zzeVar.b);
                }
                synchronized (this.h) {
                    try {
                        ci50Var = this.h;
                        if (ci50Var.e) {
                            i2 = i;
                            ci50Var.b.y(this.c, this.d, i2, th instanceof zzebk ? (zzebk) th : null, jElapsedRealtime);
                            j = jElapsedRealtime;
                        } else {
                            j = jElapsedRealtime;
                            i2 = i;
                        }
                        if (((Boolean) qb40.d.c.a(xa40.Y7)).booleanValue()) {
                            it50 it50Var = this.h.c;
                            ht50 ht50Var = this.f;
                            zp50 zp50Var = this.g;
                            fp50 fp50Var = this.d;
                            it50Var.b(ht50Var.a(zp50Var, fp50Var, fp50Var.n), this.d.x0);
                        }
                        ci50Var2 = this.h;
                        if (ci50Var2.g) {
                            return;
                        }
                        LinkedHashMap linkedHashMap = ci50Var2.d;
                        fp50 fp50Var2 = this.d;
                        linkedHashMap.put(fp50Var2, new bi50(this.e, fp50Var2.f0, i2, j, numValueOf));
                        zzeVarA = qq50.a(th);
                        i3 = zzeVarA.b;
                        if ((i3 != 3 || i3 == 0) && (zzeVar2 = zzeVarA.e) != null && !zzeVar2.d.equals("com.google.android.gms.ads")) {
                        }
                        this.h.f.d(this.d, j, zzeVarA, false);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            i = 6;
        }
        numValueOf = null;
        synchronized (this.h) {
            ci50Var = this.h;
            if (ci50Var.e) {
                i2 = i;
                ci50Var.b.y(this.c, this.d, i2, th instanceof zzebk ? (zzebk) th : null, jElapsedRealtime);
                j = jElapsedRealtime;
            } else {
                j = jElapsedRealtime;
                i2 = i;
            }
            if (((Boolean) qb40.d.c.a(xa40.Y7)).booleanValue()) {
                it50 it50Var2 = this.h.c;
                ht50 ht50Var2 = this.f;
                zp50 zp50Var2 = this.g;
                fp50 fp50Var3 = this.d;
                it50Var2.b(ht50Var2.a(zp50Var2, fp50Var3, fp50Var3.n), this.d.x0);
            }
            ci50Var2 = this.h;
            if (ci50Var2.g) {
                return;
            }
            LinkedHashMap linkedHashMap2 = ci50Var2.d;
            fp50 fp50Var4 = this.d;
            linkedHashMap2.put(fp50Var4, new bi50(this.e, fp50Var4.f0, i2, j, numValueOf));
            zzeVarA = qq50.a(th);
            i3 = zzeVarA.b;
            zzeVarA = i3 != 3 ? qq50.a(new zzebk(13, zzeVarA.e)) : qq50.a(new zzebk(13, zzeVarA.e));
            this.h.f.d(this.d, j, zzeVarA, false);
        }
    }
}
