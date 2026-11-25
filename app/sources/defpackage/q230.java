package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q230 {
    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final boolean a(w86 w86Var) {
        ArrayList arrayList = this.a;
        if (arrayList.contains(w86Var)) {
            return false;
        }
        arrayList.add(w86Var);
        return true;
    }

    public final void b(ArrayList arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                q230 q230Var = (q230) arrayList.get(i);
                if (this.e == q230Var.b) {
                    d(this.c, q230Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int c(xci xciVar, int i) {
        int iN;
        int iN2;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        x86 x86Var = (x86) ((w86) arrayList.get(0)).V;
        xciVar.t();
        x86Var.c(xciVar, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((w86) arrayList.get(i2)).c(xciVar, false);
        }
        if (i == 0 && x86Var.D0 > 0) {
            cn3.v(x86Var, xciVar, arrayList, 0);
        }
        if (i == 1 && x86Var.E0 > 0) {
            cn3.v(x86Var, xciVar, arrayList, 1);
        }
        try {
            xciVar.p();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            w86 w86Var = (w86) arrayList.get(i3);
            onu onuVar = new onu((byte) 9);
            new WeakReference(w86Var);
            xci.n(w86Var.J);
            xci.n(w86Var.K);
            xci.n(w86Var.L);
            xci.n(w86Var.M);
            xci.n(w86Var.N);
            this.d.add(onuVar);
        }
        if (i == 0) {
            iN = xci.n(x86Var.J);
            iN2 = xci.n(x86Var.L);
            xciVar.t();
        } else {
            iN = xci.n(x86Var.K);
            iN2 = xci.n(x86Var.M);
            xciVar.t();
        }
        return iN2 - iN;
    }

    public final void d(int i, q230 q230Var) {
        int i2 = q230Var.b;
        for (w86 w86Var : this.a) {
            q230Var.a(w86Var);
            if (i == 0) {
                w86Var.s0 = i2;
            } else {
                w86Var.t0 = i2;
            }
        }
        this.e = i2;
    }

    public final String toString() {
        String str;
        int i = this.c;
        if (i == 0) {
            str = "Horizontal";
        } else if (i == 1) {
            str = "Vertical";
        } else {
            str = i == 2 ? "Both" : "Unknown";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(" [");
        String strQ = d6e.q(sb, "] <", this.b);
        for (w86 w86Var : this.a) {
            StringBuilder sbV = d6e.v(strQ, ServerSentEventKt.SPACE);
            sbV.append(w86Var.k0);
            strQ = sbV.toString();
        }
        return strQ.concat(" >");
    }
}
