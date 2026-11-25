package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g4d {
    public final v2d a;
    public final Executor b;
    public final rq5 c;
    public final rq5 d;
    public final rq5 e;
    public final dr5 f;
    public final fr5 g;
    public final yr5 h;
    public final rt60 i;
    public final opv j;

    public g4d(v2d v2dVar, Executor executor, rq5 rq5Var, rq5 rq5Var2, rq5 rq5Var3, dr5 dr5Var, fr5 fr5Var, yr5 yr5Var, rt60 rt60Var, opv opvVar) {
        this.a = v2dVar;
        this.b = executor;
        this.c = rq5Var;
        this.d = rq5Var2;
        this.e = rq5Var3;
        this.f = dr5Var;
        this.g = fr5Var;
        this.h = yr5Var;
        this.i = rt60Var;
        this.j = opvVar;
    }

    public static ArrayList e(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    public final Task a() {
        dr5 dr5Var = this.f;
        long j = ((yr5) dr5Var.g).a.getLong("minimum_fetch_interval_in_seconds", 43200L);
        HashMap map = new HashMap((Map) dr5Var.h);
        map.put("X-Firebase-RC-Fetch-Type", cr5.BASE.b.concat("/1"));
        return ((rq5) dr5Var.e).b().continueWithTask((Executor) dr5Var.c, new zq5(dr5Var, j, map)).onSuccessTask(h3d.INSTANCE, new rbc((byte) 12)).onSuccessTask(this.b, new e4d(this));
    }

    public final HashMap b() {
        m4d m4dVar;
        HashSet<String> hashSet = new HashSet();
        fr5 fr5Var = this.g;
        rq5 rq5Var = fr5Var.c;
        hashSet.addAll(fr5.b(rq5Var));
        rq5 rq5Var2 = fr5Var.d;
        hashSet.addAll(fr5.b(rq5Var2));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            String strC = fr5.c(rq5Var, str);
            if (strC != null) {
                fr5Var.a(str, rq5Var.c());
                m4dVar = new m4d(strC, 2);
            } else {
                String strC2 = fr5.c(rq5Var2, str);
                if (strC2 != null) {
                    m4dVar = new m4d(strC2, 1);
                } else {
                    fr5.d(str, "FirebaseRemoteConfigValue");
                    m4dVar = new m4d("", 0);
                }
            }
            map.put(str, m4dVar);
        }
        return map;
    }

    public final h4d c() {
        h4d h4dVar;
        yr5 yr5Var = this.h;
        synchronized (yr5Var.b) {
            try {
                yr5Var.a.getLong("last_fetch_time_in_millis", -1L);
                int i = yr5Var.a.getInt("last_fetch_status", 0);
                long j = yr5Var.a.getLong("fetch_timeout_in_seconds", 60L);
                if (j < 0) {
                    throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j)));
                }
                long j2 = yr5Var.a.getLong("minimum_fetch_interval_in_seconds", 43200L);
                if (j2 < 0) {
                    throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j2 + " is an invalid argument");
                }
                h4dVar = new h4d(i);
            } catch (Throwable th) {
                throw th;
            }
        }
        return h4dVar;
    }

    public final void d(boolean z) {
        rt60 rt60Var = this.i;
        synchronized (rt60Var) {
            ((ss5) rt60Var.d).e = z;
            if (!z) {
                synchronized (rt60Var) {
                    if (!((LinkedHashSet) rt60Var.b).isEmpty()) {
                        ((ss5) rt60Var.d).e(0L);
                    }
                }
            }
        }
    }
}
