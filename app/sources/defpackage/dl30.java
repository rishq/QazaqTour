package defpackage;

import android.content.Context;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dl30 {
    public static final kz2 b = new kz2((byte) 12);
    public final tnt a = new tnt((Context) null, 3);

    public static StackTraceElement a() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        stackTrace.getClass();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            className.getClass();
            if (!StringsKt.L(className, dl30.class.getName(), false)) {
                return stackTraceElement;
            }
        }
        return null;
    }

    public static String b() {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            StackTraceElement stackTraceElementA = a();
            fctVar = stackTraceElementA != null ? stackTraceElementA.getFileName() : null;
            if (fctVar == null) {
                fctVar = "UnknownFile";
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        return (String) (fctVar instanceof fct ? "UnknownFile" : fctVar);
    }

    public static String c() {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            StackTraceElement stackTraceElementA = a();
            fctVar = stackTraceElementA != null ? stackTraceElementA.getMethodName() : null;
            if (fctVar == null) {
                fctVar = "UnknownMethod";
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        return (String) (fctVar instanceof fct ? "UnknownMethod" : fctVar);
    }

    public static String d() {
        try {
            ect ectVar = gct.c;
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            stackTrace.getClass();
            return w52.H(stackTrace, ", ", null, null, vxr.v, 30);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return gct.b(new fct(th)) != null ? "UnknownStackTrace" : "";
        }
    }

    public static boolean e() {
        try {
            try {
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                stackTrace.getClass();
                for (StackTraceElement stackTraceElement : stackTrace) {
                    String className = stackTraceElement.getClassName();
                    className.getClass();
                    if (!StringsKt.L(className, "junit", true)) {
                        String className2 = stackTraceElement.getClassName();
                        className2.getClass();
                        if (!StringsKt.L(className2, "test", true)) {
                            String className3 = stackTraceElement.getClassName();
                            className3.getClass();
                            if (!StringsKt.L(className3, "robolectric", true)) {
                                String className4 = stackTraceElement.getClassName();
                                className4.getClass();
                                if (!StringsKt.L(className4, "mockito", true)) {
                                    String methodName = stackTraceElement.getMethodName();
                                    methodName.getClass();
                                    if (!StringsKt.L(methodName, "test", true)) {
                                    }
                                }
                            }
                        }
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            String property = System.getProperty("java.class.path");
            if ((property == null || !StringsKt.L(property, "test", false)) && System.getProperty("org.gradle.test.worker") == null && System.getProperty("idea.test.cyclic.buffer.size") == null) {
                return false;
            }
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }

    public static void f(dl30 dl30Var, String str, String str2, int i) {
        dl30Var.getClass();
        d();
        dl30Var.getClass();
        c();
        dl30Var.getClass();
        b();
        dl30Var.getClass();
    }

    public static void g(dl30 dl30Var, String str, String str2, String str3, int i) {
        String str4 = (i & 2) != 0 ? null : str2;
        String str5 = (i & 4) != 0 ? null : str3;
        dl30Var.getClass();
        String strC = c();
        dl30Var.getClass();
        String strB = b();
        dl30Var.getClass();
        String strD = d();
        String str6 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
        StringBuilder sb = new StringBuilder("[");
        sb.append("ERROR");
        sb.append("] ");
        sb.append(str6);
        sb.append("\n");
        StringBuilder sb2 = new StringBuilder("Message: ");
        sb2.append(str);
        sb2.append("\n");
        if (str4 != null) {
            StringBuilder sb3 = new StringBuilder("Detail: ");
            sb3.append(str4);
            sb3.append("\n");
        }
        StringBuilder sb4 = new StringBuilder("Method: ");
        sb4.append(strC);
        sb4.append("\n");
        StringBuilder sb5 = new StringBuilder("File: ");
        sb5.append(strB);
        sb5.append("\n");
        zk30.b.getClass();
        String str7 = zk30.C;
        if (str7 == null) {
            str7 = "(no vid)";
        }
        String str8 = zk30.E;
        StringBuilder sb6 = new StringBuilder("Visitor ID: ");
        sb6.append(str7);
        sb6.append("\n");
        StringBuilder sb7 = new StringBuilder("Environment ID: ");
        sb7.append(str8);
        sb7.append("\n");
        String str9 = Build.MODEL;
        String str10 = Build.VERSION.RELEASE;
        StringBuilder sb8 = new StringBuilder("Device: ");
        sb8.append(str9);
        sb8.append(" (Android ");
        sb8.append(str10);
        sb8.append(")\n");
        if (str5 != null) {
            StringBuilder sb9 = new StringBuilder("Additional Details: ");
            sb9.append(str5);
            sb9.append("\n");
        }
        List<hk30> listB0 = CollectionsKt.B0(CollectionsKt.G0(5, CollectionsKt.M0((ConcurrentLinkedQueue) b.d)), new yj30((byte) 1));
        if (!listB0.isEmpty()) {
            for (hk30 hk30Var : listB0) {
                StringBuilder sb10 = new StringBuilder("  ");
                sb10.append(hk30Var);
                sb10.append("\n");
            }
        }
        if ("ERROR".equals("DEBUG")) {
            "Stack: ".concat(CollectionsKt.b0(CollectionsKt.F0(3, StringsKt__StringsKt.split$default(strD, new String[]{", "}, false, 0, 6, null)), " -> ", null, null, null, 62));
        } else {
            "Stack: ".concat(CollectionsKt.b0(CollectionsKt.F0(5, StringsKt__StringsKt.split$default(strD, new String[]{", "}, false, 0, 6, null)), " -> ", null, null, null, 62));
        }
        if (e()) {
            return;
        }
        pi9 pi9Var = pi9.a;
        ln1.f0(al6.J(yn8.b), null, null, new vit(dl30Var, str4, str5, strC, strB, str, "error", null, (byte) 1), 3);
    }

    public static void h(dl30 dl30Var, String str, String str2, String str3, String str4, int i) {
        d();
        if ((i & 16) != 0) {
            c();
        }
        if ((i & 32) != 0) {
            b();
        }
    }

    public static void i(dl30 dl30Var, String str, String str2, String str3, String str4, int i) {
        if ((i & 8) != 0) {
            dl30Var.getClass();
            str4 = d();
        }
        dl30Var.getClass();
        c();
        dl30Var.getClass();
        b();
        dl30Var.getClass();
        str4.getClass();
    }
}
