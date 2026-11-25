package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebSettings;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzeez;
import com.google.android.gms.internal.ads.zzgwz;
import com.google.android.gms.measurement.internal.zzo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y240 implements Callable {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ y240(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0373  */
    @Override // java.util.concurrent.Callable
    public final Object call() throws ExecutionException, InterruptedException, zzeez {
        om40 om40VarA;
        SharedPreferences sharedPreferences;
        sp40 sp40Var;
        int i = 0;
        byte b = 1;
        switch (this.b) {
            case 0:
                return ((a340) this.c).b((Context) this.d);
            case 1:
                k440 k440Var = (k440) this.c;
                qvy qvyVar = k440Var.j;
                if ((qvyVar != null ? (r660) qvyVar.c : k440Var.i) != null) {
                    (qvyVar != null ? (r660) qvyVar.c : k440Var.i).get();
                }
                m240 m240VarB = ((k440) this.c).b();
                if (m240VarB != null) {
                    try {
                        synchronized (((z140) this.d)) {
                            try {
                                z140 z140Var = (z140) this.d;
                                byte[] bArrC = m240VarB.c();
                                jh60 jh60Var = jh60.b;
                                si60 si60Var = si60.c;
                                z140Var.a(bArrC, jh60.c);
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    } catch (zzgwz | NullPointerException unused) {
                    }
                }
                return null;
            case 2:
                return ((e9y) this.c).getClickSignals((String) this.d);
            case 3:
                WeakHashMap weakHashMap = (WeakHashMap) ((gfz) this.c).c;
                Context context = (Context) this.d;
                pm40 pm40Var = (pm40) weakHashMap.get(context);
                if (pm40Var != null) {
                    long jLongValue = pm40Var.a + ((Long) ub40.d.e()).longValue();
                    g470.A.getClass();
                    if (jLongValue < System.currentTimeMillis()) {
                        om40VarA = new nm40(context).a();
                    } else {
                        om40VarA = new nm40(context, pm40Var.b).a();
                    }
                } else {
                    om40VarA = new nm40(context).a();
                }
                weakHashMap.put(context, new pm40(om40VarA));
                return om40VarA;
            case 4:
                return (String) ((qo40) this.c).k((Context) this.d, "getAppInstanceId");
            case 5:
                Context context2 = (Context) this.d;
                Context context3 = (Context) this.c;
                if (context2 != null) {
                    zvz.N("Attempting to read user agent from Google Play Services.");
                    sharedPreferences = context2.getSharedPreferences("admob_user_agent", 0);
                } else {
                    zvz.N("Attempting to read user agent from local cache.");
                    sharedPreferences = context3.getSharedPreferences("admob_user_agent", 0);
                    i = 1;
                }
                String string = sharedPreferences.getString("user_agent", "");
                if (TextUtils.isEmpty(string)) {
                    zvz.N("Reading user agent from WebSettings");
                    string = WebSettings.getDefaultUserAgent(context3);
                    if (i != 0) {
                        sharedPreferences.edit().putString("user_agent", string).apply();
                        zvz.N("Persisting user agent.");
                    }
                }
                return string;
            case 6:
                pb50 pb50Var = (pb50) this.c;
                ds50 ds50Var = (ds50) this.d;
                pb50Var.e.a(Boolean.TRUE);
                ds50Var.d(true);
                pb50Var.p.b(ds50Var.o());
                return null;
            case 7:
                gi40 gi40Var = (gi40) this.c;
                zzbud zzbudVar = (zzbud) this.d;
                ed50 ed50Var = (ed50) gi40Var.e;
                synchronized (ed50Var.c) {
                    try {
                        if (ed50Var.d) {
                            sp40Var = ed50Var.b;
                        } else {
                            ed50Var.d = true;
                            ed50Var.f = zzbudVar;
                            ed50Var.g.checkAvailabilityAndConnect();
                            ed50Var.b.b.k(new o340(ed50Var, (byte) 29), qp40.g);
                            jd50.b(ed50Var.i, ed50Var.b, ed50Var.j);
                            sp40Var = ed50Var.b;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return (qd50) sp40Var.b.get(((Integer) qb40.d.c.a(xa40.n5)).intValue(), TimeUnit.SECONDS);
            case 8:
                return (qd50) ((sp40) ((ed50) ((f2w) this.c).f).c((zzbud) this.d)).b.get(((Integer) qb40.d.c.a(xa40.n5)).intValue(), TimeUnit.SECONDS);
            case 9:
                cd50 cd50Var = (cd50) this.c;
                de50 de50Var = (de50) this.d;
                cd50Var.c(fa50.RENDERING_ADSTRING_TYPE2_FETCH_START);
                int i2 = -1;
                while (true) {
                    try {
                        qa40 qa40Var = xa40.N6;
                        qb40 qb40Var = qb40.d;
                        if (i >= ((Integer) qb40Var.c.a(qa40Var)).intValue()) {
                            throw new zzeez(1, "Received HTTP error code from ad server: " + i2);
                        }
                        Context context4 = cd50Var.b;
                        String str = cd50Var.c.b;
                        Binder.getCallingUid();
                        ee50 ee50VarB = new fe50(context4, str).a(de50Var);
                        int i3 = ee50VarB.a;
                        if (((Boolean) qb40Var.c.a(xa40.O6)).booleanValue()) {
                            cd50Var.i.a("fr", String.valueOf(i));
                        }
                        if (i3 == 200) {
                            cd50Var.c(fa50.RENDERING_ADSTRING_TYPE2_FETCH_END);
                            return ee50VarB.c;
                        }
                        i++;
                        i2 = i3;
                    } catch (Exception e) {
                        throw new zzeez(e.getMessage() == null ? "Fetch failed." : e.getMessage(), e);
                    }
                }
                break;
            case 10:
                ee50 ee50Var = (ee50) ((qr50) this.c).d.get();
                Object obj = ((f660) this.d).b;
                return new be50(ee50Var, ((ae50) obj).b, ((ae50) obj).a);
            case 11:
                gl50 gl50Var = hm50.k;
                JSONArray jSONArray = new JSONArray();
                for (lpi lpiVar : (ArrayList) this.c) {
                    if (((JSONObject) lpiVar.get()) != null) {
                        jSONArray.put(lpiVar.get());
                    }
                }
                if (jSONArray.length() == 0) {
                    return null;
                }
                return new gl50(jSONArray.toString(), (Bundle) this.d, b);
            case 12:
                return ((it50) this.c).d.l((String) this.d);
            case 13:
                return ((es60) this.c).j((Context) this.d);
            case 14:
                ax60 ax60Var = ((zn60) this.d).b;
                ax60Var.e0();
                vy30 vy30Var = ax60Var.d;
                ax60.A(vy30Var);
                return vy30Var.Z2((String) this.c);
            case 15:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.c;
                if (Log.isLoggable("WearableClient", 3)) {
                    Log.d("WearableClient", "processAssets: writing data to FD : ".concat(String.valueOf(parcelFileDescriptor)));
                }
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor);
                try {
                    autoCloseOutputStream.write((byte[]) this.d);
                    autoCloseOutputStream.flush();
                    if (Log.isLoggable("WearableClient", 3)) {
                        Log.d("WearableClient", "processAssets: wrote data: ".concat(String.valueOf(parcelFileDescriptor)));
                    }
                    Boolean bool = Boolean.TRUE;
                    try {
                        return bool;
                    } catch (IOException unused2) {
                        return bool;
                    }
                } catch (IOException unused3) {
                    Log.w("WearableClient", "processAssets: writing data failed: ".concat(String.valueOf(parcelFileDescriptor)));
                    try {
                        break;
                    } catch (IOException unused4) {
                    }
                    return Boolean.FALSE;
                } finally {
                    try {
                        if (Log.isLoggable("WearableClient", 3)) {
                            Log.d("WearableClient", "processAssets: closing: ".concat(String.valueOf(parcelFileDescriptor)));
                        }
                        autoCloseOutputStream.close();
                        break;
                    } catch (IOException unused5) {
                    }
                }
            case 16:
                rp50 rp50Var = m170.l;
                String absolutePath = ((Context) this.d).getDatabasePath("com.google.android.gms.ads.db").getAbsolutePath();
                WebSettings webSettings = (WebSettings) this.c;
                webSettings.setDatabasePath(absolutePath);
                webSettings.setDatabaseEnabled(true);
                webSettings.setDomStorageEnabled(true);
                webSettings.setDisplayZoomControls(false);
                webSettings.setBuiltInZoomControls(true);
                webSettings.setSupportZoom(true);
                if (((Boolean) qb40.d.c.a(xa40.M0)).booleanValue()) {
                    webSettings.setTextZoom(100);
                }
                webSettings.setAllowContentAccess(false);
                return Boolean.TRUE;
            default:
                ax60 ax60Var2 = (ax60) this.d;
                zzo zzoVar = (zzo) this.c;
                String str2 = zzoVar.b;
                cn1.x(str2);
                zp60 zp60VarJ = ax60Var2.J(str2);
                xp60 xp60Var = xp60.ANALYTICS_STORAGE;
                if (zp60VarJ.i(xp60Var) && zp60.d(100, zzoVar.w).i(xp60Var)) {
                    return ax60Var2.i(zzoVar).g();
                }
                ax60Var2.j().p.b("Analytics storage consent denied. Returning null app instance id");
                return null;
        }
    }

    public /* synthetic */ y240(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }
}
