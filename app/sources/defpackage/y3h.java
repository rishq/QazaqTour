package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y3h extends v3 {
    public final int c;
    public final int d;
    public final ArrayList e;

    public y3h(ArrayList arrayList, int i, int i2) {
        this.c = i;
        this.d = i2;
        this.e = arrayList;
    }

    @Override // defpackage.x1
    public final int d() {
        return this.e.size() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.c;
        if (i < 0 || i >= i2) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size() + i2 && i2 <= i) {
                return arrayList.get(i - i2);
            }
            int size = arrayList.size() + i2;
            if (i >= d() || size > i) {
                bwm.j(d(), fbu.o(i, "Illegal attempt to access index ", " in ItemSnapshotList of size "));
                return null;
            }
        }
        return null;
    }
}
