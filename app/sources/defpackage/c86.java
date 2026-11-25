package defpackage;

import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.internal.ads.zzaoy;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzbe;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzo;
import com.google.android.gms.measurement.internal.zzon;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.appbar.AppBarLayout;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.e;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c86 implements Runnable {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;

    public c86(d640 d640Var, z540 z540Var, WebView webView, boolean z) {
        this.b = (byte) 10;
        this.d = webView;
        this.e = d640Var;
        this.c = new c640(this, z540Var, webView, z);
    }

    public static c86 a(y830 y830Var, UUID uuid) {
        return new c86(y830Var, uuid);
    }

    private final void c() {
        synchronized (((AtomicReference) this.c)) {
            try {
                try {
                    boolean zI = ((ou60) this.e).K1().e2().i(xp60.ANALYTICS_STORAGE);
                    ou60 ou60Var = (ou60) this.e;
                    if (!zI) {
                        ou60Var.j().m.b("Analytics storage consent denied; will not get app instance id");
                        ((ou60) this.e).V1().t(null);
                        ((ou60) this.e).K1().j.t(null);
                        ((AtomicReference) this.c).set(null);
                        ((AtomicReference) this.c).notify();
                        return;
                    }
                    j660 j660Var = ou60Var.f;
                    if (j660Var == null) {
                        ou60Var.j().h.b("Failed to get app instance id");
                        ((AtomicReference) this.c).notify();
                        return;
                    }
                    ((AtomicReference) this.c).set(j660Var.K2((zzo) this.d));
                    String str = (String) ((AtomicReference) this.c).get();
                    if (str != null) {
                        ((ou60) this.e).V1().t(str);
                        ((ou60) this.e).K1().j.t(str);
                    }
                    ((ou60) this.e).m2();
                    ((AtomicReference) this.c).notify();
                } catch (RemoteException e) {
                    ((ou60) this.e).j().h.a(e, "Failed to get app instance id");
                    ((AtomicReference) this.c).notify();
                }
            } catch (Throwable th) {
                ((AtomicReference) this.c).notify();
                throw th;
            }
        }
    }

    public puv b() {
        return (puv) this.c;
    }

    public u830 d() {
        s930 s930Var;
        x930 x930VarE = ((y830) this.d).c.E();
        String string = ((UUID) this.e).toString();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) x930VarE.a;
        ivt ivtVarA = ivt.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id=?");
        if (string == null) {
            ivtVarA.t(1);
        } else {
            ivtVarA.r0(1, string);
        }
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, true);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorA0.moveToNext()) {
                    String string2 = cursorA0.getString(0);
                    if (((ArrayList) map.get(string2)) == null) {
                        map.put(string2, new ArrayList());
                    }
                    String string3 = cursorA0.getString(0);
                    if (((ArrayList) map2.get(string3)) == null) {
                        map2.put(string3, new ArrayList());
                    }
                }
                cursorA0.moveToPosition(-1);
                x930VarE.b(map);
                x930VarE.a(map2);
                if (cursorA0.moveToFirst()) {
                    String string4 = cursorA0.isNull(0) ? null : cursorA0.getString(0);
                    t830 t830VarG = jiz.g(cursorA0.getInt(1));
                    z58 z58VarA = z58.a(cursorA0.isNull(2) ? null : cursorA0.getBlob(2));
                    int i = cursorA0.getInt(3);
                    int i2 = cursorA0.getInt(4);
                    long j = cursorA0.getLong(13);
                    long j2 = cursorA0.getLong(14);
                    long j3 = cursorA0.getLong(15);
                    yy2 yy2VarD = jiz.d(cursorA0.getInt(16));
                    long j4 = cursorA0.getLong(17);
                    long j5 = cursorA0.getLong(18);
                    int i3 = cursorA0.getInt(19);
                    long j6 = cursorA0.getLong(20);
                    int i4 = cursorA0.getInt(21);
                    a96 a96Var = new a96(jiz.e(cursorA0.getInt(5)), cursorA0.getInt(6) != 0, cursorA0.getInt(7) != 0, cursorA0.getInt(8) != 0, cursorA0.getInt(9) != 0, cursorA0.getLong(10), cursorA0.getLong(11), jiz.b(cursorA0.isNull(12) ? null : cursorA0.getBlob(12)));
                    ArrayList arrayList = (ArrayList) map.get(cursorA0.getString(0));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    ArrayList arrayList2 = (ArrayList) map2.get(cursorA0.getString(0));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    s930Var = new s930(string4, t830VarG, z58VarA, j, j2, j3, a96Var, i, yy2VarD, j4, j5, i3, i2, j6, i4, arrayList, arrayList2);
                } else {
                    s930Var = null;
                }
                workDatabase_Impl.x();
                cursorA0.close();
                ivtVarA.b();
                workDatabase_Impl.t();
                if (s930Var != null) {
                    return s930Var.a();
                }
                return null;
            } catch (Throwable th) {
                cursorA0.close();
                ivtVarA.b();
                throw th;
            }
        } catch (Throwable th2) {
            workDatabase_Impl.t();
            throw th2;
        }
    }

    public void e(int i, IOException iOException, byte[] bArr, Map map) {
        dn60 dn60VarM = ((wt60) this.e).m();
        tzd tzdVar = new tzd();
        tzdVar.d = this;
        tzdVar.c = i;
        tzdVar.e = iOException;
        tzdVar.f = bArr;
        tzdVar.g = map;
        dn60VarM.d2(tzdVar);
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        OverScroller overScroller;
        l040 l040Var;
        int i;
        w470 w470VarB;
        oy50 oy50Var;
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> headerFields;
        byte b = 4;
        byte b2 = 3;
        byte b3 = 2;
        byte b4 = 1;
        Object objCall = null;
        boolean zAcceptThirdPartyCookies = false;
        boolean zB = false;
        responseCode = 0;
        responseCode = 0;
        responseCode = 0;
        int responseCode = 0;
        zAcceptThirdPartyCookies = false;
        switch (this.b) {
            case 0:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.e;
                Context context = (Context) this.d;
                Intent intent = (Intent) this.c;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    tgj.d().a(ConstraintProxyUpdateReceiver.a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                    rro.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    rro.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    rro.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    rro.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 1:
                jj9.replace((e74) this.c, ((p0b) this.e).a((Runnable) this.d));
                return;
            case 2:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.c;
                ujf ujfVar = (ujf) this.e;
                View view = (View) this.d;
                if (view == null || (overScroller = ujfVar.d) == null) {
                    return;
                }
                if (overScroller.computeScrollOffset()) {
                    ujfVar.z(coordinatorLayout, view, ujfVar.d.getCurrY());
                    WeakHashMap weakHashMap = tj20.a;
                    view.postOnAnimation(this);
                    return;
                } else {
                    AppBarLayout appBarLayout = (AppBarLayout) view;
                    ((AppBarLayout.BaseBehavior) ujfVar).H(coordinatorLayout, appBarLayout);
                    if (appBarLayout.m) {
                        appBarLayout.g(appBarLayout.h(AppBarLayout.BaseBehavior.B(coordinatorLayout)));
                        return;
                    }
                    return;
                }
            case 3:
                e6t e6tVar = (e6t) this.e;
                hr2 hr2Var = (hr2) this.c;
                e6tVar.b(hr2Var, (hey) this.d);
                ((AtomicInteger) e6tVar.i.d).set(0);
                double dMin = Math.min(3600000.0d, Math.pow(e6tVar.b, e6tVar.a()) * (60000.0d / e6tVar.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dMin / 1000.0d)) + " s for report: " + hr2Var.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                try {
                    Thread.sleep((long) dMin);
                    return;
                } catch (InterruptedException unused) {
                    return;
                }
            case 4:
                try {
                    objCall = ((sqd) this.c).call();
                    break;
                } catch (Exception unused2) {
                }
                ((Handler) this.e).post(new b6e((xx9) this.d, objCall, (byte) 10));
                return;
            case 5:
                d74 d74Var = (d74) this.c;
                try {
                    gn1.U(d74Var.f.minusKey(e.m1), new djq(this.d, (Object) d74Var, this.e, (Continuation) null, (byte) 10));
                    return;
                } catch (Throwable th) {
                    d74Var.cancel(th);
                    return;
                }
            case 6:
                ScrollingPagerIndicator scrollingPagerIndicator = (ScrollingPagerIndicator) this.e;
                scrollingPagerIndicator.n = -1;
                scrollingPagerIndicator.b(this.c, (il8) this.d);
                return;
            case 7:
                puv puvVar = (puv) this.c;
                try {
                    puvVar.h(d());
                    return;
                } catch (Throwable th2) {
                    puvVar.i(th2);
                    return;
                }
            case 8:
                ir30 ir30Var = (ir30) this.c;
                r670 r670Var = (r670) this.d;
                km60 km60Var = (km60) this.e;
                int i2 = vi50.a;
                ow60 ow60Var = ir30Var.b.b.s;
                gu60 gu60VarL = ow60Var.l();
                ow60Var.i(gu60VarL, 1017, new ug10(gu60VarL, r670Var, km60Var));
                return;
            case 9:
                synchronized (((k040) this.c).f) {
                    break;
                }
                rc2 rc2Var = (rc2) this.d;
                zzaoy zzaoyVar = (zzaoy) rc2Var.e;
                b4 = zzaoyVar != null ? (byte) 0 : (byte) 1;
                k040 k040Var = (k040) this.c;
                if (b4 != 0) {
                    k040Var.e(rc2Var.c);
                } else {
                    synchronized (k040Var.f) {
                        l040Var = k040Var.g;
                        break;
                    }
                    l040Var.i(zzaoyVar);
                }
                boolean z = ((rc2) this.d).b;
                k040 k040Var2 = (k040) this.c;
                if (z) {
                    k040Var2.d("intermediate-response");
                } else {
                    k040Var2.f("done");
                }
                Runnable runnable = (Runnable) this.e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 10:
                c640 c640Var = (c640) this.c;
                WebView webView = (WebView) this.d;
                if (webView.getSettings().getJavaScriptEnabled()) {
                    try {
                        webView.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", c640Var);
                        return;
                    } catch (Throwable unused3) {
                        c640Var.onReceiveValue("");
                        return;
                    }
                }
                return;
            case 11:
                q7i q7iVar = (q7i) this.c;
                nb40 nb40Var = (nb40) this.e;
                if (nb40Var.a > 0) {
                    Bundle bundle = (Bundle) nb40Var.c;
                    q7iVar.d(bundle != null ? bundle.getBundle((String) this.d) : null);
                }
                if (nb40Var.a >= 2) {
                    q7iVar.h();
                }
                if (nb40Var.a >= 3) {
                    q7iVar.f();
                }
                if (nb40Var.a >= 4) {
                    q7iVar.i();
                }
                if (nb40Var.a >= 5) {
                    q7iVar.e();
                    return;
                }
                return;
            case 12:
                e9y e9yVar = (e9y) this.c;
                Bundle bundle2 = (Bundle) this.d;
                jb40 jb40Var = (jb40) this.e;
                CookieManager cookieManagerI0 = g470.A.e.i0();
                bundle2.putBoolean("accept_3p_cookie", cookieManagerI0 != null ? cookieManagerI0.acceptThirdPartyCookies(e9yVar.b) : false);
                kvf.q(e9yVar.a, jo.BANNER, new to((no) new no((byte) 0).g1(bundle2)), jb40Var);
                return;
            case 13:
                super/*ua3*/.d((ecf) this.d, (xi50) this.e);
                return;
            case 14:
                super/*ua3*/.a((m860) this.d, (kx50) this.e);
                return;
            case 15:
                iq40 iq40Var = ((eq40) this.e).q;
                if (iq40Var != null) {
                    iq40Var.c("error", "what", (String) this.c, "extra", (String) this.d);
                    return;
                }
                return;
            case 16:
                super/*android.webkit.WebView*/.evaluateJavascript((String) this.d, (ValueCallback) this.e);
                return;
            case 17:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.c;
                String str2 = (String) this.d;
                g370 g370Var = (g370) this.e;
                ContentValues contentValues = new ContentValues();
                contentValues.put("event_state", (Integer) 1);
                sQLiteDatabase.update("offline_buffered_pings", contentValues, "gws_query_id = ?", new String[]{str2});
                cf50.e(sQLiteDatabase, g370Var);
                return;
            case 18:
                az50 az50Var = (az50) this.c;
                String str3 = az50Var.b;
                xx50 xx50Var = (xx50) this.d;
                iq60 iq60Var = (iq60) this.e;
                try {
                    cf7 cf7Var = az50Var.a;
                    if (cf7Var == null) {
                        throw null;
                    }
                    ux50 ux50Var = (ux50) cf7Var.j;
                    if (ux50Var == null) {
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("callerPackage", str3);
                    az50.b(xx50Var.a, new cy50(bundle3, (byte) 6));
                    az50.b(xx50Var.b, new cy50(bundle3, (byte) 7));
                    zy50 zy50Var = new zy50(az50Var, iq60Var);
                    sx50 sx50Var = (sx50) ux50Var;
                    Parcel parcelL0 = sx50Var.l0();
                    m540.c(parcelL0, bundle3);
                    m540.e(parcelL0, zy50Var);
                    sx50Var.d2(2, parcelL0);
                    return;
                } catch (RemoteException e) {
                    az50.c.b(e, "dismiss overlay display from: %s", str3);
                    return;
                }
            case 19:
                az50 az50Var2 = (az50) this.c;
                String str4 = az50Var2.b;
                zx50 zx50Var = (zx50) this.d;
                iq60 iq60Var2 = (iq60) this.e;
                try {
                    cf7 cf7Var2 = az50Var2.a;
                    if (cf7Var2 == null) {
                        throw null;
                    }
                    ux50 ux50Var2 = (ux50) cf7Var2.j;
                    if (ux50Var2 == null) {
                        return;
                    }
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("callerPackage", str4);
                    bundle4.putBinder("windowToken", zx50Var.a);
                    az50.b(zx50Var.f, new cy50(bundle4, (byte) 8));
                    bundle4.putInt("layoutGravity", zx50Var.c);
                    bundle4.putFloat("layoutVerticalMargin", zx50Var.d);
                    bundle4.putInt("displayMode", 0);
                    bundle4.putInt("triggerMode", 0);
                    bundle4.putInt("windowWidthPx", zx50Var.e);
                    az50.b(null, new cy50(bundle4, b4));
                    az50.b(null, new cy50(bundle4, b3));
                    az50.b(zx50Var.b, new cy50(bundle4, b2));
                    az50.b(null, new cy50(bundle4, b));
                    bundle4.putBoolean("stableSessionToken", true);
                    zy50 zy50Var2 = new zy50(az50Var2, iq60Var2);
                    sx50 sx50Var2 = (sx50) ux50Var2;
                    Parcel parcelL1 = sx50Var2.l0();
                    parcelL1.writeString(str4);
                    m540.c(parcelL1, bundle4);
                    m540.e(parcelL1, zy50Var2);
                    sx50Var2.d2(1, parcelL1);
                    return;
                } catch (RemoteException e2) {
                    az50.c.b(e2, "show overlay display from: %s", str4);
                    return;
                }
            case 20:
                CloudMessage cloudMessage = (CloudMessage) this.c;
                if (TextUtils.isEmpty(cloudMessage.e0())) {
                    w470VarB = Tasks.d(null);
                } else {
                    Bundle bundle5 = new Bundle();
                    bundle5.putString("google.message_id", cloudMessage.e0());
                    Integer numN0 = cloudMessage.n0();
                    if (numN0 != null) {
                        bundle5.putInt("google.product_id", numN0.intValue());
                    }
                    Context context2 = (Context) this.d;
                    bundle5.putBoolean("supports_message_handled", true);
                    b470 b470VarA = b470.a(context2);
                    synchronized (b470VarA) {
                        i = b470VarA.a;
                        b470VarA.a = i + 1;
                    }
                    w470VarB = b470VarA.b(new z070(i, 2, bundle5, (byte) 0));
                }
                w470VarB.addOnCompleteListener(pg9.e, new vwh(this.e, (byte) 29));
                return;
            case 21:
                zzo zzoVar = (zzo) this.d;
                ax60 ax60Var = ((zn60) this.e).b;
                ax60Var.e0();
                zzae zzaeVar = (zzae) this.c;
                if (zzaeVar.d.b() == null) {
                    ax60Var.n(zzaeVar, zzoVar);
                    return;
                } else {
                    ax60Var.K(zzaeVar, zzoVar);
                    return;
                }
            case 22:
                zn60 zn60Var = (zn60) this.e;
                ax60 ax60Var2 = zn60Var.b;
                zzbf zzbfVar = (zzbf) this.c;
                String str5 = zzbfVar.b;
                zzbe zzbeVar = zzbfVar.c;
                if ("_cmp".equals(str5) && zzbeVar != null) {
                    Bundle bundle6 = zzbeVar.b;
                    if (bundle6.size() != 0) {
                        String string = bundle6.getString("_cis");
                        if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                            ax60Var2.j().n.a(zzbfVar.toString(), "Event has been filtered ");
                            zzbfVar = new zzbf("_cmpx", zzbfVar.c, zzbfVar.d, zzbfVar.e);
                        }
                    }
                }
                String str6 = zzbfVar.b;
                zzo zzoVar2 = (zzo) this.d;
                mm60 mm60Var = ax60Var2.b;
                pe60 pe60Var = ax60Var2.h;
                ax60.A(mm60Var);
                String str7 = zzoVar2.b;
                if (TextUtils.isEmpty(str7) || (oy50Var = (oy50) mm60Var.j.get(str7)) == null || oy50Var.m() == 0) {
                    zn60Var.U2(zzbfVar, zzoVar2);
                    return;
                }
                ax60Var2.j().p.a(str7, "EES config found for");
                mm60 mm60Var2 = ax60Var2.b;
                ax60.A(mm60Var2);
                l740 l740Var = TextUtils.isEmpty(str7) ? null : (l740) mm60Var2.l.c(str7);
                if (l740Var == null) {
                    ax60Var2.j().p.a(str7, "EES not loaded for");
                    zn60Var.U2(zzbfVar, zzoVar2);
                    return;
                }
                try {
                    ax60.A(pe60Var);
                    HashMap mapK2 = pe60.k2(zzbfVar.c.e0(), true);
                    String strV = si3.V(str6);
                    if (strV == null) {
                        strV = str6;
                    }
                    zB = l740Var.b(new ms30(strV, zzbfVar.e, mapK2));
                    break;
                } catch (zzc unused4) {
                    ax60Var2.j().h.c("EES error. appId, eventName", zzoVar2.c, str6);
                }
                if (!zB) {
                    ax60Var2.j().p.a(str6, "EES was not applied to event");
                    zn60Var.U2(zzbfVar, zzoVar2);
                    return;
                }
                hys hysVar = l740Var.c;
                if (((ms30) hysVar.d).equals((ms30) hysVar.c)) {
                    zn60Var.U2(zzbfVar, zzoVar2);
                } else {
                    ax60Var2.j().p.a(str6, "EES edited event");
                    ax60.A(pe60Var);
                    zn60Var.U2(pe60.f2((ms30) l740Var.c.d), zzoVar2);
                }
                if (((ArrayList) l740Var.c.e).isEmpty()) {
                    return;
                }
                for (ms30 ms30Var : (ArrayList) l740Var.c.e) {
                    ax60Var2.j().p.a(ms30Var.a, "EES logging created event");
                    ax60.A(pe60Var);
                    zn60Var.U2(pe60.f2(ms30Var), zzoVar2);
                }
                return;
            case 23:
                zzo zzoVar3 = (zzo) this.d;
                ax60 ax60Var3 = ((zn60) this.e).b;
                ax60Var3.e0();
                zzon zzonVar = (zzon) this.c;
                if (zzonVar.b() == null) {
                    ax60Var3.s(zzonVar.c, zzoVar3);
                    return;
                } else {
                    ax60Var3.q(zzonVar, zzoVar3);
                    return;
                }
            case 24:
                rx60 rx60Var = (rx60) this.c;
                Object obj = this.d;
                Pair pair = (Pair) this.e;
                if (obj instanceof WebView) {
                    Context context3 = rx60Var.c;
                    CookieManager cookieManagerI1 = g470.A.e.i0();
                    if (cookieManagerI1 != null) {
                        zAcceptThirdPartyCookies = cookieManagerI1.acceptThirdPartyCookies((WebView) obj);
                    }
                }
                HashMap map = rx60Var.a;
                HashMap map2 = rx60Var.b;
                Boolean boolValueOf = Boolean.valueOf(zAcceptThirdPartyCookies);
                g070 g070Var = (g070) map.get(boolValueOf);
                if (g070Var != null) {
                    g470.A.getClass();
                    if (g070Var.c > System.currentTimeMillis()) {
                        rx60Var.d(g070Var, pair, true);
                        return;
                    }
                }
                List arrayList = (List) map2.get(boolValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map2.put(boolValueOf, arrayList);
                }
                arrayList.add(pair);
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                xqk xqkVar = (xqk) this.c;
                l160 l160Var = (l160) this.d;
                z270 z270Var = (z270) this.e;
                ow60 ow60Var2 = (ow60) xqkVar.j;
                g260 g260VarF = l160Var.f();
                x0 x0Var = ow60Var2.g;
                x0Var.getClass();
                k3l k3lVar = ow60Var2.d;
                k3lVar.d = o160.t(g260VarF);
                if (!g260VarF.isEmpty()) {
                    k3lVar.g = (z270) g260VarF.get(0);
                    z270Var.getClass();
                    k3lVar.h = z270Var;
                }
                if (((z270) k3lVar.f) == null) {
                    k3lVar.f = k3l.S(x0Var, (o160) k3lVar.d, (z270) k3lVar.g, (tg40) k3lVar.c);
                }
                k3lVar.U(x0Var.N1());
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Pair pair2 = (Pair) this.d;
                ((ow60) ((ws60) this.c).b.i).e(((Integer) pair2.first).intValue(), (z270) pair2.second, (w270) this.e);
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                dn60 dn60Var = ((ln60) ((wt60) this.e).c).k;
                ln60.e(dn60Var);
                dn60Var.g2();
                try {
                    URL url = (URL) this.c;
                    synchronized (e250.class) {
                    }
                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                    if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setDefaultUseCaches(false);
                    httpURLConnection.setConnectTimeout(60000);
                    httpURLConnection.setReadTimeout(61000);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoInput(true);
                    try {
                        responseCode = httpURLConnection.getResponseCode();
                        headerFields = httpURLConnection.getHeaderFields();
                        try {
                            byte[] bArrY1 = wt60.Y1(httpURLConnection);
                            httpURLConnection.disconnect();
                            e(responseCode, null, bArrY1, headerFields);
                            return;
                        } catch (IOException e3) {
                            e = e3;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            e(responseCode, e, null, headerFields);
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            e(responseCode, null, null, headerFields);
                            throw th;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        headerFields = null;
                    } catch (Throwable th4) {
                        th = th4;
                        headerFields = null;
                    }
                } catch (IOException e5) {
                    e = e5;
                    httpURLConnection = null;
                    headerFields = null;
                } catch (Throwable th5) {
                    th = th5;
                    httpURLConnection = null;
                    headerFields = null;
                }
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                c();
                return;
            default:
                zzo zzoVar4 = (zzo) this.c;
                q950 q950Var = (q950) this.d;
                ou60 ou60Var = (ou60) this.e;
                try {
                    try {
                        if (!ou60Var.K1().e2().i(xp60.ANALYTICS_STORAGE)) {
                            ou60Var.j().m.b("Analytics storage consent denied; will not get app instance id");
                            ou60Var.V1().t(null);
                            ou60Var.K1().j.t(null);
                            ou60Var.Q1().q2(null, q950Var);
                            return;
                        }
                        j660 j660Var = ou60Var.f;
                        if (j660Var == null) {
                            ou60Var.j().h.b("Failed to get app instance id");
                            ou60Var.Q1().q2(null, q950Var);
                            return;
                        }
                        String strK2 = j660Var.K2(zzoVar4);
                        if (strK2 != null) {
                            ou60Var.V1().t(strK2);
                            ou60Var.K1().j.t(strK2);
                        }
                        ou60Var.m2();
                        ou60Var.Q1().q2(strK2, q950Var);
                        return;
                    } catch (Throwable th6) {
                        ou60Var.Q1().q2(null, q950Var);
                        throw th6;
                    }
                } catch (RemoteException e6) {
                    ou60Var.j().h.a(e6, "Failed to get app instance id");
                    ou60Var.Q1().q2(null, q950Var);
                    return;
                }
        }
    }

    public /* synthetic */ c86(Context context, CloudMessage cloudMessage, CountDownLatch countDownLatch) {
        this.b = (byte) 20;
        this.d = context;
        this.c = cloudMessage;
        this.e = countDownLatch;
    }

    public /* synthetic */ c86(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ c86(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.b = b;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ c86() {
        this.b = (byte) 4;
    }

    public c86(wt60 wt60Var, String str, URL url, bm60 bm60Var) {
        this.b = (byte) 27;
        this.e = wt60Var;
        cn1.u(str);
        this.c = url;
        this.d = bm60Var;
    }

    public c86(y830 y830Var, UUID uuid) {
        this.b = (byte) 7;
        this.d = y830Var;
        this.e = uuid;
        this.c = new puv();
    }
}
