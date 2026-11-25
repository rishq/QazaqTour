package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zce {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final jgl e;
    public final v2y f;

    public zce(int i, ArrayList arrayList) {
        this.a = arrayList;
        this.b = i;
        if (i < 0) {
            fyq.a("Invalid start index");
        }
        this.d = new ArrayList();
        jgl jglVar = new jgl();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            mhh mhhVar = (mhh) this.a.get(i3);
            int i4 = mhhVar.c;
            int i5 = mhhVar.d;
            jglVar.i(i4, new z7f(i3, i2, i5));
            i2 += i5;
        }
        this.e = jglVar;
        this.f = myh.b(new e6(this, (byte) 25));
    }

    public final boolean a(int i, int i2) {
        z7f z7fVar;
        int i3;
        int i4;
        jgl jglVar = this.e;
        z7f z7fVar2 = (z7f) jglVar.b(i);
        if (z7fVar2 == null) {
            return false;
        }
        int i5 = z7fVar2.b;
        int i6 = i2 - z7fVar2.c;
        z7fVar2.c = i2;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = jglVar.c;
        long[] jArr = jglVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j = jArr[i7];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j) < 128 && (i3 = (z7fVar = (z7f) objArr[(i7 << 3) + i9]).b) >= i5 && z7fVar != z7fVar2 && (i4 = i3 + i6) >= 0) {
                        z7fVar.b = i4;
                    }
                    j >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
