package defpackage;

import ch.qos.logback.classic.Level;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j76 {
    public int b;
    public boolean c;
    public final w86 d;
    public final i76 e;
    public j76 f;
    public zrw i;
    public HashSet a = null;
    public int g = 0;
    public int h = Level.ALL_INT;

    public j76(w86 w86Var, i76 i76Var) {
        this.d = w86Var;
        this.e = i76Var;
    }

    public final void a(j76 j76Var, int i) {
        b(j76Var, i, Level.ALL_INT, false);
    }

    public final boolean b(j76 j76Var, int i, int i2, boolean z) {
        if (j76Var == null) {
            j();
            return true;
        }
        if (!z && !i(j76Var)) {
            return false;
        }
        this.f = j76Var;
        if (j76Var.a == null) {
            j76Var.a = new HashSet();
        }
        HashSet hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public final void c(int i, q230 q230Var, ArrayList arrayList) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                p9q.A(((j76) it.next()).d, i, arrayList, q230Var);
            }
        }
    }

    public final int d() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public final int e() {
        j76 j76Var;
        if (this.d.i0 == 8) {
            return 0;
        }
        int i = this.h;
        return (i == Integer.MIN_VALUE || (j76Var = this.f) == null || j76Var.d.i0 != 8) ? this.g : i;
    }

    public final j76 f() {
        i76 i76Var = this.e;
        int iOrdinal = i76Var.ordinal();
        w86 w86Var = this.d;
        switch (iOrdinal) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return w86Var.L;
            case 2:
                return w86Var.M;
            case 3:
                return w86Var.J;
            case 4:
                return w86Var.K;
            default:
                k530.h(i76Var.name());
                return null;
        }
    }

    public final boolean g() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((j76) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x0070 A[RETURN] */
    public final boolean i(j76 j76Var) {
        if (j76Var != null) {
            w86 w86Var = j76Var.d;
            i76 i76Var = j76Var.e;
            i76 i76Var2 = this.e;
            if (i76Var != i76Var2) {
                switch (i76Var2.ordinal()) {
                    case 0:
                    case 7:
                    case 8:
                        break;
                    case 1:
                    case 3:
                        boolean z = i76Var == i76.LEFT || i76Var == i76.RIGHT;
                        if (!(w86Var instanceof ldf)) {
                            return z;
                        }
                        if (z || i76Var == i76.CENTER_X) {
                            return true;
                        }
                        break;
                    case 2:
                    case 4:
                        boolean z2 = i76Var == i76.TOP || i76Var == i76.BOTTOM;
                        if (!(w86Var instanceof ldf)) {
                            return z2;
                        }
                        if (z2 || i76Var == i76.CENTER_Y) {
                            return true;
                        }
                        break;
                    case 5:
                        if (i76Var != i76.LEFT && i76Var != i76.RIGHT) {
                            return true;
                        }
                        break;
                    case 6:
                        if (i76Var != i76.BASELINE && i76Var != i76.CENTER_X && i76Var != i76.CENTER_Y) {
                            return true;
                        }
                        break;
                    default:
                        k530.h(i76Var2.name());
                        return false;
                }
            } else if (i76Var2 != i76.BASELINE || (w86Var.F && this.d.F)) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        HashSet hashSet;
        j76 j76Var = this.f;
        if (j76Var != null && (hashSet = j76Var.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Level.ALL_INT;
        this.c = false;
        this.b = 0;
    }

    public final void k() {
        zrw zrwVar = this.i;
        if (zrwVar == null) {
            this.i = new zrw(yrw.UNRESTRICTED);
        } else {
            zrwVar.c();
        }
    }

    public final void l(int i) {
        this.b = i;
        this.c = true;
    }

    public final String toString() {
        return this.d.k0 + ServerSentEventKt.COLON + this.e.toString();
    }
}
