package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hgv {
    public final long a;
    public final long b;
    public final guh c;
    public final boolean d;
    public final lfv e;
    public final ne6 f;
    public final ogl g;
    public final ArrayList h;
    public int i;
    public int j;
    public int k;

    public hgv(long j, long j2, guh guhVar, boolean z, lfv lfvVar, ne6 ne6Var) {
        this.a = j;
        this.b = j2;
        this.c = guhVar;
        this.d = z;
        this.e = lfvVar;
        this.f = ne6Var;
        int i = xij.a;
        this.g = new ogl(6);
        this.h = new ArrayList();
        this.i = -1;
        this.j = -1;
        this.k = -1;
    }

    public final int a(int i, ug9 ug9Var, ug9 ug9Var2) {
        if (i == -1) {
            int i2 = ggv.a[shj.W(ug9Var, ug9Var2).ordinal()];
            if (i2 == 1) {
                return this.k - 1;
            }
            if (i2 == 2) {
                return this.k;
            }
            if (i2 != 3) {
                k530.a();
                return 0;
            }
        }
        return i;
    }
}
