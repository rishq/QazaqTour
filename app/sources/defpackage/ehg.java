package defpackage;

import android.content.Context;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ehg implements InvocationHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fhg b;
    public final Runnable c;

    public /* synthetic */ ehg(fhg fhgVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = fhgVar;
        this.c = runnable;
    }

    public void a(List list) {
        Class cls;
        Method method;
        Context context;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            for (Object obj : list) {
                try {
                    boolean zContains = qp6.a.contains(fhg.class);
                    fhg fhgVar = this.b;
                    CopyOnWriteArraySet copyOnWriteArraySet = null;
                    if (zContains) {
                        cls = null;
                    } else {
                        try {
                            cls = fhgVar.g;
                        } catch (Throwable th) {
                            qp6.a(fhg.class, th);
                            cls = null;
                        }
                    }
                    if (qp6.a.contains(fhg.class)) {
                        method = null;
                    } else {
                        try {
                            method = fhgVar.n;
                        } catch (Throwable th2) {
                            qp6.a(fhg.class, th2);
                            method = null;
                        }
                    }
                    Object objS0 = khg.s0(cls, obj, method, new Object[0]);
                    String str = objS0 instanceof String ? (String) objS0 : null;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (qp6.a.contains(fhg.class)) {
                            context = null;
                        } else {
                            try {
                                context = fhgVar.a;
                            } catch (Throwable th3) {
                                qp6.a(fhg.class, th3);
                                context = null;
                            }
                        }
                        jSONObject.put("packageName", context.getPackageName());
                        if (jSONObject.has("productId")) {
                            String string = jSONObject.getString("productId");
                            if (!qp6.a.contains(fhg.class)) {
                                try {
                                    copyOnWriteArraySet = fhgVar.r;
                                } catch (Throwable th4) {
                                    qp6.a(fhg.class, th4);
                                }
                            }
                            copyOnWriteArraySet.add(string);
                            ConcurrentHashMap concurrentHashMapB = fhg.b();
                            string.getClass();
                            concurrentHashMapB.put(string, jSONObject);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            ((om8) this.c).run();
        } catch (Throwable th5) {
            qp6.a(this, th5);
        }
    }

    public void b(List list) {
        Class cls;
        Method method;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            for (Object obj : list) {
                try {
                    boolean zContains = qp6.a.contains(fhg.class);
                    fhg fhgVar = this.b;
                    ConcurrentHashMap concurrentHashMap = null;
                    if (zContains) {
                        cls = null;
                    } else {
                        try {
                            cls = fhgVar.f;
                        } catch (Throwable th) {
                            qp6.a(fhg.class, th);
                            cls = null;
                        }
                    }
                    if (qp6.a.contains(fhg.class)) {
                        method = null;
                    } else {
                        try {
                            method = fhgVar.m;
                        } catch (Throwable th2) {
                            qp6.a(fhg.class, th2);
                            method = null;
                        }
                    }
                    Object objS0 = khg.s0(cls, obj, method, new Object[0]);
                    String str = objS0 instanceof String ? (String) objS0 : null;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("productId")) {
                            String string = jSONObject.getString("productId");
                            vo5 vo5Var = fhg.s;
                            if (!qp6.a.contains(fhg.class)) {
                                try {
                                    concurrentHashMap = fhg.x;
                                } catch (Throwable th3) {
                                    qp6.a(fhg.class, th3);
                                }
                            }
                            string.getClass();
                            concurrentHashMap.put(string, jSONObject);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            this.c.run();
        } catch (Throwable th4) {
            qp6.a(this, th4);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        switch (this.a) {
            case 0:
                if (!qp6.a.contains(this)) {
                    try {
                        obj.getClass();
                        method.getClass();
                        if (Intrinsics.f(method.getName(), "onPurchaseHistoryResponse")) {
                            Object obj2 = objArr == null ? null : objArr[1];
                            if (obj2 != null && (obj2 instanceof List)) {
                                a((List) obj2);
                            }
                        }
                    } catch (Throwable th) {
                        qp6.a(this, th);
                    }
                }
                break;
            default:
                if (!qp6.a.contains(this)) {
                    try {
                        obj.getClass();
                        method.getClass();
                        if (Intrinsics.f(method.getName(), "onSkuDetailsResponse")) {
                            Object obj3 = objArr == null ? null : objArr[1];
                            if (obj3 != null && (obj3 instanceof List)) {
                                b((List) obj3);
                            }
                        }
                    } catch (Throwable th2) {
                        qp6.a(this, th2);
                    }
                }
                break;
        }
        return null;
        return null;
    }
}
