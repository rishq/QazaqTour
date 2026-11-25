package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import ch.qos.logback.core.joran.action.ActionConst;
import com.google.android.gms.ads.internal.client.zzfq;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rt50 {
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ut50 c;
    public final qt50 d;
    public final Context e;
    public volatile ConnectivityManager f;
    public final vl8 g;
    public AtomicInteger h;

    public rt50(ut50 ut50Var, qt50 qt50Var, Context context, vl8 vl8Var) {
        this.c = ut50Var;
        this.d = qt50Var;
        this.e = context;
        this.g = vl8Var;
    }

    public static String a(String str, jo joVar) {
        return d6e.o(str, "#", joVar == null ? ActionConst.NULL : joVar.name());
    }

    public final synchronized kt50 b(String str, jo joVar) {
        return (kt50) this.a.get(a(str, joVar));
    }

    public final synchronized Object c(Class cls, String str, jo joVar) {
        Class cls2;
        Object objCast;
        this.g.getClass();
        this.d.f(joVar, "poll_ad", "ppac_ts", System.currentTimeMillis(), null);
        kt50 kt50VarB = b(str, joVar);
        if (kt50VarB == null) {
            return null;
        }
        try {
            String strG = kt50VarB.g();
            Object objF = kt50VarB.f();
            if (objF == null) {
                cls2 = cls;
                objCast = null;
            } else {
                cls2 = cls;
                try {
                    objCast = cls2.cast(objF);
                } catch (ClassCastException e) {
                    e = e;
                    g470.A.g.h("PreloadAdManager.pollAd", e);
                    zvz.O("Unable to cast ad to the requested type:".concat(cls2.getName()), e);
                    return null;
                }
            }
            if (objCast != null) {
                qt50 qt50Var = this.d;
                this.g.getClass();
                qt50Var.f(joVar, "poll_ad", "ppla_ts", System.currentTimeMillis(), strG);
            }
            return objCast;
        } catch (ClassCastException e2) {
            e = e2;
            cls2 = cls;
        }
    }

    public final synchronized ArrayList d(List list) {
        ArrayList arrayList;
        try {
            HashSet hashSet = new HashSet();
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzfq zzfqVar = (zzfq) it.next();
                String strA = a(zzfqVar.b, jo.getAdFormat(zzfqVar.c));
                hashSet.add(strA);
                kt50 kt50Var = (kt50) this.a.get(strA);
                if (kt50Var != null) {
                    if (kt50Var.e.equals(zzfqVar)) {
                        kt50Var.j(zzfqVar.e);
                    } else {
                        this.b.put(strA, kt50Var);
                        this.a.remove(strA);
                    }
                } else if (this.b.containsKey(strA)) {
                    kt50 kt50Var2 = (kt50) this.b.get(strA);
                    if (kt50Var2.e.equals(zzfqVar)) {
                        kt50Var2.j(zzfqVar.e);
                        kt50Var2.i();
                        this.a.put(strA, kt50Var2);
                        this.b.remove(strA);
                    }
                } else {
                    arrayList.add(zzfqVar);
                }
            }
            Iterator it2 = this.a.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains((String) entry.getKey())) {
                    this.b.put((String) entry.getKey(), (kt50) entry.getValue());
                    it2.remove();
                }
            }
            Iterator it3 = this.b.entrySet().iterator();
            while (it3.hasNext()) {
                kt50 kt50Var3 = (kt50) ((Map.Entry) it3.next()).getValue();
                boolean z = false;
                kt50Var3.f.set(false);
                kt50Var3.l.set(false);
                synchronized (kt50Var3) {
                    kt50Var3.b();
                    if (!kt50Var3.h.isEmpty()) {
                        z = true;
                    }
                }
                if (!z) {
                    it3.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized void e(boolean z) {
        ConcurrentHashMap concurrentHashMap = this.a;
        try {
            if (z) {
                Iterator it = concurrentHashMap.values().iterator();
                while (it.hasNext()) {
                    ((kt50) it.next()).i();
                }
            } else {
                Iterator it2 = concurrentHashMap.values().iterator();
                while (it2.hasNext()) {
                    ((kt50) it2.next()).f.set(false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f(boolean z) {
        if (((Boolean) qb40.d.c.a(xa40.t)).booleanValue()) {
            e(z);
        }
    }

    public final synchronized boolean g(String str, jo joVar) {
        boolean z;
        String str2;
        Long lValueOf;
        boolean z2;
        try {
            this.g.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            kt50 kt50VarB = b(str, joVar);
            z = false;
            if (kt50VarB != null) {
                synchronized (kt50VarB) {
                    kt50VarB.b();
                    z2 = !kt50VarB.h.isEmpty();
                }
                if (z2) {
                    z = true;
                }
            }
            if (z) {
                this.g.getClass();
                lValueOf = Long.valueOf(System.currentTimeMillis());
                str2 = null;
            } else {
                str2 = null;
                lValueOf = null;
            }
            this.d.b(joVar, jCurrentTimeMillis, lValueOf, kt50VarB == null ? str2 : kt50VarB.g());
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }
}
