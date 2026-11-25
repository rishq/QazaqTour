package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rrh {
    public final List a;
    public final elj b;
    public final String c;
    public final long d;
    public final orh e;
    public final long f;
    public final String g;
    public final List h;
    public final pb1 i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final kb1 q;
    public final zk60 r;
    public final jb1 s;
    public final List t;
    public final prh u;
    public final boolean v;
    public final xp30 w;
    public final zt9 x;
    public final hnh y;

    public rrh(List list, elj eljVar, String str, long j, orh orhVar, long j2, String str2, List list2, pb1 pb1Var, int i, int i2, int i3, float f, float f2, float f3, float f4, kb1 kb1Var, zk60 zk60Var, List list3, prh prhVar, jb1 jb1Var, boolean z, xp30 xp30Var, zt9 zt9Var, hnh hnhVar) {
        this.a = list;
        this.b = eljVar;
        this.c = str;
        this.d = j;
        this.e = orhVar;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = pb1Var;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = kb1Var;
        this.r = zk60Var;
        this.t = list3;
        this.u = prhVar;
        this.s = jb1Var;
        this.v = z;
        this.w = xp30Var;
        this.x = zt9Var;
        this.y = hnhVar;
    }

    public final String a(String str) {
        int i;
        StringBuilder sb = new StringBuilder(str);
        sb.append(this.c);
        sb.append("\n");
        long j = this.f;
        elj eljVar = this.b;
        rrh rrhVar = (rrh) eljVar.i.c(j);
        if (rrhVar != null) {
            sb.append("\t\tParents: ");
            sb.append(rrhVar.c);
            for (rrh rrhVar2 = (rrh) eljVar.i.c(rrhVar.f); rrhVar2 != null; rrhVar2 = (rrh) eljVar.i.c(rrhVar2.f)) {
                sb.append("->");
                sb.append(rrhVar2.c);
            }
            sb.append(str);
            sb.append("\n");
        }
        List list = this.h;
        if (!list.isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(list.size());
            sb.append("\n");
        }
        int i2 = this.j;
        if (i2 != 0 && (i = this.k) != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(this.l)));
        }
        List list2 = this.a;
        if (!list2.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (Object obj : list2) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(obj);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public final String toString() {
        return a("");
    }
}
