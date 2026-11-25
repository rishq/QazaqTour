package defpackage;

import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a470 {
    public final int a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final Map e;
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();
    public final sa50 h;
    public ConcurrentHashMap i;

    public a470(sa50 sa50Var) {
        this.h = sa50Var;
        qa40 qa40Var = xa40.z6;
        qb40 qb40Var = qb40.d;
        this.a = ((Integer) qb40Var.c.a(qa40Var)).intValue();
        qa40 qa40Var2 = xa40.A6;
        wa40 wa40Var = qb40Var.c;
        this.b = ((Long) wa40Var.a(qa40Var2)).longValue();
        this.c = ((Boolean) wa40Var.a(xa40.E6)).booleanValue();
        this.d = ((Boolean) wa40Var.a(xa40.D6)).booleanValue();
        this.e = Collections.synchronizedMap(new b270(this));
    }

    public final synchronized String a(String str, ia50 ia50Var) {
        h370 h370Var = (h370) this.e.get(str);
        ia50Var.a.put("request_id", str);
        ConcurrentHashMap concurrentHashMap = ia50Var.a;
        if (h370Var == null) {
            concurrentHashMap.put("mhit", "false");
            return null;
        }
        concurrentHashMap.put("mhit", "true");
        return h370Var.b;
    }

    public final synchronized void b(String str, String str2, ia50 ia50Var) {
        g470.A.getClass();
        this.e.put(str, new h370(Long.valueOf(System.currentTimeMillis()), str2, new HashSet()));
        e();
        c(ia50Var);
    }

    public final synchronized void c(ia50 ia50Var) throws Throwable {
        try {
            try {
                if (this.c) {
                    ArrayDeque arrayDeque = this.g;
                    ArrayDeque arrayDequeClone = arrayDeque.clone();
                    arrayDeque.clear();
                    ArrayDeque arrayDeque2 = this.f;
                    ArrayDeque arrayDequeClone2 = arrayDeque2.clone();
                    arrayDeque2.clear();
                    qp40.a.execute(new hb4(this, ia50Var, arrayDequeClone, false, arrayDequeClone2, (byte) 19));
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void d(ia50 ia50Var, ArrayDeque arrayDeque, String str) {
        Pair pair;
        while (!arrayDeque.isEmpty()) {
            Pair pair2 = (Pair) arrayDeque.poll();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(ia50Var.a);
            this.i = concurrentHashMap;
            concurrentHashMap.put("action", "ev");
            this.i.put("e_r", str);
            this.i.put("e_id", (String) pair2.first);
            if (this.d) {
                try {
                    JSONObject jSONObject = new JSONObject((String) pair2.second);
                    pair = new Pair(p2j.P(jSONObject.getJSONObject("extras").getString("query_info_type")), jSONObject.getString("request_agent"));
                } catch (JSONException unused) {
                    pair = new Pair("", "");
                }
                ConcurrentHashMap concurrentHashMap2 = this.i;
                String str2 = (String) pair.first;
                if (!TextUtils.isEmpty(str2)) {
                    concurrentHashMap2.put("e_type", str2);
                }
                ConcurrentHashMap concurrentHashMap3 = this.i;
                String str3 = (String) pair.second;
                if (!TextUtils.isEmpty(str3)) {
                    concurrentHashMap3.put("e_agent", str3);
                }
            }
            this.h.b(this.i, false);
        }
    }

    public final synchronized void e() {
        try {
            g470.A.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                Iterator it = this.e.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (jCurrentTimeMillis - ((h370) entry.getValue()).a.longValue() <= this.b) {
                        break;
                    }
                    this.g.add(new Pair((String) entry.getKey(), ((h370) entry.getValue()).b));
                    it.remove();
                }
            } catch (ConcurrentModificationException e) {
                g470.A.g.h("QueryJsonMap.removeExpiredEntries", e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
