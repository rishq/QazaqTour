package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xct implements InvocationHandler {
    public final Object[] a = new Object[0];
    public final /* synthetic */ Class b;
    public final /* synthetic */ yct c;

    public xct(yct yctVar, Class cls) {
        this.c = yctVar;
        this.b = cls;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x006a A[SYNTHETIC] */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        g5g g5gVarB;
        Object obj2;
        Class cls = this.b;
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        if (objArr == null) {
            objArr = this.a;
        }
        Object[] objArr2 = objArr;
        vs5 vs5Var = zeq.b;
        if (vs5Var.f(method)) {
            return vs5Var.e(cls, obj, method, objArr2);
        }
        yct yctVar = this.c;
        while (true) {
            Object objPutIfAbsent = yctVar.a.get(method);
            if (!(objPutIfAbsent instanceof g5g)) {
                if (objPutIfAbsent != null) {
                    synchronized (objPutIfAbsent) {
                        obj2 = yctVar.a.get(method);
                        if (obj2 == null) {
                            g5gVarB = (g5g) obj2;
                            break;
                        }
                    }
                } else {
                    Object obj3 = new Object();
                    synchronized (obj3) {
                        try {
                            objPutIfAbsent = yctVar.a.putIfAbsent(method, obj3);
                            if (objPutIfAbsent != null) {
                                synchronized (objPutIfAbsent) {
                                    try {
                                        obj2 = yctVar.a.get(method);
                                        if (obj2 == null) {
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                g5gVarB = (g5g) obj2;
                                break;
                            }
                            try {
                                g5gVarB = g5g.b(yctVar, cls, method);
                                yctVar.a.put(method, g5gVarB);
                                break;
                            } catch (Throwable th2) {
                                yctVar.a.remove(method);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            } else {
                g5gVarB = (g5g) objPutIfAbsent;
                break;
            }
        }
        return g5gVarB.a(new s2o(g5gVarB.a, obj, objArr2, g5gVarB.b, g5gVarB.c), objArr2);
    }
}
