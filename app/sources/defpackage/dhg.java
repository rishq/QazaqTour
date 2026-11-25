package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dhg implements InvocationHandler {
    public final /* synthetic */ byte a;

    public /* synthetic */ dhg(byte b) {
        this.a = b;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        switch (this.a) {
            case 0:
                if (!qp6.a.contains(this)) {
                    try {
                        obj.getClass();
                        method.getClass();
                        if (Intrinsics.f(method.getName(), "onBillingSetupFinished")) {
                            fhg.c().set(true);
                        } else {
                            String name = method.getName();
                            name.getClass();
                            if (c.m(name, "onBillingServiceDisconnected", false)) {
                                fhg.c().set(false);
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
