package defpackage;

import com.google.protobuf.d;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nvc {
    public static final /* synthetic */ int c = 0;
    public final kkw a = new kkw(16);
    public boolean b;

    static {
        new nvc(0);
    }

    public nvc(int i) {
        a();
        a();
    }

    public static void b(os4 os4Var, b730 b730Var, int i, Object obj) {
        if (b730Var == b730.GROUP) {
            os4Var.w(i, 3);
            ((d) ((q1l) obj)).v(os4Var);
            os4Var.w(i, 4);
        }
        os4Var.w(i, b730Var.getWireType());
        switch (jvc.b[b730Var.ordinal()]) {
            case 1:
                os4Var.o(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                os4Var.m(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                os4Var.A(((Long) obj).longValue());
                break;
            case 4:
                os4Var.A(((Long) obj).longValue());
                break;
            case 5:
                os4Var.q(((Integer) obj).intValue());
                break;
            case 6:
                os4Var.o(((Long) obj).longValue());
                break;
            case 7:
                os4Var.m(((Integer) obj).intValue());
                break;
            case 8:
                os4Var.g(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((d) ((q1l) obj)).v(os4Var);
                break;
            case 10:
                os4Var.t((q1l) obj);
                break;
            case 11:
                if (!(obj instanceof xr3)) {
                    os4Var.v((String) obj);
                } else {
                    os4Var.k((xr3) obj);
                }
                break;
            case 12:
                if (!(obj instanceof xr3)) {
                    byte[] bArr = (byte[]) obj;
                    os4Var.i(bArr.length, bArr);
                } else {
                    os4Var.k((xr3) obj);
                }
                break;
            case 13:
                os4Var.y(((Integer) obj).intValue());
                break;
            case 14:
                os4Var.m(((Integer) obj).intValue());
                break;
            case 15:
                os4Var.o(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                os4Var.y((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                os4Var.A((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof svg)) {
                    os4Var.q(((Integer) obj).intValue());
                } else {
                    os4Var.q(((svg) obj).getNumber());
                }
                break;
        }
    }

    public final void a() {
        kkw kkwVar;
        if (this.b) {
            return;
        }
        int i = 0;
        while (true) {
            kkwVar = this.a;
            if (i >= kkwVar.c.size()) {
                break;
            }
            Map.Entry entryC = kkwVar.c(i);
            if (entryC.getValue() instanceof d) {
                d dVar = (d) entryC.getValue();
                dVar.getClass();
                rnr rnrVar = rnr.c;
                rnrVar.getClass();
                rnrVar.a(dVar.getClass()).b(dVar);
                dVar.p();
            }
            i++;
        }
        if (!kkwVar.e) {
            if (kkwVar.c.size() > 0) {
                kkwVar.c(0).getKey().getClass();
                rbc.f();
                return;
            } else {
                Iterator it = kkwVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    rbc.f();
                    return;
                }
            }
        }
        if (!kkwVar.e) {
            kkwVar.d = kkwVar.d.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(kkwVar.d);
            kkwVar.g = kkwVar.g.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(kkwVar.g);
            kkwVar.e = true;
        }
        this.b = true;
    }

    public final Object clone() {
        nvc nvcVar = new nvc();
        kkw kkwVar = this.a;
        if (kkwVar.c.size() > 0) {
            Map.Entry entryC = kkwVar.c(0);
            fbu.u(entryC.getKey());
            entryC.getValue();
            throw null;
        }
        Iterator it = kkwVar.e().iterator();
        if (!it.hasNext()) {
            return nvcVar;
        }
        Map.Entry entry = (Map.Entry) it.next();
        fbu.u(entry.getKey());
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nvc) {
            return this.a.equals(((nvc) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public nvc() {
    }
}
