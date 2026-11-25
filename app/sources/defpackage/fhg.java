package defpackage;

import android.content.Context;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fhg {
    public static fhg u;
    public final Context a;
    public final Object b;
    public final Class c;
    public final Class d;
    public final Class e;
    public final Class f;
    public final Class g;
    public final Class h;
    public final Class i;
    public final Method j;
    public final Method k;
    public final Method l;
    public final Method m;
    public final Method n;
    public final Method o;
    public final Method p;
    public final jhg q;
    public final CopyOnWriteArraySet r = new CopyOnWriteArraySet();
    public static final vo5 s = new vo5();
    public static final AtomicBoolean t = new AtomicBoolean(false);
    public static final AtomicBoolean v = new AtomicBoolean(false);
    public static final ConcurrentHashMap w = new ConcurrentHashMap();
    public static final ConcurrentHashMap x = new ConcurrentHashMap();

    public fhg(Context context, Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, jhg jhgVar) {
        this.a = context;
        this.b = obj;
        this.c = cls;
        this.d = cls2;
        this.e = cls3;
        this.f = cls4;
        this.g = cls5;
        this.h = cls6;
        this.i = cls7;
        this.j = method;
        this.k = method2;
        this.l = method3;
        this.m = method4;
        this.n = method5;
        this.o = method6;
        this.p = method7;
        this.q = jhgVar;
    }

    public static final fhg a() {
        if (qp6.a.contains(fhg.class)) {
            return null;
        }
        try {
            return u;
        } catch (Throwable th) {
            qp6.a(fhg.class, th);
            return null;
        }
    }

    public static final ConcurrentHashMap b() {
        if (qp6.a.contains(fhg.class)) {
            return null;
        }
        try {
            return w;
        } catch (Throwable th) {
            qp6.a(fhg.class, th);
            return null;
        }
    }

    public static final AtomicBoolean c() {
        if (qp6.a.contains(fhg.class)) {
            return null;
        }
        try {
            return v;
        } catch (Throwable th) {
            qp6.a(fhg.class, th);
            return null;
        }
    }

    public final void d(n nVar) {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            Object objS0 = khg.s0(this.d, khg.s0(this.c, this.b, this.j, "inapp"), this.k, new Object[0]);
            List list = objS0 instanceof List ? (List) objS0 : null;
            if (list == null) {
                return;
            }
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object objS1 = khg.s0(this.e, it.next(), this.l, new Object[0]);
                    String str = objS1 instanceof String ? (String) objS1 : null;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("productId")) {
                            String string = jSONObject.getString("productId");
                            arrayList.add(string);
                            ConcurrentHashMap concurrentHashMap = w;
                            string.getClass();
                            concurrentHashMap.put(string, jSONObject);
                        }
                    }
                }
                f(arrayList, nVar);
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final void e(om8 om8Var) {
        Class cls = this.i;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new ehg(this, om8Var, (byte) 0));
            objNewProxyInstance.getClass();
            khg.s0(this.c, this.b, this.p, "inapp", objNewProxyInstance);
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final void f(ArrayList arrayList, Runnable runnable) {
        Class cls = this.h;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new ehg(this, runnable, (byte) 1));
            objNewProxyInstance.getClass();
            Object objA = this.q.a(arrayList);
            khg.s0(this.c, this.b, this.o, objA, objNewProxyInstance);
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final void g() {
        Method methodP0;
        Class cls = this.c;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            Class clsK0 = khg.k0("com.android.billingclient.api.BillingClientStateListener");
            if (clsK0 == null || (methodP0 = khg.p0(cls, "startConnection", clsK0)) == null) {
                return;
            }
            Object objNewProxyInstance = Proxy.newProxyInstance(clsK0.getClassLoader(), new Class[]{clsK0}, new dhg((byte) 0));
            objNewProxyInstance.getClass();
            khg.s0(cls, this.b, methodP0, objNewProxyInstance);
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }
}
