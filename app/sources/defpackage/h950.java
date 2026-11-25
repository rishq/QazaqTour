package defpackage;

import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h950 {
    public final w050 a;
    public final n450 b;
    public final n150 c;
    public final t150 d;
    public final y150 e;
    public final t250 f;
    public final Executor g;
    public final j450 h;
    public final mx40 i;
    public final v740 j;
    public final do40 k;
    public final x340 l;
    public final n250 m;
    public final cf50 n;
    public final it50 o;
    public final pa50 p;
    public final yw40 q;
    public final l950 r;

    public h950(w050 w050Var, n150 n150Var, t150 t150Var, y150 y150Var, t250 t250Var, Executor executor, j450 j450Var, mx40 mx40Var, v740 v740Var, do40 do40Var, x340 x340Var, n250 n250Var, cf50 cf50Var, it50 it50Var, pa50 pa50Var, n450 n450Var, yw40 yw40Var, l950 l950Var) {
        this.a = w050Var;
        this.c = n150Var;
        this.d = t150Var;
        this.e = y150Var;
        this.f = t250Var;
        this.g = executor;
        this.h = j450Var;
        this.i = mx40Var;
        this.j = v740Var;
        this.k = do40Var;
        this.l = x340Var;
        this.m = n250Var;
        this.n = cf50Var;
        this.o = it50Var;
        this.p = pa50Var;
        this.b = n450Var;
        this.q = yw40Var;
        this.r = l950Var;
    }

    public static final sp40 b(gt40 gt40Var, String str, String str2, Bundle bundle) {
        if (((Boolean) qb40.d.c.a(xa40.d2)).booleanValue()) {
            n830.k(g470.A, bundle, fa50.RENDERING_WEBVIEW_LOAD_HTML_START.zza());
        }
        sp40 sp40Var = new sp40();
        gt40Var.W().h = new ne20(bundle, sp40Var, (byte) 17);
        gt40Var.c0(str, str2);
        return sp40Var;
    }

    public final void a(gt40 gt40Var, boolean z, lf40 lf40Var, Bundle bundle) {
        q340 q340Var;
        qa40 qa40Var = xa40.d2;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            n830.k(g470.A, bundle, fa50.RENDERING_CONFIGURE_WEBVIEW_START.zza());
        }
        gt40Var.W().l(new pq30() { // from class: e950
            @Override // defpackage.pq30
            public final void f0() {
                this.b.a.f0();
            }
        }, this.d, this.e, new ye40() { // from class: f950
            @Override // defpackage.ye40
            public final void a(String str, String str2) {
                this.b.f.a(str, str2);
            }
        }, new p850(this, (byte) 2), z, lf40Var, this.j, new vp40((Object) this, (byte) 6), this.k, this.n, this.o, this.p, null, this.b, null, null, null, this.q);
        gt40Var.setOnTouchListener(new smi(this, (byte) 2));
        gt40Var.setOnClickListener(new zb(this, (byte) 16));
        if (((Boolean) wa40Var2.a(xa40.B2)).booleanValue() && (q340Var = this.l.b) != null) {
            q340Var.a(gt40Var.K());
        }
        j450 j450Var = this.h;
        Executor executor = this.g;
        j450Var.O1(gt40Var, executor);
        j450Var.O1(new x750(gt40Var, (byte) 2), executor);
        j450Var.V1(gt40Var.K());
        gt40Var.c1("/trackActiveViewUnit", new bf40(this, gt40Var, (byte) 3));
        mx40 mx40Var = this.i;
        mx40Var.getClass();
        mx40Var.k = new WeakReference(gt40Var);
        if (((Boolean) wa40Var2.a(qa40Var)).booleanValue()) {
            n830.k(g470.A, bundle, fa50.RENDERING_CONFIGURE_WEBVIEW_END.zza());
        }
    }
}
