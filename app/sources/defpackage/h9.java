package defpackage;

import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h9 {
    public final e9[] a;
    public final z0j[] b;
    public final x42 c;
    public boolean d;

    public h9() {
        int length = h1j.values().length;
        e9[] e9VarArr = new e9[length];
        for (int i = 0; i < length; i++) {
            e9VarArr[i] = e9.UNBLOCKED;
        }
        this.a = e9VarArr;
        int length2 = h1j.values().length;
        z0j[] z0jVarArr = new z0j[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            z0jVarArr[i2] = null;
        }
        this.b = z0jVarArr;
        this.c = new x42();
    }

    public final void a(h1j h1jVar) {
        h1jVar.getClass();
        oz4.A(this.c, new w1(h1jVar, (byte) 3));
    }

    public final e1j b() {
        return new e1j(c(h1j.REFRESH), c(h1j.PREPEND), c(h1j.APPEND));
    }

    public final c1j c(h1j h1jVar) {
        e9 e9Var = this.a[h1jVar.ordinal()];
        x42 x42Var = this.c;
        if (!x42Var.isEmpty()) {
            Iterator it = x42Var.iterator();
            while (it.hasNext()) {
                if (((f9) it.next()).a == h1jVar) {
                    if (e9Var == e9.REQUIRES_REFRESH) {
                        break;
                    }
                    return a1j.b;
                }
            }
        }
        z0j z0jVar = this.b[h1jVar.ordinal()];
        if (z0jVar != null) {
            return z0jVar;
        }
        int i = g9.b[e9Var.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                k530.a();
                return null;
            }
        } else if (g9.a[h1jVar.ordinal()] != 1) {
            return b1j.b;
        }
        return b1j.c;
    }

    public final Pair d() {
        Object next;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            h1j h1jVar = ((f9) next).a;
            if (h1jVar != h1j.REFRESH && this.a[h1jVar.ordinal()] == e9.UNBLOCKED) {
                break;
            }
        }
        f9 f9Var = (f9) next;
        if (f9Var != null) {
            return new Pair(f9Var.a, f9Var.b);
        }
        return null;
    }

    public final void e(h1j h1jVar, e9 e9Var) {
        h1jVar.getClass();
        e9Var.getClass();
        this.a[h1jVar.ordinal()] = e9Var;
    }

    public final void f(h1j h1jVar, z0j z0jVar) {
        h1jVar.getClass();
        this.b[h1jVar.ordinal()] = z0jVar;
    }
}
