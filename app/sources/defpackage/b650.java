package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b650 {
    public int a;
    public zf50 b;
    public dd40 c;
    public View d;
    public List e;
    public yn50 g;
    public Bundle h;
    public gt40 i;
    public gt40 j;
    public gt40 k;
    public lg50 l;
    public lpi m;
    public sp40 n;
    public View o;
    public View p;
    public h7g q;
    public double r;
    public hd40 s;
    public hd40 t;
    public String u;
    public float x;
    public String y;
    public final obw v = new obw(0);
    public final obw w = new obw(0);
    public List f = Collections.EMPTY_LIST;

    public static b650 e(a650 a650Var, dd40 dd40Var, View view, String str, List list, String str2, Bundle bundle, String str3, View view2, h7g h7gVar, String str4, String str5, double d, hd40 hd40Var, String str6, float f) {
        b650 b650Var = new b650();
        b650Var.a = 6;
        b650Var.b = a650Var;
        b650Var.c = dd40Var;
        b650Var.d = view;
        b650Var.d("headline", str);
        b650Var.e = list;
        b650Var.d("body", str2);
        b650Var.h = bundle;
        b650Var.d("call_to_action", str3);
        b650Var.o = view2;
        b650Var.q = h7gVar;
        b650Var.d("store", str4);
        b650Var.d("price", str5);
        b650Var.r = d;
        b650Var.s = hd40Var;
        b650Var.d("advertiser", str6);
        synchronized (b650Var) {
            b650Var.x = f;
        }
        return b650Var;
    }

    public static Object f(h7g h7gVar) {
        if (h7gVar == null) {
            return null;
        }
        return ngn.E3(h7gVar);
    }

    public static b650 n(ej40 ej40Var) {
        a650 a650Var;
        ej40 ej40Var2;
        try {
            zf50 zf50VarJ = ej40Var.j();
            if (zf50VarJ == null) {
                ej40Var2 = ej40Var;
                a650Var = null;
            } else {
                ej40Var2 = ej40Var;
                a650Var = new a650(zf50VarJ, ej40Var2);
            }
            return e(a650Var, ej40Var2.a(), (View) f(ej40Var2.o()), ej40Var2.A(), ej40Var2.I(), ej40Var2.q(), ej40Var2.e(), ej40Var2.E(), (View) f(ej40Var2.r()), ej40Var2.u(), ej40Var2.f0(), ej40Var2.J(), ej40Var2.c(), ej40Var2.m(), ej40Var2.s(), ej40Var2.d());
        } catch (RemoteException e) {
            zvz.X("Failed to get native ad assets from unified ad mapper", e);
            return null;
        }
    }

    public final synchronized String a() {
        return this.u;
    }

    public final synchronized String b() {
        return c("headline");
    }

    public final synchronized String c(String str) {
        return (String) this.w.get(str);
    }

    public final synchronized void d(String str, String str2) {
        obw obwVar = this.w;
        try {
            if (str2 == null) {
                obwVar.remove(str);
            } else {
                obwVar.put(str, str2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int g() {
        return this.a;
    }

    public final synchronized Bundle h() {
        Bundle bundle;
        bundle = this.h;
        if (bundle == null) {
            bundle = new Bundle();
            this.h = bundle;
        }
        return bundle;
    }

    public final synchronized zf50 i() {
        return this.b;
    }

    public final synchronized dd40 j() {
        return this.c;
    }

    public final hd40 k() {
        List list = this.e;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Object obj = this.e.get(0);
        if (obj instanceof IBinder) {
            return yc40.b4((IBinder) obj);
        }
        return null;
    }

    public final synchronized gt40 l() {
        return this.k;
    }

    public final synchronized gt40 m() {
        return this.i;
    }

    public final synchronized lg50 o() {
        return this.l;
    }

    public final synchronized String p() {
        return c("advertiser");
    }

    public final synchronized String q() {
        return c("body");
    }

    public final synchronized String r() {
        return c("call_to_action");
    }
}
