package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ec50 {
    public final fc50 a;
    public final qc50 b;
    public final rb50 c;
    public final wb50 d;
    public final e7 e;
    public final oc50 f;
    public final to40 g;
    public final to40 h;
    public final String i;
    public final Context j;
    public final String k;
    public JSONObject p;
    public boolean s;
    public int t;
    public boolean u;
    public final HashMap l = new HashMap();
    public final HashMap m = new HashMap();
    public final HashMap n = new HashMap();
    public String o = "{}";
    public long q = Long.MAX_VALUE;
    public bc50 r = bc50.zza;
    public dc50 v = dc50.zza;
    public long w = 0;
    public String x = "";

    public ec50(fc50 fc50Var, qc50 qc50Var, rb50 rb50Var, Context context, VersionInfoParcel versionInfoParcel, wb50 wb50Var, oc50 oc50Var, to40 to40Var, to40 to40Var2, String str) {
        this.a = fc50Var;
        this.b = qc50Var;
        this.c = rb50Var;
        e7 e7Var = new e7();
        e7Var.c = "";
        e7Var.d = context;
        e7Var.e = context.getApplicationInfo();
        qa40 qa40Var = xa40.P8;
        qb40 qb40Var = qb40.d;
        e7Var.a = ((Integer) qb40Var.c.a(qa40Var)).intValue();
        e7Var.b = ((Integer) qb40Var.c.a(xa40.Q8)).intValue();
        this.e = e7Var;
        this.i = versionInfoParcel.b;
        this.k = str;
        this.d = wb50Var;
        this.f = oc50Var;
        this.g = to40Var;
        this.h = to40Var2;
        this.j = context;
        g470.A.m.g = this;
    }

    public final synchronized sp40 a(String str) {
        sp40 sp40Var;
        try {
            sp40Var = new sp40();
            if (this.m.containsKey(str)) {
                sp40Var.a((tb50) this.m.get(str));
            } else {
                if (!this.n.containsKey(str)) {
                    this.n.put(str, new ArrayList());
                }
                ((List) this.n.get(str)).add(sp40Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sp40Var;
    }

    public final synchronized void b(String str, tb50 tb50Var) {
        qa40 qa40Var = xa40.C8;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && g()) {
            if (this.t >= ((Integer) qb40Var.c.a(xa40.E8)).intValue()) {
                zvz.W("Maximum number of ad requests stored reached. Dropping the current request.");
                return;
            }
            if (!this.l.containsKey(str)) {
                this.l.put(str, new ArrayList());
            }
            this.t++;
            ((List) this.l.get(str)).add(tb50Var);
            if (((Boolean) qb40Var.c.a(xa40.a9)).booleanValue()) {
                String str2 = tb50Var.d;
                this.m.put(str2, tb50Var);
                if (this.n.containsKey(str2)) {
                    List list = (List) this.n.get(str2);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((sp40) it.next()).a(tb50Var);
                    }
                    list.clear();
                }
            }
        }
    }

    public final void c() {
        String str;
        boolean z;
        qa40 qa40Var = xa40.C8;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            if (((Boolean) qb40Var.c.a(xa40.R8)).booleanValue()) {
                mp60 mp60VarD = g470.A.g.d();
                mp60VarD.l();
                synchronized (mp60VarD.a) {
                    z = mp60VarD.y;
                }
                if (z) {
                    i();
                    return;
                }
            }
            mp60 mp60VarD2 = g470.A.g.d();
            mp60VarD2.l();
            synchronized (mp60VarD2.a) {
                str = mp60VarD2.x;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                if (new JSONObject(str).optBoolean("isTestMode", false)) {
                    i();
                }
            } catch (JSONException unused) {
            }
        }
    }

    public final synchronized void d(v750 v750Var, dc50 dc50Var) {
        if (!g()) {
            try {
                v750Var.p1(qq50.e(18, null, null));
                return;
            } catch (RemoteException unused) {
                zvz.W("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
                return;
            }
        }
        if (((Boolean) qb40.d.c.a(xa40.C8)).booleanValue()) {
            this.v = dc50Var;
            this.a.a(v750Var, new we40(this, (byte) 4), new kf40(this.f, (byte) 2), new kf40(this, (byte) 0));
            return;
        } else {
            try {
                v750Var.p1(qq50.e(1, null, null));
                return;
            } catch (RemoteException unused2) {
                zvz.W("Ad inspector had an internal error.");
                return;
            }
        }
        throw th;
    }

    public final synchronized void e(String str) {
        this.x = str;
        g470.A.g.d().b(this.x);
    }

    public final void f(boolean z) {
        if (!this.u && z) {
            i();
        }
        l(z, true);
    }

    public final synchronized boolean g() {
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.R8)).booleanValue();
        boolean z = this.s;
        if (zBooleanValue) {
            return z || g470.A.m.g();
        }
        return z;
    }

    public final synchronized JSONObject h() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            for (Map.Entry entry : this.l.entrySet()) {
                JSONArray jSONArray = new JSONArray();
                for (tb50 tb50Var : (List) entry.getValue()) {
                    if (tb50Var.f != sb50.zza) {
                        jSONArray.put(tb50Var.a());
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put((String) entry.getKey(), jSONArray);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    public final void i() {
        String str;
        String str2;
        this.u = true;
        wb50 wb50Var = this.d;
        wb50Var.getClass();
        ub50 ub50Var = new ub50(wb50Var);
        pb50 pb50Var = wb50Var.a;
        pb50Var.getClass();
        pb50Var.e.b.k(new l650(pb50Var, ub50Var, (byte) 2), pb50Var.j);
        this.a.d = this;
        this.b.f = this;
        this.c.i = this;
        this.f.g = this;
        qa40 qa40Var = xa40.f9;
        qb40 qb40Var = qb40.d;
        if (!TextUtils.isEmpty((CharSequence) qb40Var.c.a(qa40Var))) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.j);
            List listAsList = Arrays.asList(((String) qb40Var.c.a(qa40Var)).split(","));
            to40 to40Var = this.g;
            to40Var.c = listAsList;
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(to40Var);
            Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                to40Var.onSharedPreferenceChanged(defaultSharedPreferences, (String) it.next());
            }
        }
        qa40 qa40Var2 = xa40.g9;
        if (!TextUtils.isEmpty((CharSequence) qb40Var.c.a(qa40Var2))) {
            SharedPreferences sharedPreferences = this.j.getSharedPreferences("admob", 0);
            List listAsList2 = Arrays.asList(((String) qb40Var.c.a(qa40Var2)).split(","));
            to40 to40Var2 = this.h;
            to40Var2.c = listAsList2;
            sharedPreferences.registerOnSharedPreferenceChangeListener(to40Var2);
            Iterator it2 = listAsList2.iterator();
            while (it2.hasNext()) {
                to40Var2.onSharedPreferenceChanged(sharedPreferences, (String) it2.next());
            }
        }
        mp60 mp60VarD = g470.A.g.d();
        mp60VarD.l();
        synchronized (mp60VarD.a) {
            str = mp60VarD.x;
        }
        synchronized (this) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    l(jSONObject.optBoolean("isTestMode", false), false);
                    k((bc50) Enum.valueOf(bc50.class, jSONObject.optString("gesture", "NONE")), false);
                    this.o = jSONObject.optString("networkExtras", "{}");
                    this.q = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
                } catch (JSONException unused) {
                }
            }
        }
        mp60 mp60VarD2 = g470.A.g.d();
        mp60VarD2.l();
        synchronized (mp60VarD2.a) {
            str2 = mp60VarD2.A;
        }
        this.x = str2;
    }

    public final void j() {
        String string;
        mp60 mp60VarD = g470.A.g.d();
        synchronized (this) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("isTestMode", this.s);
                jSONObject.put("gesture", this.r);
                if (this.q > System.currentTimeMillis() / 1000) {
                    jSONObject.put("networkExtras", this.o);
                    jSONObject.put("networkExtrasExpirationSecs", this.q);
                }
            } catch (JSONException unused) {
            }
            string = jSONObject.toString();
        }
        if (((Boolean) qb40.d.c.a(xa40.C8)).booleanValue()) {
            mp60VarD.l();
            synchronized (mp60VarD.a) {
                try {
                    if (mp60VarD.x.equals(string)) {
                        return;
                    }
                    mp60VarD.x = string;
                    SharedPreferences.Editor editor = mp60VarD.g;
                    if (editor != null) {
                        editor.putString("inspector_info", string);
                        mp60VarD.g.apply();
                    }
                    mp60VarD.m();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized void k(bc50 bc50Var, boolean z) {
        try {
            if (this.r != bc50Var) {
                if (g()) {
                    m();
                }
                this.r = bc50Var;
                if (g()) {
                    n();
                }
                if (z) {
                    j();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:6:0x0006, B:8:0x000a, B:10:0x001c, B:15:0x0029, B:20:0x0038, B:16:0x002d, B:18:0x0033), top: B:27:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0033 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:6:0x0006, B:8:0x000a, B:10:0x001c, B:15:0x0029, B:20:0x0038, B:16:0x002d, B:18:0x0033), top: B:27:0x0001 }] */
    public final synchronized void l(boolean z, boolean z2) {
        try {
            if (this.s != z) {
                this.s = z;
                if (z) {
                    if (!((Boolean) qb40.d.c.a(xa40.R8)).booleanValue() || !g470.A.m.g()) {
                        n();
                    } else if (!g()) {
                        m();
                    }
                } else if (!g()) {
                    m();
                }
                if (z2) {
                    j();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void m() {
        SensorManager sensorManager;
        Sensor sensor;
        try {
            int iOrdinal = this.r.ordinal();
            if (iOrdinal == 1) {
                qc50 qc50Var = this.b;
                synchronized (qc50Var) {
                    try {
                        if (qc50Var.g) {
                            SensorManager sensorManager2 = qc50Var.b;
                            if (sensorManager2 != null) {
                                sensorManager2.unregisterListener(qc50Var, qc50Var.c);
                                zvz.N("Stopped listening for shake gestures.");
                            }
                            qc50Var.g = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            if (iOrdinal != 2) {
                return;
            }
            rb50 rb50Var = this.c;
            synchronized (rb50Var) {
                try {
                    if (rb50Var.j && (sensorManager = rb50Var.a) != null && (sensor = rb50Var.b) != null) {
                        sensorManager.unregisterListener(rb50Var, sensor);
                        rb50Var.j = false;
                        zvz.N("Stopped listening for flick gestures.");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        } catch (Throwable th3) {
            throw th3;
        }
        throw th3;
    }

    public final synchronized void n() {
        int iOrdinal = this.r.ordinal();
        if (iOrdinal == 1) {
            this.b.b();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.c.b();
        }
    }
}
