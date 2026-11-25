package defpackage;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jhg {
    public static jhg g;
    public static final AtomicBoolean h = new AtomicBoolean(false);
    public final Class a;
    public final Class b;
    public final Method c;
    public final Method d;
    public final Method e;
    public final Method f;

    public jhg(Class cls, Class cls2, Method method, Method method2, Method method3, Method method4) {
        this.a = cls;
        this.b = cls2;
        this.c = method;
        this.d = method2;
        this.e = method3;
        this.f = method4;
    }

    public final Object a(ArrayList arrayList) {
        Object objS0;
        Object objS1;
        Class cls = this.b;
        if (!qp6.a.contains(this)) {
            try {
                Object objS2 = khg.s0(this.a, null, this.c, new Object[0]);
                if (objS2 != null && (objS0 = khg.s0(cls, objS2, this.d, "inapp")) != null && (objS1 = khg.s0(cls, objS0, this.e, arrayList)) != null) {
                    return khg.s0(cls, objS1, this.f, new Object[0]);
                }
            } catch (Throwable th) {
                qp6.a(this, th);
                return null;
            }
        }
        return null;
    }
}
