package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xjy {
    public final vf1 a;
    public final ioy b;
    public final boolean c;
    public final j39 d;
    public final fqd e;
    public final List f;
    public g7 g;
    public huh h;

    public xjy(vf1 vf1Var, ioy ioyVar, boolean z, j39 j39Var, fqd fqdVar, List list) {
        this.a = vf1Var;
        this.b = ioyVar;
        this.c = z;
        this.d = j39Var;
        this.e = fqdVar;
        this.f = list;
    }

    public final void a(huh huhVar) {
        g7 g7Var = this.g;
        if (g7Var == null || huhVar != this.h || g7Var.b()) {
            this.h = huhVar;
            g7Var = new g7(this.a, koy.e(this.b, huhVar), this.f, this.d, this.e);
        }
        this.g = g7Var;
    }
}
