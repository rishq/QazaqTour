package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y440 {
    public final ArrayList a = new ArrayList();
    public final /* synthetic */ byte b;

    public y440(byte b) {
        this.b = b;
    }

    public static b140 a(oh40 oh40Var, Iterator it, b140 b140Var) {
        if (it != null) {
            while (it.hasNext()) {
                b140 b140VarF = oh40Var.f((b140) it.next()).f((cu30) b140Var);
                if (b140VarF instanceof gx30) {
                    gx30 gx30Var = (gx30) b140VarF;
                    String str = gx30Var.c;
                    if ("break".equals(str)) {
                        return b140.p1;
                    }
                    if ("return".equals(str)) {
                        return gx30Var;
                    }
                }
            }
        }
        return b140.p1;
    }

    public static t140 b(gi40 gi40Var, ArrayList arrayList) {
        y450.l(an40.FN, 2, arrayList);
        b140 b140VarP = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
        b140 b140VarP2 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
        if (!(b140VarP2 instanceof cu30)) {
            k530.l(rr4.l("FN requires an ArrayValue of parameter names found ", b140VarP2.getClass().getCanonicalName()));
            return null;
        }
        ArrayList arrayListZ = ((cu30) b140VarP2).z();
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 2) {
            arrayList2 = arrayList.subList(2, arrayList.size());
        }
        return new t140(b140VarP.d(), arrayListZ, arrayList2, gi40Var);
    }

    public static boolean d(b140 b140Var, b140 b140Var2) {
        b140 ow30Var;
        b140 ow30Var2;
        while (!b140Var.getClass().equals(b140Var2.getClass())) {
            if (((b140Var instanceof g540) || (b140Var instanceof c040)) && ((b140Var2 instanceof g540) || (b140Var2 instanceof c040))) {
                return true;
            }
            boolean z = b140Var instanceof ow30;
            if (z && (b140Var2 instanceof j240)) {
                ow30Var2 = new ow30(b140Var2.c());
            } else {
                boolean z2 = b140Var instanceof j240;
                if (z2 && (b140Var2 instanceof ow30)) {
                    ow30Var = new ow30(b140Var.c());
                } else if (b140Var instanceof dv30) {
                    ow30Var = new ow30(b140Var.c());
                } else if (b140Var2 instanceof dv30) {
                    ow30Var2 = new ow30(b140Var2.c());
                } else if ((z2 || z) && (b140Var2 instanceof xx30)) {
                    ow30Var2 = new j240(b140Var2.d());
                } else {
                    if (!(b140Var instanceof xx30) || (!(b140Var2 instanceof j240) && !(b140Var2 instanceof ow30))) {
                        return false;
                    }
                    ow30Var = new j240(b140Var.d());
                }
                b140Var = ow30Var;
            }
            b140Var2 = ow30Var2;
        }
        if ((b140Var instanceof g540) || (b140Var instanceof c040)) {
            return true;
        }
        if (b140Var instanceof ow30) {
            return (Double.isNaN(b140Var.c().doubleValue()) || Double.isNaN(b140Var2.c().doubleValue()) || b140Var.c().doubleValue() != b140Var2.c().doubleValue()) ? false : true;
        }
        if (b140Var instanceof j240) {
            return b140Var.d().equals(b140Var2.d());
        }
        if (b140Var instanceof dv30) {
            return b140Var.k().equals(b140Var2.k());
        }
        return b140Var == b140Var2;
    }

    public static b140 e(oh40 oh40Var, b140 b140Var, b140 b140Var2) {
        if (b140Var instanceof Iterable) {
            return a(oh40Var, ((Iterable) b140Var).iterator(), b140Var2);
        }
        k530.l("Non-iterable type in for...of loop.");
        return null;
    }

    public static boolean f(b140 b140Var, b140 b140Var2) {
        if (b140Var instanceof xx30) {
            b140Var = new j240(b140Var.d());
        }
        if (b140Var2 instanceof xx30) {
            b140Var2 = new j240(b140Var2.d());
        }
        if ((b140Var instanceof j240) && (b140Var2 instanceof j240)) {
            return ((j240) b140Var).b.compareTo(((j240) b140Var2).b) < 0;
        }
        double dDoubleValue = b140Var.c().doubleValue();
        double dDoubleValue2 = b140Var2.c().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == -0.0d) || ((dDoubleValue == -0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    public static boolean g(b140 b140Var, b140 b140Var2) {
        if (b140Var instanceof xx30) {
            b140Var = new j240(b140Var.d());
        }
        if (b140Var2 instanceof xx30) {
            b140Var2 = new j240(b140Var2.d());
        }
        return (((b140Var instanceof j240) && (b140Var2 instanceof j240)) || !(Double.isNaN(b140Var.c().doubleValue()) || Double.isNaN(b140Var2.c().doubleValue()))) && !f(b140Var2, b140Var);
    }

    public final void c(String str) {
        if (!this.a.contains(y450.d(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException(rr4.l("Command not implemented: ", str));
    }
}
