package defpackage;

import androidx.health.platform.client.proto.a;
import androidx.health.platform.client.proto.l;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mvc {
    public static final /* synthetic */ int c = 0;
    public final jkw a = new jkw(16);
    public boolean b;

    static {
        new mvc(0);
    }

    public mvc(int i) {
        a();
        a();
    }

    public static void b(ls4 ls4Var, a730 a730Var, int i, Object obj) {
        if (a730Var == a730.GROUP) {
            ls4Var.r(i, 3);
            ((a) obj).b(ls4Var);
            ls4Var.r(i, 4);
        }
        ls4Var.r(i, a730Var.getWireType());
        switch (ivc.b[a730Var.ordinal()]) {
            case 1:
                ls4Var.o(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                ls4Var.n(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                ls4Var.t(((Long) obj).longValue());
                break;
            case 4:
                ls4Var.t(((Long) obj).longValue());
                break;
            case 5:
                ls4Var.p(((Integer) obj).intValue());
                break;
            case 6:
                ls4Var.o(((Long) obj).longValue());
                break;
            case 7:
                ls4Var.n(((Integer) obj).intValue());
                break;
            case 8:
                ls4Var.k(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((a) obj).b(ls4Var);
                break;
            case 10:
                a aVar = (a) obj;
                ls4Var.s(((l) aVar).a(null));
                aVar.b(ls4Var);
                break;
            case 11:
                if (!(obj instanceof wr3)) {
                    ls4Var.q((String) obj);
                } else {
                    ls4Var.m((wr3) obj);
                }
                break;
            case 12:
                if (!(obj instanceof wr3)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    ls4Var.s(length);
                    ls4Var.l(bArr, 0, length);
                } else {
                    ls4Var.m((wr3) obj);
                }
                break;
            case 13:
                ls4Var.s(((Integer) obj).intValue());
                break;
            case 14:
                ls4Var.n(((Integer) obj).intValue());
                break;
            case 15:
                ls4Var.o(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                ls4Var.s((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                ls4Var.t((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof cxp)) {
                    ls4Var.p(((Integer) obj).intValue());
                } else {
                    ls4Var.p(((cxp) obj).getNumber());
                }
                break;
        }
    }

    public final void a() {
        jkw jkwVar;
        if (this.b) {
            return;
        }
        int i = 0;
        while (true) {
            jkwVar = this.a;
            if (i >= jkwVar.c.size()) {
                break;
            }
            Map.Entry entryC = jkwVar.c(i);
            if (entryC.getValue() instanceof l) {
                ((l) entryC.getValue()).i();
            }
            i++;
        }
        if (!jkwVar.e) {
            if (jkwVar.c.size() > 0) {
                jkwVar.c(0).getKey().getClass();
                rbc.f();
                return;
            } else {
                Iterator it = jkwVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    rbc.f();
                    return;
                }
            }
        }
        if (!jkwVar.e) {
            jkwVar.d = jkwVar.d.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(jkwVar.d);
            jkwVar.g = jkwVar.g.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(jkwVar.g);
            jkwVar.e = true;
        }
        this.b = true;
    }

    public final Object clone() {
        mvc mvcVar = new mvc();
        jkw jkwVar = this.a;
        if (jkwVar.c.size() > 0) {
            Map.Entry entryC = jkwVar.c(0);
            if (entryC.getKey() != null) {
                rbc.f();
                return null;
            }
            entryC.getValue();
            throw null;
        }
        Iterator it = jkwVar.e().iterator();
        if (!it.hasNext()) {
            return mvcVar;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            rbc.f();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mvc) {
            return this.a.equals(((mvc) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public mvc() {
    }
}
