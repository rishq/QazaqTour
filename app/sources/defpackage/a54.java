package defpackage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a54 {
    public final StringBuilder a = new StringBuilder();
    public final Object b;
    public int c;
    public final ly3 d;
    public final HashMap e;
    public int f;

    public a54(ly3 ly3Var) {
        Object obj = new Object();
        this.b = obj;
        this.e = new HashMap();
        this.c = 1;
        synchronized (obj) {
            this.d = ly3Var;
            this.f = this.c;
        }
    }

    public static void c(bz3 bz3Var, j34 j34Var) {
        if (u9z.d()) {
            u9z.e(j34Var.ordinal(), "CX:State[" + bz3Var + "]");
        }
    }

    public final z44 a(String str) {
        HashMap map = this.e;
        for (i04 i04Var : map.keySet()) {
            if (str.equals(i04Var.a().c())) {
                return (z44) map.get(i04Var);
            }
        }
        return null;
    }

    public final void b() {
        boolean zL = chj.L(3, "CameraStateRegistry");
        StringBuilder sb = this.a;
        if (zL) {
            sb.setLength(0);
            sb.append("Recalculating open cameras:\n");
            sb.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            sb.append("-------------------------------------------------------------------\n");
        }
        int i = 0;
        for (Map.Entry entry : this.e.entrySet()) {
            if (chj.L(3, "CameraStateRegistry")) {
                sb.append(String.format(Locale.US, "%-45s%-22s\n", ((i04) entry.getKey()).toString(), ((z44) entry.getValue()).a != null ? ((z44) entry.getValue()).a.toString() : "UNKNOWN"));
            }
            j34 j34Var = ((z44) entry.getValue()).a;
            if (j34Var != null && j34Var.b) {
                i++;
            }
        }
        if (chj.L(3, "CameraStateRegistry")) {
            sb.append("-------------------------------------------------------------------\n");
            Locale locale = Locale.US;
            sb.append(fbu.e(i, this.c, "Open count: ", " (Max allowed: ", ")"));
            chj.D("CameraStateRegistry", sb.toString());
        }
        this.f = Math.max(this.c - i, 0);
    }

    public final boolean d(bz3 bz3Var) {
        boolean z;
        synchronized (this.b) {
            try {
                z44 z44Var = (z44) this.e.get(bz3Var);
                oo3.C(z44Var, "Camera must first be registered with registerCamera()");
                z = true;
                if (chj.L(3, "CameraStateRegistry")) {
                    this.a.setLength(0);
                    StringBuilder sb = this.a;
                    Locale locale = Locale.US;
                    int i = this.f;
                    j34 j34Var = z44Var.a;
                    boolean z2 = j34Var != null && j34Var.b;
                    sb.append("tryOpenCamera(" + bz3Var + ") [Available Cameras: " + i + ", Already Open: " + z2 + " (Previous state: " + z44Var.a + ")]");
                }
                if (this.f > 0) {
                    j34 j34Var2 = j34.OPENING;
                    z44Var.a = j34Var2;
                    c(bz3Var, j34Var2);
                } else {
                    j34 j34Var3 = z44Var.a;
                    if (j34Var3 != null && j34Var3.b) {
                        j34 j34Var4 = j34.OPENING;
                        z44Var.a = j34Var4;
                        c(bz3Var, j34Var4);
                    } else {
                        z = false;
                    }
                }
                if (chj.L(3, "CameraStateRegistry")) {
                    StringBuilder sb2 = this.a;
                    Locale locale2 = Locale.US;
                    sb2.append(" --> ".concat(z ? "SUCCESS" : "FAIL"));
                    chj.D("CameraStateRegistry", this.a.toString());
                }
                if (z) {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean e(String str, String str2) {
        synchronized (this.b) {
            try {
                boolean z = true;
                if (this.d.b() != 2) {
                    return true;
                }
                z44 z44VarA = a(str);
                j34 j34Var = z44VarA != null ? z44VarA.a : null;
                z44 z44VarA2 = str2 != null ? a(str2) : null;
                j34 j34Var2 = z44VarA2 != null ? z44VarA2.a : null;
                j34 j34Var3 = j34.OPEN;
                boolean z2 = j34Var3.equals(j34Var) || j34.CONFIGURED.equals(j34Var);
                boolean z3 = j34Var3.equals(j34Var2) || j34.CONFIGURED.equals(j34Var2);
                if (!z2 || !z3) {
                    z = false;
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
