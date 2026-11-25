package defpackage;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.e;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pvc {
    public static final /* synthetic */ int c = 0;
    public final mkw a;
    public boolean b;

    static {
        new pvc(0);
    }

    public pvc(int i) {
        int i2 = xkw.g;
        this.a = new mkw();
        a();
        a();
    }

    public static void b(ns4 ns4Var, d730 d730Var, int i, Object obj) {
        if (d730Var == d730.GROUP) {
            ns4Var.B(i, 3);
            ((e) ((a) obj)).k(ns4Var);
            ns4Var.B(i, 4);
        }
        ns4Var.B(i, d730Var.getWireType());
        switch (lvc.b[d730Var.ordinal()]) {
            case 1:
                ns4Var.u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                ns4Var.s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                ns4Var.F(((Long) obj).longValue());
                break;
            case 4:
                ns4Var.F(((Long) obj).longValue());
                break;
            case 5:
                ns4Var.w(((Integer) obj).intValue());
                break;
            case 6:
                ns4Var.u(((Long) obj).longValue());
                break;
            case 7:
                ns4Var.s(((Integer) obj).intValue());
                break;
            case 8:
                ns4Var.m(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((e) ((a) obj)).k(ns4Var);
                break;
            case 10:
                a aVar = (a) obj;
                ns4Var.D(((e) aVar).a(null));
                ((e) aVar).k(ns4Var);
                break;
            case 11:
                if (!(obj instanceof yr3)) {
                    ns4Var.A((String) obj);
                } else {
                    ns4Var.q((yr3) obj);
                }
                break;
            case 12:
                if (!(obj instanceof yr3)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    ns4Var.D(length);
                    ns4Var.n(bArr, 0, length);
                } else {
                    ns4Var.q((yr3) obj);
                }
                break;
            case 13:
                ns4Var.D(((Integer) obj).intValue());
                break;
            case 14:
                ns4Var.s(((Integer) obj).intValue());
                break;
            case 15:
                ns4Var.u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                ns4Var.D((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                ns4Var.F((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                ns4Var.w(((Integer) obj).intValue());
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        mkw mkwVar = this.a;
        int size = mkwVar.b.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryC = mkwVar.c(i);
            if (entryC.getValue() instanceof e) {
                e eVar = (e) entryC.getValue();
                eVar.getClass();
                snr snrVar = snr.c;
                snrVar.getClass();
                snrVar.a(eVar.getClass()).b(eVar);
                eVar.g();
            }
        }
        if (!mkwVar.d) {
            if (mkwVar.b.size() > 0) {
                mkwVar.c(0).getKey().getClass();
                rbc.f();
                return;
            } else {
                Iterator it = mkwVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    rbc.f();
                    return;
                }
            }
        }
        if (!mkwVar.d) {
            mkwVar.c = mkwVar.c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(mkwVar.c);
            mkwVar.f = mkwVar.f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(mkwVar.f);
            mkwVar.d = true;
        }
        this.b = true;
    }

    public final Object clone() {
        pvc pvcVar = new pvc();
        mkw mkwVar = this.a;
        if (mkwVar.b.size() > 0) {
            Map.Entry entryC = mkwVar.c(0);
            fbu.u(entryC.getKey());
            entryC.getValue();
            throw null;
        }
        Iterator it = mkwVar.e().iterator();
        if (!it.hasNext()) {
            return pvcVar;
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
        if (obj instanceof pvc) {
            return this.a.equals(((pvc) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public pvc() {
        int i = xkw.g;
        this.a = new mkw();
    }
}
