package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class nb40 {
    public byte a;
    public final Object b;
    public Object c;

    public nb40() {
        this.b = Collections.synchronizedMap(new j52(0));
        this.a = (byte) 0;
    }

    public static nb40 b(long j, String str) {
        return new nb40(2, str, Long.valueOf(j));
    }

    public static nb40 d(String str, boolean z) {
        return new nb40(1, str, Boolean.valueOf(z));
    }

    public q7i a(Class cls, String str) {
        return (q7i) cls.cast(((Map) this.b).get(str));
    }

    public void c(String str, q7i q7iVar) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            k530.l(u.q(new StringBuilder(str.length() + 59), "LifecycleCallback with tag ", str, " already added to this fragment."));
            return;
        }
        map.put(str, q7iVar);
        if (this.a > 0) {
            new ap30(Looper.getMainLooper(), (byte) 2).post(new c86(this, q7iVar, str, false, (byte) 11));
        }
    }

    public Object e() {
        String str = (String) this.b;
        Object obj = this.c;
        va40 va40Var = (va40) uc40.a.get();
        if (va40Var == null) {
            if (uc40.b.get() == null) {
                return obj;
            }
            rbc.f();
            return null;
        }
        SharedPreferences sharedPreferences = va40Var.a;
        int i = this.a - 1;
        if (i == 0) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            try {
                return Boolean.valueOf(sharedPreferences.getBoolean(str, zBooleanValue));
            } catch (ClassCastException unused) {
                return Boolean.valueOf(sharedPreferences.getString(str, String.valueOf(zBooleanValue)));
            }
        }
        if (i == 1) {
            long jLongValue = ((Long) obj).longValue();
            try {
                return Long.valueOf(sharedPreferences.getLong(str, jLongValue));
            } catch (ClassCastException unused2) {
                return Long.valueOf(sharedPreferences.getInt(str, (int) jLongValue));
            }
        }
        if (i != 2) {
            return sharedPreferences.getString(str, (String) obj);
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        try {
            return Double.valueOf(sharedPreferences.getFloat(str, (float) dDoubleValue));
        } catch (ClassCastException unused3) {
            return Double.valueOf(sharedPreferences.getString(str, String.valueOf(dDoubleValue)));
        }
    }

    public void f(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((q7i) entry.getValue()).d(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public void g() {
        this.a = (byte) 2;
        Iterator it = ((Map) this.b).values().iterator();
        while (it.hasNext()) {
            ((q7i) it.next()).h();
        }
    }

    public void h() {
        this.a = (byte) 3;
        Iterator it = ((Map) this.b).values().iterator();
        while (it.hasNext()) {
            ((q7i) it.next()).f();
        }
    }

    public void i(int i, int i2, Intent intent) {
        Iterator it = ((Map) this.b).values().iterator();
        while (it.hasNext()) {
            ((q7i) it.next()).c(i, i2, intent);
        }
    }

    public void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            Bundle bundle2 = new Bundle();
            ((q7i) entry.getValue()).g(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    public void k() {
        this.a = (byte) 4;
        Iterator it = ((Map) this.b).values().iterator();
        while (it.hasNext()) {
            ((q7i) it.next()).i();
        }
    }

    public void l() {
        this.a = (byte) 5;
        Iterator it = ((Map) this.b).values().iterator();
        while (it.hasNext()) {
            ((q7i) it.next()).e();
        }
    }

    public void m() {
        Iterator it = ((Map) this.b).values().iterator();
        while (it.hasNext()) {
            ((q7i) it.next()).getClass();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nb40(int i, String str, Object obj) {
        this.b = str;
        this.c = obj;
        this.a = i;
    }
}
