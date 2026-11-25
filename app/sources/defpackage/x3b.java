package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class x3b {
    public final String a;
    public final String b;
    public final cd20 c;
    public final x5b d;
    public final df1 e;
    public final boolean f;
    public final String g;

    public x3b(String str, cd20 cd20Var, x5b x5bVar, df1 df1Var, String str2, int i) {
        x5bVar = (i & 8) != 0 ? null : x5bVar;
        str2 = (i & 64) != 0 ? null : str2;
        cd20Var.getClass();
        this.a = str;
        this.b = null;
        this.c = cd20Var;
        this.d = x5bVar;
        this.e = df1Var;
        this.f = true;
        this.g = str2;
    }

    public final String a() {
        return "xp_".concat(this.a);
    }

    public List b() {
        return ri.i;
    }
}
