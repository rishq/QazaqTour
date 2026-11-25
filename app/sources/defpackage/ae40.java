package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbxr;
import java.io.IOException;
import java.io.StringReader;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ae40 implements sl60 {
    public final /* synthetic */ byte a = 6;
    public final rl60 b;
    public final wl60 c;
    public final wl60 d;
    public final wl60 e;
    public final wl60 f;
    public final wl60 g;
    public final wl60 h;
    public final wl60 i;
    public final wl60 j;

    public ae40(rl60 rl60Var, su40 su40Var, b050 b050Var, rl60 rl60Var2, rl60 rl60Var3, o050 o050Var, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6) {
        this.b = rl60Var;
        this.c = su40Var;
        this.g = b050Var;
        this.d = rl60Var2;
        this.e = rl60Var3;
        this.h = o050Var;
        this.f = rl60Var4;
        this.i = rl60Var5;
        this.j = rl60Var6;
    }

    public dl a() {
        zp50 zp50Var = (zp50) ((lz40) this.g).b.b;
        av50.b(zp50Var);
        return new dl(zp50Var, ((lz40) this.h).a(), (m150) this.b.g(), (p150) this.c.g(), (sn50) ((x350) this.d).a.q, ((ar40) this.i).a(), (m250) ((rl60) this.e).g(), new r150(((x050) this.j).b.g()), (g450) ((rl60) this.f).g());
    }

    @Override // defpackage.wl60
    public final Object g() {
        String string;
        int i;
        String string2;
        int i2;
        int i3;
        bg40 bg40Var;
        Iterator it;
        edj edjVarA;
        switch (this.a) {
            case 0:
                r340 r340Var = (r340) this.c.g();
                wr50 wr50Var = (wr50) this.b.g();
                sf40 sf40Var = (sf40) this.h;
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                df40 df40Var = new df40(pp40Var, ((bi40) sf40Var.b).a(), (byte) 0);
                gbl gblVarA = ((e440) this.i).a();
                t450 t450Var = (t450) ((rl60) this.e).g();
                c740 c740Var = (c740) this.d.g();
                zzbxr zzbxrVar = (zzbxr) ((rl60) this.f).g();
                int iIntValue = ((Integer) ((rl60) this.g).g()).intValue();
                Bundle bundle = ((q050) this.j).a().s;
                bg40 bg40Var2 = null;
                if (iIntValue == 1 && zzbxrVar != null) {
                    String strZza = fa50.READ_FROM_DISK_START.zza();
                    g470 g470Var = g470.A;
                    g470Var.getClass();
                    bundle.putLong(strZza, System.currentTimeMillis());
                    c740Var.getClass();
                    c740.c(bundle, fa50.SIGNAL_ON_DISK_VALIDATION_START);
                    if (g470Var.g.d().k()) {
                        c740Var.b.c();
                        c740.d(7, bundle);
                    } else {
                        PackageInfo packageInfo = c740Var.e;
                        r350 r350Var = c740Var.b;
                        if (packageInfo == null) {
                            r350Var.c();
                            c740.d(10, bundle);
                        } else {
                            Context context = c740Var.a;
                            r350Var.e();
                            synchronized (r350Var.d) {
                                string = r350Var.a.getString("pn", null);
                                break;
                            }
                            r350Var.e();
                            synchronized (r350Var.d) {
                                i = r350Var.a.getInt("vc", -1);
                                break;
                            }
                            r350Var.e();
                            synchronized (r350Var.d) {
                                string2 = r350Var.a.getString("dm", null);
                                break;
                            }
                            r350Var.e();
                            synchronized (r350Var.d) {
                                i2 = r350Var.a.getInt("aav", -1);
                                break;
                            }
                            if (TextUtils.equals(context.getApplicationInfo().packageName, string) && i == c740Var.e.versionCode && TextUtils.equals(Build.MODEL, string2) && i2 == Build.VERSION.SDK_INT) {
                                Iterator it2 = c740Var.b.b().entrySet().iterator();
                                while (it2.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it2.next();
                                    try {
                                        long j = new JSONObject((String) entry.getValue()).getLong("ts_ms");
                                        g470 g470Var2 = g470.A;
                                        g470Var2.getClass();
                                        long jCurrentTimeMillis = System.currentTimeMillis() - j;
                                        qa40 qa40Var = xa40.l7;
                                        qb40 qb40Var = qb40.d;
                                        it = it2;
                                        try {
                                            if (jCurrentTimeMillis <= ((Long) qb40Var.c.a(qa40Var)).longValue()) {
                                                mx50 mx50VarF = mx50.f(c740Var.a);
                                                long jLongValue = ((Long) qb40Var.c.a(xa40.h3)).longValue();
                                                boolean zK = g470Var2.g.d().k();
                                                mx50VarF.getClass();
                                                synchronized (mx50.class) {
                                                    try {
                                                        edjVarA = mx50VarF.a(null, jLongValue, null, zK);
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                    break;
                                                }
                                                edj edjVarF = nx50.g(c740Var.a).f(((Long) qb40Var.c.a(xa40.i3)).longValue(), g470Var2.g.d().k());
                                                long j2 = edjVarA.b;
                                                if (j2 == -1 || j2 <= j) {
                                                    long j3 = edjVarF.b;
                                                    if (j3 == -1 || j3 <= j) {
                                                    }
                                                }
                                                it2 = it;
                                            }
                                            c740Var.b.a((String) entry.getKey());
                                        } catch (IOException | JSONException unused) {
                                            continue;
                                        }
                                    } catch (IOException | JSONException unused2) {
                                        it = it2;
                                    }
                                    it2 = it;
                                }
                            } else {
                                c740Var.b.c();
                                r350 r350Var2 = c740Var.b;
                                String str = c740Var.a.getApplicationInfo().packageName;
                                int i4 = c740Var.e.versionCode;
                                String str2 = Build.MODEL;
                                r350Var2.d(i4, Build.VERSION.SDK_INT, str);
                            }
                            c740.c(bundle, fa50.SIGNAL_ON_DISK_VALIDATION_END);
                            g470.A.getClass();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - c740Var.c;
                            qa40 qa40Var2 = xa40.i7;
                            qb40 qb40Var2 = qb40.d;
                            if (jCurrentTimeMillis2 > ((Long) qb40Var2.c.a(qa40Var2)).longValue()) {
                                c740.d(2, bundle);
                            } else {
                                c740.c(bundle, fa50.SIGNAL_ON_DISK_CACHE_KEY_START);
                                String str3 = zzbxrVar.b;
                                String str4 = zzbxrVar.c;
                                String string3 = zzbxrVar.e.o.toString();
                                String string4 = zzbxrVar.e.d.toString();
                                zzm zzmVar = zzbxrVar.e;
                                String strA = sp50.a(str3 + str4 + string3 + string4 + zzmVar.j + zzmVar.q + String.valueOf(zzmVar.p), "SHA-256");
                                if (TextUtils.isEmpty(strA)) {
                                    c740.d(3, bundle);
                                } else {
                                    c740.c(bundle, fa50.SIGNAL_ON_DISK_CACHE_KEY_END);
                                    c740.c(bundle, fa50.SIGNAL_ON_DISK_READ_AND_REMOVE_START);
                                    String strA2 = c740Var.b.a(strA);
                                    c740.c(bundle, fa50.SIGNAL_ON_DISK_READ_AND_REMOVE_END);
                                    if (c740Var.b()) {
                                        i3 = 10;
                                    } else {
                                        i3 = 10;
                                        c740Var.d.schedule(new hb4(c740Var, strA, r340Var, false, new zzbxr(zzbxrVar.b, zzbxrVar.c, zzbxrVar.d, zzbxrVar.e, 2, strA), (byte) 4), ((Long) qb40Var2.c.a(xa40.k7)).longValue(), TimeUnit.MILLISECONDS);
                                    }
                                    if (TextUtils.isEmpty(strA2)) {
                                        c740.d(4, bundle);
                                    } else {
                                        c740.c(bundle, fa50.SIGNAL_ON_DISK_DECODE_START);
                                        try {
                                            JSONObject jSONObject = new JSONObject(strA2);
                                            String string5 = jSONObject.getString("sr");
                                            if (TextUtils.isEmpty(string5)) {
                                                c740.d(8, bundle);
                                            } else {
                                                String string6 = jSONObject.getString("rs");
                                                if (TextUtils.isEmpty(string6)) {
                                                    c740.d(9, bundle);
                                                } else {
                                                    String strA3 = c740.a(new String(Base64.decode(string6, i3), StandardCharsets.UTF_8));
                                                    c740.c(bundle, fa50.SIGNAL_ON_DISK_DECODE_END);
                                                    try {
                                                        bg40Var = null;
                                                        try {
                                                            bg40 bg40Var3 = new bg40(new JsonReader(new StringReader(string5)), null);
                                                            bg40Var3.c = strA3;
                                                            bg40Var3.e = bundle;
                                                            bundle.putBoolean("sod_h", true);
                                                            bg40Var2 = bg40Var3;
                                                        } catch (IOException e) {
                                                            e = e;
                                                            c740.d(6, bundle);
                                                            g470.A.g.h("DiskCachingManager.getSignalResponse", e);
                                                            bg40Var2 = bg40Var;
                                                        }
                                                    } catch (IOException e2) {
                                                        e = e2;
                                                        bg40Var = null;
                                                    }
                                                }
                                            }
                                        } catch (JSONException e3) {
                                            bg40Var = null;
                                            c740.d(5, bundle);
                                            g470.A.g.h("DiskCachingManager.getSignalResponse", e3);
                                        }
                                    }
                                }
                            }
                            bg40Var2 = null;
                        }
                    }
                    bundle.putLong(fa50.READ_FROM_DISK_END.zza(), System.currentTimeMillis());
                }
                if (bg40Var2 != null) {
                    synchronized (t450Var) {
                        t450Var.R1(new vo30((Object) bg40Var2, (byte) 12));
                    }
                    return ha50.e(bg40Var2);
                }
                qr50 qr50VarC = wr50Var.a(gblVarA.r(), ur50.GENERATE_SIGNALS).G(df40Var).I(((Integer) qb40.d.c.a(xa40.n5)).intValue()).C();
                qr50VarC.k(new d660(qr50VarC, new vo30((Object) t450Var, (byte) 4), (byte) 0), qp40.a);
                return qr50VarC;
            case 1:
                return a();
            case 2:
                return new r850(((iu40) this.c).a(), (Executor) this.b.g(), (x340) ((rl60) this.e).g(), ((su40) this.d).a(), ov40.a(), (cf50) ((rl60) this.f).g(), (it50) ((rl60) this.g).g(), (pa50) ((rl60) this.h).g(), (cg50) ((rl60) this.i).g(), (eq50) ((rl60) this.j).g());
            case 3:
                Context context2 = (Context) this.b.g();
                x340 x340Var = (x340) this.c.g();
                lb40 lb40Var = (lb40) ((rl60) this.e).g();
                VersionInfoParcel versionInfoParcelA = ((su40) this.d).a();
                wku wkuVar = ((ov40) this.f).a;
                return new i950(context2, x340Var, lb40Var, versionInfoParcelA, ov40.a(), (i840) this.g.g(), (c250) ((sl60) this.h).g(), (cg50) this.i.g(), (eq50) this.j.g());
            case 4:
                Executor executor = (Executor) this.b.g();
                Context contextA = ((iu40) this.c).a();
                WeakReference weakReference = ((ju40) this.d).b.d;
                av50.b(weakReference);
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                return new pb50(executor, contextA, weakReference, pp40Var2, (o950) ((rl60) this.e).g(), (ScheduledExecutorService) ((rl60) this.f).g(), (ta50) ((rl60) this.g).g(), ((su40) this.h).a(), new a450(((x050) this.i).b.g()), (is50) ((rl60) this.j).g());
            case 5:
                return new rj50((Context) ((tl60) this.g).a, (zzr) ((tl60) this.h).a, (String) ((tl60) this.i).a, (qo50) this.b.g(), (mj50) ((rl60) this.e).g(), (vo50) ((rl60) this.f).g(), ((su40) this.c).a(), (x340) this.d.g(), (pa50) this.j.g());
            case 6:
                Context contextA2 = ((iu40) this.c).a();
                String str5 = ((sz40) ((b050) this.e).b.g()).c.e;
                av50.b(str5);
                return new tk50(contextA2, str5, (String) this.d.g(), (sz40) this.b.g(), (rq50) this.f.g(), ((q050) this.g).a(), (ia50) this.h.g(), (wz40) this.i.g(), ((Long) this.j.g()).longValue());
            case 7:
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                return new hm50(pp40Var3, (ScheduledExecutorService) this.c.g(), (String) this.d.g(), (cj50) this.f.g(), (Context) this.b.g(), ((q050) this.g).a(), (aj50) ((rl60) this.e).g(), (o950) this.h.g(), (qb50) this.i.g(), ((Integer) this.j.g()).intValue());
            default:
                ci50 ci50Var = (ci50) this.b.g();
                VersionInfoParcel versionInfoParcelA2 = ((su40) this.c).a();
                String str6 = ((sz40) ((b050) this.g).b.g()).c.e;
                av50.b(str6);
                return new ht50(ci50Var, versionInfoParcelA2, str6, (String) this.d.g(), (Context) ((rl60) this.e).g(), (aq50) ((o050) this.h).b.d, (bq50) ((rl60) this.f).g(), (vl8) this.i.g(), (x340) this.j.g());
        }
    }

    public ae40(iu40 iu40Var, rl60 rl60Var, rl60 rl60Var2, su40 su40Var, ov40 ov40Var, rl60 rl60Var3, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6, rl60 rl60Var7) {
        this.c = iu40Var;
        this.b = rl60Var;
        this.e = rl60Var2;
        this.d = su40Var;
        this.f = rl60Var3;
        this.g = rl60Var4;
        this.h = rl60Var5;
        this.i = rl60Var6;
        this.j = rl60Var7;
    }

    public ae40(lz40 lz40Var, lz40 lz40Var2, rl60 rl60Var, wl60 wl60Var, x350 x350Var, ar40 ar40Var, rl60 rl60Var2, x050 x050Var, rl60 rl60Var3) {
        this.g = lz40Var;
        this.h = lz40Var2;
        this.b = rl60Var;
        this.c = wl60Var;
        this.d = x350Var;
        this.i = ar40Var;
        this.e = rl60Var2;
        this.j = x050Var;
        this.f = rl60Var3;
    }

    public ae40(rl60 rl60Var, iu40 iu40Var, ju40 ju40Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4, su40 su40Var, x050 x050Var, rl60 rl60Var5) {
        this.b = rl60Var;
        this.c = iu40Var;
        this.d = ju40Var;
        this.e = rl60Var2;
        this.f = rl60Var3;
        this.g = rl60Var4;
        this.h = su40Var;
        this.i = x050Var;
        this.j = rl60Var5;
    }

    public ae40(iu40 iu40Var, b050 b050Var, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, q050 q050Var, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6) {
        this.c = iu40Var;
        this.e = b050Var;
        this.d = rl60Var;
        this.b = rl60Var2;
        this.f = rl60Var3;
        this.g = q050Var;
        this.h = rl60Var4;
        this.i = rl60Var5;
        this.j = rl60Var6;
    }

    public ae40(rl60 rl60Var, rl60 rl60Var2, sf40 sf40Var, e440 e440Var, rl60 rl60Var3, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6, q050 q050Var) {
        this.c = rl60Var;
        this.b = rl60Var2;
        this.h = sf40Var;
        this.i = e440Var;
        this.e = rl60Var3;
        this.d = rl60Var4;
        this.f = rl60Var5;
        this.g = rl60Var6;
        this.j = q050Var;
    }

    public ae40(rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, su40 su40Var, ov40 ov40Var, rl60 rl60Var4, sl60 sl60Var, rl60 rl60Var5, rl60 rl60Var6) {
        this.b = rl60Var;
        this.c = rl60Var2;
        this.e = rl60Var3;
        this.d = su40Var;
        this.f = ov40Var;
        this.g = rl60Var4;
        this.h = sl60Var;
        this.i = rl60Var5;
        this.j = rl60Var6;
    }

    public ae40(rl60 rl60Var, wl60 wl60Var, rl60 rl60Var2, rl60 rl60Var3, q050 q050Var, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6, rl60 rl60Var7) {
        this.c = rl60Var;
        this.d = wl60Var;
        this.f = rl60Var2;
        this.b = rl60Var3;
        this.g = q050Var;
        this.e = rl60Var4;
        this.h = rl60Var5;
        this.i = rl60Var6;
        this.j = rl60Var7;
    }

    public ae40(tl60 tl60Var, tl60 tl60Var2, tl60 tl60Var3, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, su40 su40Var, rl60 rl60Var4, rl60 rl60Var5) {
        this.g = tl60Var;
        this.h = tl60Var2;
        this.i = tl60Var3;
        this.b = rl60Var;
        this.e = rl60Var2;
        this.f = rl60Var3;
        this.c = su40Var;
        this.d = rl60Var4;
        this.j = rl60Var5;
    }
}
