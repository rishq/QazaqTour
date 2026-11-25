package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zze;
import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hs50 implements Runnable {
    public final is50 c;
    public String d;
    public String f;
    public gi40 g;
    public zze h;
    public ScheduledFuture i;
    public final ArrayList b = new ArrayList();
    public byte j = 2;
    public ks50 e = ks50.SCAR_REQUEST_TYPE_UNSPECIFIED;

    public hs50(is50 is50Var) {
        this.c = is50Var;
    }

    public final synchronized void a(ds50 ds50Var) {
        try {
            if (((Boolean) xb40.c.e()).booleanValue()) {
                ArrayList arrayList = this.b;
                ds50Var.j();
                arrayList.add(ds50Var);
                ScheduledFuture scheduledFuture = this.i;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.i = qp40.d.schedule(this, ((Integer) qb40.d.c.a(xa40.v8)).intValue(), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(String str) {
        boolean zMatches;
        if (((Boolean) xb40.c.e()).booleanValue()) {
            if (TextUtils.isEmpty(str)) {
                zMatches = false;
            } else {
                zMatches = Pattern.matches((String) qb40.d.c.a(xa40.w8), str);
            }
            if (zMatches) {
                this.d = str;
            }
        }
    }

    public final synchronized void c(zze zzeVar) {
        if (((Boolean) xb40.c.e()).booleanValue()) {
            this.h = zzeVar;
        }
    }

    public final synchronized void d(ArrayList arrayList) {
        try {
            if (((Boolean) xb40.c.e()).booleanValue()) {
                if (arrayList.contains("banner") || arrayList.contains(jo.BANNER.name())) {
                    this.j = (byte) 3;
                } else if (arrayList.contains("interstitial") || arrayList.contains(jo.INTERSTITIAL.name())) {
                    this.j = (byte) 4;
                } else if (arrayList.contains("native") || arrayList.contains(jo.NATIVE.name())) {
                    this.j = (byte) 8;
                } else if (arrayList.contains("rewarded") || arrayList.contains(jo.REWARDED.name())) {
                    this.j = (byte) 5;
                } else if (arrayList.contains("app_open_ad")) {
                    this.j = (byte) 7;
                } else if (arrayList.contains("rewarded_interstitial") || arrayList.contains(jo.REWARDED_INTERSTITIAL.name())) {
                    this.j = (byte) 6;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(String str) {
        if (((Boolean) xb40.c.e()).booleanValue()) {
            this.f = str;
        }
    }

    public final synchronized void f(Bundle bundle) {
        if (((Boolean) xb40.c.e()).booleanValue()) {
            this.e = p2j.O(bundle);
        }
    }

    public final synchronized void g(gi40 gi40Var) {
        if (((Boolean) xb40.c.e()).booleanValue()) {
            this.g = gi40Var;
        }
    }

    public final synchronized void h() {
        try {
            if (((Boolean) xb40.c.e()).booleanValue()) {
                ScheduledFuture scheduledFuture = this.i;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                for (ds50 ds50Var : this.b) {
                    byte b = this.j;
                    if (b != 2) {
                        ds50Var.f(b);
                    }
                    if (!TextUtils.isEmpty(this.d)) {
                        ds50Var.b0(this.d);
                    }
                    if (!TextUtils.isEmpty(this.f) && !ds50Var.m()) {
                        ds50Var.G(this.f);
                    }
                    gi40 gi40Var = this.g;
                    if (gi40Var != null) {
                        ds50Var.b(gi40Var);
                    } else {
                        zze zzeVar = this.h;
                        if (zzeVar != null) {
                            ds50Var.s(zzeVar);
                        }
                    }
                    ds50Var.c(this.e);
                    this.c.b(ds50Var.o());
                }
                this.b.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void i(int i) {
        if (((Boolean) xb40.c.e()).booleanValue()) {
            this.j = i;
        }
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        h();
    }
}
