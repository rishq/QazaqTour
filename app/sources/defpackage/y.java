package defpackage;

import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static WeakReference a;
    public static volatile boolean b;
    public static final CopyOnWriteArrayList c = new CopyOnWriteArrayList();

    public static final void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (!b) {
            c.add(new oej(str, str2, null));
            return;
        }
        sty styVar = uty.a;
        styVar.m(str);
        styVar.a(str2, new Object[0]);
    }

    public static final void b(String str, String str2, Throwable th) {
        str.getClass();
        if (!b) {
            c.add(new oej(str, str2, th));
            Log.e(str, str2, th);
        } else {
            f();
            sty styVar = uty.a;
            styVar.m(str);
            styVar.c(str2, new Object[0], th);
        }
    }

    public static final void c(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        if (z) {
            f();
        }
        sty styVar = uty.a;
        styVar.m(str);
        styVar.b(str2, new Object[0]);
    }

    public static final void d(Throwable th) {
        th.getClass();
        if (b) {
            f();
            uty.a.d(th);
        } else {
            c.add(new oej("NoTag", "No message provided", th));
            Log.e("ATLog", "No message provided", th);
        }
    }

    public static final void e(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (!b) {
            c.add(new oej(str, str2, null));
            Log.i(str, str2);
        } else {
            sty styVar = uty.a;
            styVar.m(str);
            styVar.f(str2, new Object[0]);
        }
    }

    public static void f() {
        noe noeVar;
        if (a == null) {
            uty.a.f("Unable to retrieve device information from null", new Object[0]);
            return;
        }
        sty styVar = uty.a;
        WeakReference weakReference = a;
        styVar.f((weakReference == null || (noeVar = (noe) weakReference.get()) == null) ? "Unable to retrieve device information from weak ref" : noeVar.c(false, false), new Object[0]);
    }

    public static final void g(String str, String str2) {
        str.getClass();
        str2.getClass();
        sty styVar = uty.a;
        styVar.m(str);
        styVar.i(str2, new Object[0]);
    }

    public static final void h(String str, String str2) {
        if (!b) {
            c.add(new oej(str, str2, null));
            return;
        }
        sty styVar = uty.a;
        styVar.m(str);
        styVar.j(str2, new Object[0]);
    }

    public static final void i(String str, String str2, Throwable th) {
        str.getClass();
        if (!b) {
            c.add(new oej(str, str2, null));
            return;
        }
        sty styVar = uty.a;
        styVar.m(str);
        styVar.k(str2, new Object[0], th);
    }
}
