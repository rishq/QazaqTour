package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a850 {
    public final dq50 a;
    public final Executor b;
    public final i950 c;
    public final y850 d;
    public final Context e;
    public final pa50 f;
    public final it50 g;
    public final cf50 h;

    public a850(dq50 dq50Var, Executor executor, i950 i950Var, Context context, pa50 pa50Var, it50 it50Var, cf50 cf50Var, y850 y850Var) {
        this.a = dq50Var;
        this.b = executor;
        this.c = i950Var;
        this.e = context;
        this.f = pa50Var;
        this.g = it50Var;
        this.h = cf50Var;
        this.d = y850Var;
    }

    public static final void b(gt40 gt40Var) {
        gt40Var.c1("/videoClicked", if40.h);
        wt40 wt40VarW = gt40Var.W();
        synchronized (wt40VarW.e) {
            wt40VarW.s = true;
        }
        gt40Var.c1("/getNativeAdViewSignals", if40.s);
        gt40Var.c1("/getNativeClickMeta", if40.t);
    }

    public final void a(gt40 gt40Var) {
        b(gt40Var);
        gt40Var.c1("/video", if40.l);
        gt40Var.c1("/videoMeta", if40.m);
        gt40Var.c1("/precache", new ze40((byte) 27));
        gt40Var.c1("/delayPageLoaded", if40.p);
        gt40Var.c1("/instrument", if40.n);
        gt40Var.c1("/log", if40.g);
        gt40Var.c1("/click", new bf40(null, null, (byte) 0));
        if (this.a.b != null) {
            wt40 wt40VarW = gt40Var.W();
            synchronized (wt40VarW.e) {
                wt40VarW.u = true;
            }
            gt40Var.c1("/open", new vf40(null, null, null, null, null));
        } else {
            wt40 wt40VarW2 = gt40Var.W();
            synchronized (wt40VarW2.e) {
                wt40VarW2.u = false;
            }
        }
        if (g470.A.w.h(gt40Var.getContext())) {
            HashMap map = new HashMap();
            if (gt40Var.V() != null) {
                map = gt40Var.V().w0;
            }
            gt40Var.c1("/logScionEvent", new mf40(gt40Var.getContext(), map));
        }
    }
}
