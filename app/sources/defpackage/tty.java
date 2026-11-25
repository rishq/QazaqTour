package defpackage;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tty {
    public final ThreadLocal a = new ThreadLocal();

    public void a(String str, Object... objArr) {
        h(3, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void b(String str, Object... objArr) {
        h(6, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void c(String str, Object[] objArr, Throwable th) {
        h(6, th, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void d(Throwable th) {
        h(6, th, null, new Object[0]);
    }

    public /* synthetic */ String e() {
        ThreadLocal threadLocal = this.a;
        String str = (String) threadLocal.get();
        if (str != null) {
            threadLocal.remove();
        }
        return str;
    }

    public void f(String str, Object... objArr) {
        h(4, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void g(int i, String str, String str2, Throwable th) {
        str2.getClass();
        if (th != null || i >= 4) {
            FirebaseCrashlytics.getInstance().log(str + "-" + str2);
            if (th != null) {
                FirebaseCrashlytics.getInstance().recordException(th);
            }
        }
    }

    public final void h(int i, Throwable th, String str, Object... objArr) {
        String strE = e();
        if (str != null && str.length() != 0) {
            if (objArr.length != 0) {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                str = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            }
            if (th != null) {
                StringBuilder sb = new StringBuilder();
                sb.append((Object) str);
                sb.append('\n');
                StringWriter stringWriter = new StringWriter(256);
                PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
                th.printStackTrace(printWriter);
                printWriter.flush();
                String string = stringWriter.toString();
                string.getClass();
                sb.append(string);
                str = sb.toString();
            }
        } else {
            if (th == null) {
                return;
            }
            StringWriter stringWriter2 = new StringWriter(256);
            PrintWriter printWriter2 = new PrintWriter((Writer) stringWriter2, false);
            th.printStackTrace(printWriter2);
            printWriter2.flush();
            str = stringWriter2.toString();
            str.getClass();
        }
        g(i, strE, str, th);
    }

    public void i(String str, Object... objArr) {
        h(2, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void j(String str, Object... objArr) {
        h(5, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void k(String str, Object[] objArr, Throwable th) {
        h(5, th, str, Arrays.copyOf(objArr, objArr.length));
    }
}
