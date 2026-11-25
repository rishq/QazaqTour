package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p230 {
    public final w86 a;
    public int b;
    public int c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public byte q;
    public final HashMap r;

    public p230(p230 p230Var) {
        this.a = null;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = Float.NaN;
        this.g = Float.NaN;
        this.h = Float.NaN;
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.o = Float.NaN;
        this.p = Float.NaN;
        this.q = (byte) 0;
        this.r = new HashMap();
        this.a = p230Var.a;
        this.b = p230Var.b;
        this.c = p230Var.c;
        this.d = p230Var.d;
        this.e = p230Var.e;
        c(p230Var);
    }

    public static void a(float f, String str, StringBuilder sb) {
        if (Float.isNaN(f)) {
            return;
        }
        sb.append(str);
        sb.append(": ");
        sb.append(f);
        sb.append(",\n");
    }

    public static void b(StringBuilder sb, String str, int i) {
        fbu.s(i, str, ": ", ",\n", sb);
    }

    public final void c(p230 p230Var) {
        if (p230Var == null) {
            return;
        }
        this.f = p230Var.f;
        this.g = p230Var.g;
        this.h = p230Var.h;
        this.i = p230Var.i;
        this.j = p230Var.j;
        this.k = p230Var.k;
        this.l = p230Var.l;
        this.m = p230Var.m;
        this.n = p230Var.n;
        this.o = p230Var.o;
        this.p = p230Var.p;
        this.q = p230Var.q;
        HashMap map = this.r;
        map.clear();
        for (kw7 kw7Var : p230Var.r.values()) {
            map.put(kw7Var.c(), kw7Var.b());
        }
    }

    public p230(w86 w86Var) {
        this.a = null;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = Float.NaN;
        this.g = Float.NaN;
        this.h = Float.NaN;
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.o = Float.NaN;
        this.p = Float.NaN;
        this.q = (byte) 0;
        this.r = new HashMap();
        this.a = w86Var;
    }
}
