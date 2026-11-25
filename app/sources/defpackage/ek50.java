package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ek50 extends gm3 {
    public final long d;
    public final ArrayList e;
    public final ArrayList f;

    public ek50(int i, long j) {
        super(i, (byte) 4);
        this.d = j;
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    public final ek50 g(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ek50 ek50Var = (ek50) arrayList.get(i2);
            if (ek50Var.c == i) {
                return ek50Var;
            }
        }
        return null;
    }

    public final ok50 h(int i) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ok50 ok50Var = (ok50) arrayList.get(i2);
            if (ok50Var.c == i) {
                return ok50Var;
            }
        }
        return null;
    }

    @Override // defpackage.gm3
    public final String toString() {
        return u.k(gm3.f(this.c), " leaves: ", Arrays.toString(this.e.toArray()), " containers: ", Arrays.toString(this.f.toArray()));
    }
}
