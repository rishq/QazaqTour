package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mcl extends gm3 {
    public final long d;
    public final ArrayList e;
    public final ArrayList f;

    public mcl(int i, long j) {
        super(i, (byte) 2);
        this.d = j;
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    public final mcl g(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            mcl mclVar = (mcl) arrayList.get(i2);
            if (mclVar.c == i) {
                return mclVar;
            }
        }
        return null;
    }

    public final ncl h(int i) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ncl nclVar = (ncl) arrayList.get(i2);
            if (nclVar.c == i) {
                return nclVar;
            }
        }
        return null;
    }

    @Override // defpackage.gm3
    public final String toString() {
        return gm3.c(this.c) + " leaves: " + Arrays.toString(this.e.toArray()) + " containers: " + Arrays.toString(this.f.toArray());
    }
}
