package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t850 {
    public final g620 b;
    public final Context c;
    public final pa50 d;
    public final Executor e;
    public final x340 f;
    public final VersionInfoParcel g;
    public final cf50 i;
    public final it50 j;
    public final cg50 k;
    public final eq50 l;
    public z460 m;
    public final o850 a = new o850();
    public final mf40 h = new mf40();

    public t850(r850 r850Var) {
        this.c = r850Var.c;
        this.e = r850Var.f;
        this.f = r850Var.g;
        this.g = r850Var.h;
        this.b = r850Var.b;
        this.i = r850Var.e;
        this.j = r850Var.i;
        this.d = r850Var.d;
        this.k = r850Var.j;
        this.l = r850Var.k;
    }

    public final synchronized lpi a(String str, JSONObject jSONObject) {
        z460 z460Var = this.m;
        if (z460Var == null) {
            return f660.c;
        }
        return ha50.h(z460Var, new zt30(this, str, jSONObject), this.e);
    }

    public final synchronized void b(Map map) {
        z460 z460Var = this.m;
        if (z460Var == null) {
            return;
        }
        yg20 yg20Var = new yg20(map, (byte) 14);
        z460Var.k(new d660(z460Var, yg20Var, (byte) 0), this.e);
    }

    public final synchronized void c(String str, jf40 jf40Var) {
        z460 z460Var = this.m;
        if (z460Var == null) {
            return;
        }
        m330 m330Var = new m330(str, jf40Var, (byte) 15);
        z460Var.k(new d660(z460Var, m330Var, (byte) 0), this.e);
    }

    public final synchronized void d(String str, jf40 jf40Var) {
        z460 z460Var = this.m;
        if (z460Var == null) {
            return;
        }
        g620 g620Var = new g620((Object) str, (Object) jf40Var, (byte) 20);
        z460Var.k(new d660(z460Var, g620Var, (byte) 0), this.e);
    }
}
