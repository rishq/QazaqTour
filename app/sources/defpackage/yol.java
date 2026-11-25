package defpackage;

import android.os.Bundle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yol {
    public static final bg3 b;
    public static final bg3 c;
    public static final ag3 d;
    public static final ag3 e;
    public static final bg3 f;
    public static final ag3 g;
    public static final ag3 h;
    public static final bg3 i;
    public static final ag3 j;
    public static final ag3 k;
    public static final bg3 l;
    public static final ag3 m;
    public static final ag3 n;
    public static final bg3 o;
    public static final ag3 p;
    public static final ag3 q;
    public final boolean a;

    static {
        boolean z = false;
        b = new bg3(z, (byte) 2);
        byte b2 = 4;
        c = new bg3(z, b2);
        boolean z2 = true;
        d = new ag3(z2, b2);
        e = new ag3(z2, (byte) 5);
        f = new bg3(z, (byte) 3);
        g = new ag3(z2, (byte) 6);
        h = new ag3(z2, (byte) 7);
        i = new bg3(z, (byte) 1);
        j = new ag3(z2, (byte) 2);
        k = new ag3(z2, (byte) 3);
        byte b3 = 0;
        l = new bg3(z, b3);
        m = new ag3(z2, b3);
        n = new ag3(z2, (byte) 1);
        o = new bg3(z2, (byte) 5);
        p = new ag3(z2, (byte) 8);
        q = new ag3(z2, (byte) 9);
    }

    public yol(boolean z) {
        this.a = z;
    }

    public Object a(Bundle bundle, String str) {
        bundle.getClass();
        str.getClass();
        Object obj = bundle.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    public String b() {
        return "nav_type";
    }

    public final void c(Bundle bundle, String str, String str2, Object obj) {
        if (bundle.containsKey(str)) {
            g(bundle, str, e(obj, str2));
        } else {
            k530.l("There is no previous value in this savedState.");
        }
    }

    public final void d(String str, String str2, Bundle bundle) {
        str.getClass();
        g(bundle, str, f(str2));
    }

    public Object e(Object obj, String str) {
        return f(str);
    }

    public Object f(String str) {
        str.getClass();
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    public abstract void g(Bundle bundle, String str, Object obj);

    public String h(Object obj) {
        return String.valueOf(obj);
    }

    public boolean i(Object obj, Object obj2) {
        return Intrinsics.f(obj, obj2);
    }

    public final String toString() {
        return b();
    }
}
