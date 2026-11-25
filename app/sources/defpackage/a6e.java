package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.webkit.CookieManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import androidx.appcompat.widget.a;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import co.datadome.sdk.DataDomeUtils;
import co.datadome.sdk.d;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.google.android.gms.ads.internal.util.client.zzr;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.internal.ads.zzbub;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a6e implements Runnable {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ a6e(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        MediaFormat format;
        eq40 eq40Var = (eq40) this.d;
        pt40 pt40Var = eq40Var.d;
        MediaPlayer mediaPlayer = (MediaPlayer) this.c;
        if (((Boolean) qb40.d.c.a(xa40.P1)).booleanValue() && pt40Var != null && mediaPlayer != null) {
            try {
                MediaPlayer.TrackInfo[] trackInfo = mediaPlayer.getTrackInfo();
                if (trackInfo != null) {
                    HashMap map = new HashMap();
                    for (MediaPlayer.TrackInfo trackInfo2 : trackInfo) {
                        if (trackInfo2 != null) {
                            int trackType = trackInfo2.getTrackType();
                            if (trackType == 1) {
                                MediaFormat format2 = trackInfo2.getFormat();
                                if (format2 != null) {
                                    if (format2.containsKey("frame-rate")) {
                                        try {
                                            map.put("frameRate", String.valueOf(format2.getFloat("frame-rate")));
                                        } catch (ClassCastException unused) {
                                            map.put("frameRate", String.valueOf(format2.getInteger("frame-rate")));
                                        }
                                    }
                                    if (format2.containsKey("bitrate")) {
                                        Integer numValueOf = Integer.valueOf(format2.getInteger("bitrate"));
                                        eq40Var.s = numValueOf;
                                        map.put("bitRate", String.valueOf(numValueOf));
                                    }
                                    if (format2.containsKey("width") && format2.containsKey("height")) {
                                        map.put("resolution", format2.getInteger("width") + "x" + format2.getInteger("height"));
                                    }
                                    if (format2.containsKey("mime")) {
                                        map.put("videoMime", format2.getString("mime"));
                                    }
                                    if (Build.VERSION.SDK_INT >= 30 && format2.containsKey("codecs-string")) {
                                        map.put("videoCodec", format2.getString("codecs-string"));
                                    }
                                }
                            } else if (trackType == 2 && (format = trackInfo2.getFormat()) != null) {
                                if (format.containsKey("mime")) {
                                    map.put("audioMime", format.getString("mime"));
                                }
                                if (Build.VERSION.SDK_INT >= 30 && format.containsKey("codecs-string")) {
                                    map.put("audioCodec", format.getString("codecs-string"));
                                }
                            }
                        }
                    }
                    if (!map.isEmpty()) {
                        pt40Var.c("onMetadataEvent", map);
                    }
                }
            } catch (RuntimeException e) {
                g470.A.g.h("AdMediaPlayerView.reportMetadata", e);
            }
        }
        iq40 iq40Var = eq40Var.q;
        if (iq40Var != null) {
            iq40Var.g();
        }
    }

    private final void b() {
        ut40 ut40Var = (ut40) this.c;
        ut40Var.b.c("pubVideoCmd", (HashMap) this.d);
    }

    private final void c() {
        qp40.f.execute(new d660((qv40) this.c, (Runnable) this.d, (byte) 28));
    }

    private final void d() {
        ((gt40) this.c).n("AFMA_updateActiveView", (JSONObject) this.d);
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        bzk bzkVar;
        String string;
        IOException iOException;
        Throwable th;
        Throwable th2 = null;
        dataOutputStream = null;
        dataOutputStream = null;
        DataOutputStream dataOutputStream = null;
        fu40 du40Var = null;
        th2 = null;
        switch (this.b) {
            case 0:
                s5e s5eVar = (s5e) this.d;
                Future future = (Future) this.c;
                if (future instanceof g3) {
                    g3 g3Var = (g3) future;
                    if (g3Var instanceof b3) {
                        Object obj = g3Var.b;
                        if (obj instanceof r2) {
                            th2 = ((r2) obj).a;
                        }
                    }
                    if (th2 != null) {
                        s5eVar.onFailure(th2);
                        return;
                    }
                }
                try {
                    if (!future.isDone()) {
                        throw new IllegalStateException(mcj.Z("Future was expected to be done: %s", future));
                    }
                    s5eVar.onSuccess(pgj.I(future));
                    return;
                } catch (ExecutionException e) {
                    s5eVar.onFailure(e.getCause());
                    return;
                } catch (Throwable th3) {
                    s5eVar.onFailure(th3);
                    return;
                }
            case 1:
                jc jcVar = (jc) this.c;
                a aVar = (a) this.d;
                dzk dzkVar = aVar.d;
                if (dzkVar != null && (bzkVar = dzkVar.e) != null) {
                    bzkVar.j(dzkVar);
                }
                View view = (View) aVar.i;
                if (view != null && view.getWindowToken() != null) {
                    if (jcVar.c()) {
                        aVar.u = jcVar;
                    } else if (jcVar.e != null) {
                        jcVar.g(0, 0, false, false);
                        aVar.u = jcVar;
                    }
                }
                aVar.w = null;
                return;
            case 2:
                s72 s72Var = (s72) this.d;
                t72 t72Var = (t72) s72Var.f;
                if (t72Var.g == s72Var.c) {
                    ArrayList arrayList = (ArrayList) s72Var.e;
                    ke9 ke9Var = (ke9) this.c;
                    t72Var.e = arrayList;
                    t72Var.f = Collections.unmodifiableList(arrayList);
                    ke9Var.b(t72Var.a);
                    t72Var.a();
                    return;
                }
                return;
            case 3:
                EditText editText = (EditText) this.c;
                dp4 dp4Var = (dp4) ((ap4) this.d).b;
                editText.removeTextChangedListener(dp4Var.e);
                dp4Var.d(true);
                return;
            case 4:
                eo8 eo8Var = (eo8) this.d;
                ArrayList<do8> arrayList2 = (ArrayList) this.c;
                for (do8 do8Var : arrayList2) {
                    h hVar = do8Var.a;
                    int i = do8Var.b;
                    int i2 = do8Var.c;
                    int i3 = do8Var.d;
                    int i4 = do8Var.e;
                    eo8Var.getClass();
                    View view2 = hVar.itemView;
                    int i5 = i3 - i;
                    int i6 = i4 - i2;
                    if (i5 != 0) {
                        view2.animate().translationX(0.0f);
                    }
                    if (i6 != 0) {
                        view2.animate().translationY(0.0f);
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    eo8Var.p.add(hVar);
                    viewPropertyAnimatorAnimate.setDuration(eo8Var.e).setListener(new ao8(eo8Var, hVar, i5, view2, i6, viewPropertyAnimatorAnimate)).start();
                }
                arrayList2.clear();
                eo8Var.m.remove(arrayList2);
                return;
            case 5:
                boolean zIsPopupShowing = ((AutoCompleteTextView) this.c).isPopupShowing();
                mu9 mu9Var = (mu9) ((ju9) this.d).c;
                mu9Var.g(zIsPopupShowing);
                mu9Var.l = zIsPopupShowing;
                return;
            case 6:
                tfw tfwVar = (tfw) this.c;
                tfwVar.b.a();
                synchronized (tfwVar.c) {
                    synchronized (((koa) this.d)) {
                        try {
                            if (((koa) this.d).b.c.contains(new ioa((tfw) this.c, yqk.m))) {
                                ((koa) this.d).s.a();
                                koa koaVar = (koa) this.d;
                                tfw tfwVar2 = (tfw) this.c;
                                koaVar.getClass();
                                try {
                                    tfwVar2.i(koaVar.s, koaVar.o);
                                    ((koa) this.d).g((tfw) this.c);
                                } catch (Throwable th4) {
                                    throw new lw3(th4);
                                }
                            }
                            ((koa) this.d).c();
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
                return;
            case 7:
                if (((h0f) this.d).c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.c).run();
                    return;
                } catch (Throwable th6) {
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        Log.e("GlideExecutor", "Request threw uncaught throwable", th6);
                        return;
                    }
                    return;
                }
            case 8:
                synchronized (((hri) this.d).d) {
                    try {
                        Object objApply = ((hri) this.d).e.apply(this.c);
                        hri hriVar = (hri) this.d;
                        Object obj2 = hriVar.b;
                        if (obj2 == null && objApply != null) {
                            hriVar.b = objApply;
                            hriVar.f.i(objApply);
                        } else if (obj2 != null && !obj2.equals(objApply)) {
                            hri hriVar2 = (hri) this.d;
                            hriVar2.b = objApply;
                            hriVar2.f.i(objApply);
                        }
                    } catch (Throwable th7) {
                        throw th7;
                    }
                    break;
                }
                return;
            case 9:
                umk umkVar = (umk) this.d;
                pvu pvuVar = (pvu) umkVar.e;
                try {
                    ((mzn) umkVar.c).onError((Throwable) this.c);
                    return;
                } finally {
                    pvuVar.dispose();
                }
            case 10:
                ((EditText) this.c).removeTextChangedListener(((kqp) ((ap4) this.d).b).e);
                return;
            case 11:
                RecyclerView recyclerView = (RecyclerView) this.c;
                recyclerView.getClass();
                jew jewVar = (jew) this.d;
                a3j.J(recyclerView, (r2j.H(jewVar.f) + r2j.H(jewVar.e)) - 1, 1);
                return;
            case 12:
                lpi lpiVar = (lpi) this.c;
                boolean zIsCancelled = lpiVar.isCancelled();
                d74 d74Var = (d74) this.d;
                if (zIsCancelled) {
                    d74Var.cancel(null);
                    return;
                }
                try {
                    ect ectVar = gct.c;
                    d74Var.resumeWith(pgj.I(lpiVar));
                    return;
                } catch (ExecutionException e2) {
                    ect ectVar2 = gct.c;
                    Throwable cause = e2.getCause();
                    cause.getClass();
                    d74Var.resumeWith(new fct(cause));
                    return;
                }
            case 13:
                ((m7i) this.c).c((k730) this.d);
                return;
            case 14:
                d dVar = (d) this.d;
                try {
                    try {
                        Log.i("DataDome", "Logging events");
                        t2o t2oVar = new t2o();
                        t2oVar.c(1L, TimeUnit.SECONDS);
                        int iNextInt = new Random().nextInt(1000);
                        gi30 gi30Var = new gi30();
                        gi30Var.a = iNextInt;
                        if (iNextInt > 0) {
                            TrafficStats.setThreadStatsTag(iNextInt);
                        }
                        t2oVar.d.add(gi30Var);
                        OkHttpClient okHttpClientB = t2oVar.b();
                        m6t m6tVar = new m6t();
                        m6tVar.f("POST", ((sl30) this.c).a());
                        m6tVar.h("https://api-sdk.datadome.co/sdk/");
                        kbt kbtVarExecute = FirebasePerfOkHttpClient.execute(okHttpClientB.newCall(m6tVar.b()));
                        try {
                            int i7 = kbtVarExecute.e;
                            pbt pbtVar = kbtVarExecute.h;
                            if (i7 != 200 || pbtVar == null) {
                                kbtVarExecute.close();
                                el30.a().c = new Date();
                                rj30.a("Failed sending tracking payload " + pbtVar);
                                rj30.a("Failed sending tracking payload with code " + kbtVarExecute.e);
                            } else {
                                LinkedHashMap linkedHashMapA = rzi.A(pbtVar.string());
                                String str = (String) linkedHashMapA.get("cookie");
                                if (TextUtils.isEmpty(str)) {
                                    StringBuilder sb = new StringBuilder("Send tracking payload failed\ncause: ");
                                    sb.append(linkedHashMapA.containsKey("body") ? (String) linkedHashMapA.get("body") : "Unknown error");
                                    Log.e("DataDome", sb.toString());
                                } else {
                                    d dVar2 = (d) dVar.i.get();
                                    if (dVar2 != null) {
                                        rj30.a("Store new payload cookie: " + str);
                                        Objects.requireNonNull(str);
                                        dVar2.j(str);
                                        String str2 = dVar.j;
                                        if (!TextUtils.isEmpty(str2)) {
                                            Boolean boolIsValidCookie = DataDomeUtils.isValidCookie(str);
                                            boolIsValidCookie.getClass();
                                            if (boolIsValidCookie.booleanValue()) {
                                                try {
                                                    CookieManager.getInstance().setCookie(str2, str);
                                                } catch (Exception e3) {
                                                    Log.e("DataDome", "Failed to sync cookie to WebView:", e3);
                                                }
                                            }
                                        }
                                    }
                                    el30.a().c = new Date();
                                    d.z.clear();
                                }
                            }
                            kbtVarExecute.close();
                            break;
                        } catch (Throwable th8) {
                            if (kbtVarExecute == null) {
                                throw th8;
                            }
                            try {
                                kbtVarExecute.close();
                                throw th8;
                            } catch (Throwable th9) {
                                th8.addSuppressed(th9);
                                throw th8;
                            }
                        }
                    } catch (Exception e4) {
                        Log.e("DataDome", "Event Tracker", e4);
                    }
                    ((AtomicBoolean) el30.a().d).set(false);
                    return;
                } catch (Throwable th10) {
                    ((AtomicBoolean) el30.a().d).set(false);
                    throw th10;
                }
            case 15:
                bp30 bp30Var = (bp30) this.d;
                if (bp30Var.c) {
                    yo30 yo30Var = (yo30) this.c;
                    ConnectionResult connectionResult = yo30Var.b;
                    if (connectionResult.c != 0 && connectionResult.d != null) {
                        g8i g8iVar = bp30Var.b;
                        Activity activityA = bp30Var.a();
                        PendingIntent pendingIntent = connectionResult.d;
                        cn1.x(pendingIntent);
                        int i8 = yo30Var.a;
                        int i9 = GoogleApiActivity.c;
                        Intent intent = new Intent(activityA, (Class<?>) GoogleApiActivity.class);
                        intent.putExtra("pending_intent", pendingIntent);
                        intent.putExtra("failing_client_id", i8);
                        intent.putExtra("notify_manager", false);
                        g8iVar.startActivityForResult(intent, 1);
                        return;
                    }
                    Activity activityA2 = bp30Var.a();
                    int i10 = connectionResult.c;
                    GoogleApiAvailability googleApiAvailability = bp30Var.f;
                    if (googleApiAvailability.getErrorResolutionIntent(activityA2, i10, null) != null) {
                        googleApiAvailability.zab(bp30Var.a(), bp30Var.b, connectionResult.c, 2, bp30Var);
                        return;
                    } else {
                        if (connectionResult.c == 18) {
                            googleApiAvailability.zag(bp30Var.a().getApplicationContext(), new zo30(this, googleApiAvailability.zaf(bp30Var.a(), bp30Var)));
                            return;
                        }
                        int i11 = yo30Var.a;
                        bp30Var.d.set(null);
                        bp30Var.j(connectionResult, i11);
                        return;
                    }
                }
                return;
            case 16:
                ir30 ir30Var = (ir30) this.c;
                gs40 gs40Var = (gs40) this.d;
                int i12 = vi50.a;
                q7c q7cVar = ir30Var.b.b.n;
                q7cVar.i(25, new vp40((Object) gs40Var, (byte) 15));
                q7cVar.h();
                return;
            case 17:
                ua3 ua3Var = (ua3) this.c;
                zxm zxmVar = (zxm) this.d;
                do60 do60Var = do60.EXECUTE_ASYNC_TIMEOUT;
                db3 db3Var = cw40.k;
                ua3Var.z(do60Var, 13, db3Var);
                zxmVar.Q(db3Var, null);
                return;
            case 18:
                AdManagerAdView adManagerAdView = (AdManagerAdView) this.c;
                oo ooVar = (oo) this.d;
                int i13 = AdManagerAdView.c;
                try {
                    adManagerAdView.b.p(ooVar.a);
                    return;
                } catch (IllegalStateException e5) {
                    vl40.e(adManagerAdView.getContext()).c("AdManagerAdView.loadAd", e5);
                    return;
                }
            case 19:
                mh40 mh40Var = (mh40) this.c;
                bg40 bg40Var = (bg40) this.d;
                c740 c740Var = mh40Var.b;
                String str3 = mh40Var.d;
                c740Var.getClass();
                if (TextUtils.isEmpty(str3) || c740Var.b()) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("params", bg40Var.a);
                    jSONObject2.put("signal_dictionary", ua40.f.a.h(bg40Var.f));
                    jSONObject.put("sr", jSONObject2);
                    String str4 = bg40Var.c;
                    if (TextUtils.isEmpty(str4)) {
                        string = "";
                    } else {
                        jSONObject.put("rs", Base64.encodeToString(c740.a(str4).getBytes(StandardCharsets.UTF_8), 10));
                        g470.A.getClass();
                        jSONObject.put("ts_ms", System.currentTimeMillis());
                        string = jSONObject.toString();
                    }
                } catch (JSONException e6) {
                    g470.A.g.h("DiskCachingManager.createStringToWrite", e6);
                }
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                r350 r350Var = c740Var.b;
                r350Var.e();
                synchronized (r350Var.d) {
                    r350Var.b.putString(str3, string).commit();
                    break;
                }
                return;
            case 20:
                ((hh40) this.c).b.loadData((String) this.d, "text/html", "UTF-8");
                return;
            case 21:
                Context context = (Context) this.c;
                xa40.a(context);
                qa40 qa40Var = xa40.x0;
                qb40 qb40Var = qb40.d;
                wa40 wa40Var = qb40Var.c;
                wa40 wa40Var2 = qb40Var.c;
                if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("measurementEnabled", ((Boolean) wa40Var2.a(xa40.m0)).booleanValue());
                if (((Boolean) wa40Var2.a(xa40.t0)).booleanValue()) {
                    bundle.putString("ad_storage", "denied");
                    bundle.putString("analytics_storage", "denied");
                }
                s0f s0fVar = je50.e(context, "FA-Ads", "am", (String) this.d, bundle).d;
                try {
                    try {
                        try {
                            IBinder iBinderB = zs40.d(context).b("com.google.android.gms.ads.measurement.DynamiteMeasurementManager");
                            int i14 = eu40.b;
                            if (iBinderB != null) {
                                IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.measurement.IMeasurementManager");
                                du40Var = iInterfaceQueryLocalInterface instanceof fu40 ? (fu40) iInterfaceQueryLocalInterface : new du40(iBinderB, "com.google.android.gms.ads.measurement.IMeasurementManager", (byte) 3);
                            }
                            ngn ngnVar = new ngn(context);
                            ig40 ig40Var = new ig40(s0fVar);
                            du40 du40Var2 = (du40) du40Var;
                            Parcel parcelL0 = du40Var2.l0();
                            m540.e(parcelL0, ngnVar);
                            m540.e(parcelL0, ig40Var);
                            du40Var2.E1(2, parcelL0);
                            return;
                        } catch (Exception e7) {
                            throw new zzr(e7);
                        }
                    } catch (RemoteException e8) {
                        e = e8;
                        zvz.Y("#007 Could not call remote method.", e);
                        return;
                    } catch (NullPointerException e9) {
                        e = e9;
                        zvz.Y("#007 Could not call remote method.", e);
                        return;
                    }
                } catch (RemoteException | zzr | NullPointerException e10) {
                    e = e10;
                }
                break;
            case 22:
                ((e9y) ((jb40) this.c).c).b.evaluateJavascript((String) this.d, null);
                return;
            case 23:
                Parcelable.Creator<zzbub> creator = zzbub.CREATOR;
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = (ParcelFileDescriptor.AutoCloseOutputStream) this.c;
                byte[] bArr = (byte[]) this.d;
                try {
                    try {
                        DataOutputStream dataOutputStream2 = new DataOutputStream(autoCloseOutputStream);
                        try {
                            dataOutputStream2.writeInt(bArr.length);
                            dataOutputStream2.write(bArr);
                            kf60.w(dataOutputStream2);
                        } catch (IOException e11) {
                            iOException = e11;
                            dataOutputStream = dataOutputStream2;
                            zvz.U("Error transporting the ad response", iOException);
                            g470.A.g.h("LargeParcelTeleporter.pipeData.1", iOException);
                            if (dataOutputStream == null) {
                                kf60.w(autoCloseOutputStream);
                            } else {
                                kf60.w(dataOutputStream);
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            dataOutputStream = dataOutputStream2;
                            if (dataOutputStream == null) {
                                kf60.w(autoCloseOutputStream);
                                throw th;
                            }
                            kf60.w(dataOutputStream);
                            throw th;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                    }
                } catch (IOException e12) {
                    iOException = e12;
                }
                return;
            case 24:
                a();
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                AtomicInteger atomicInteger = ts40.v;
                ((gt40) this.c).c("onGcacheInfoEvent", (HashMap) this.d);
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                b();
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                c();
                return;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                d();
                return;
            default:
                ((x550) this.c).n((c750) this.d);
                return;
        }
    }

    public String toString() {
        switch (this.b) {
            case 0:
                vge vgeVar = new vge(a6e.class.getSimpleName(), (byte) 18);
                s5e s5eVar = (s5e) this.d;
                ijc ijcVar = new ijc();
                ((ijc) vgeVar.e).c = ijcVar;
                vgeVar.e = ijcVar;
                ijcVar.b = s5eVar;
                return vgeVar.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a6e(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }
}
