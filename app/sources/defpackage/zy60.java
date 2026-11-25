package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zy60 extends ktr {
    public final rx60 a;
    public final sa50 b;
    public final boolean c;
    public final int d;
    public final long e;
    public final Boolean f;

    public zy60(rx60 rx60Var, boolean z, int i, Boolean bool, sa50 sa50Var) {
        this.a = rx60Var;
        this.c = z;
        this.d = i;
        this.f = bool;
        this.b = sa50Var;
        g470.A.getClass();
        this.e = System.currentTimeMillis();
    }

    @Override // defpackage.ktr
    public final void a(String str) {
        Pair pair = new Pair("sgf_reason", str);
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair("ad_format", jo.BANNER.name());
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", "true");
        g470 g470Var = g470.A;
        g470Var.getClass();
        Pair pair6 = new Pair("lat_ms", Long.toString(System.currentTimeMillis() - this.e));
        Pair pair7 = new Pair("sgpc_rn", Integer.toString(this.d));
        Pair pair8 = new Pair("sgpc_lsu", String.valueOf(this.f));
        boolean z = this.c;
        p2j.R(this.b, "sgpcf", pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("tpc", true != z ? "0" : "1"));
        g470Var.getClass();
        this.a.a(z, new g070(null, str, ((Long) hc40.f.e()).longValue() + System.currentTimeMillis(), this.d));
    }

    @Override // defpackage.ktr
    public final void b(kvf kvfVar) {
        Pair pair = new Pair("se", "query_g");
        Pair pair2 = new Pair("ad_format", jo.BANNER.name());
        Pair pair3 = new Pair("rtype", Integer.toString(6));
        Pair pair4 = new Pair("scar", "true");
        g470 g470Var = g470.A;
        g470Var.getClass();
        Pair pair5 = new Pair("lat_ms", Long.toString(System.currentTimeMillis() - this.e));
        Pair pair6 = new Pair("sgpc_rn", Integer.toString(this.d));
        Pair pair7 = new Pair("sgpc_lsu", String.valueOf(this.f));
        boolean z = this.c;
        p2j.R(this.b, "sgpcs", pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("tpc", true != z ? "0" : "1"));
        g470Var.getClass();
        this.a.a(z, new g070(kvfVar, "", ((Long) hc40.f.e()).longValue() + System.currentTimeMillis(), this.d));
    }
}
