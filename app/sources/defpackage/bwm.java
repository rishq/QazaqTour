package defpackage;

import com.google.firebase.components.DependencyException;
import com.mapbox.common.module.okhttp.NetworkUsageListener;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bwm implements oxa, ct8, nyq, x3e, s4g, ll9, z3e, ga3 {
    public final /* synthetic */ byte b;

    public /* synthetic */ bwm(byte b) {
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void i(int i, String str, Object obj) {
        throw new IllegalArgumentException(str + obj + ((char) i));
    }

    public static /* synthetic */ void j(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void k(Object obj, Object obj2, int i, Object obj3) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(i);
        sb.append(obj3);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void l(Object obj, Object obj2, Object obj3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString(), th);
    }

    public static /* synthetic */ void m(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void n(String str, float f, Object obj, float f2, Object obj2) {
        throw new IllegalArgumentException(str + f + obj + f2 + obj2);
    }

    public static /* synthetic */ void o(String str, Object obj, Object obj2) {
        throw new DependencyException(str + obj + obj2);
    }

    public static /* synthetic */ void p(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3).toString());
    }

    public static /* synthetic */ void q(String str, Throwable th) {
        throw new IllegalArgumentException(str, th);
    }

    public static /* synthetic */ void r(Throwable th) {
        throw new IllegalStateException(th);
    }

    public static /* synthetic */ void s(Object obj, String str) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    public static /* synthetic */ void t(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void u(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void v(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void w(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // defpackage.z3e
    public Object a(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj2.getClass();
        obj3.getClass();
        return new tz00(obj, obj2, obj3);
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return new Pair(obj, obj2);
    }

    @Override // defpackage.oxa
    public pxa b(n1s n1sVar) {
        return NetworkUsageListener.lambda$static$0(n1sVar);
    }

    @Override // defpackage.s4g
    public void log(String str) {
        if (str.length() > 10000) {
            y.a("NetworkLogging", str.substring(0, 10000));
        } else {
            y.a("NetworkLogging", str);
        }
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        switch (this.b) {
            case 15:
                obj.getClass();
                break;
            default:
                obj.getClass();
                break;
        }
        return ((Boolean) obj).booleanValue();
    }

    public /* synthetic */ bwm(Function1 function1, byte b) {
        this.b = b;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        ((Throwable) obj).getClass();
        return Unit.a;
    }

    @Override // defpackage.ll9
    public double c(double d) {
        return d;
    }

    @Override // defpackage.ct8
    public void e(Cfor cfor) {
    }
}
