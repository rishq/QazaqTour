package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a1x implements mok {
    public final /* synthetic */ xd30 a;
    public final /* synthetic */ float b;

    public a1x(xd30 xd30Var, float f) {
        this.a = xd30Var;
        this.b = f;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        ak3 ak3Var;
        list.getClass();
        int iH = b96.h(j);
        int iN = ookVar.N(this.b);
        xd30 xd30Var = this.a;
        if (xd30Var != null) {
            if (xd30Var instanceof vd30) {
                int i = iH / 3;
                int i2 = i + iN;
                int i3 = (iN * 2) + (i * 3);
                int i4 = (iH - i3) / 2;
                int size = ((vd30) xd30Var).a.b.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList.add(new mug((((long) (((i5 % 3) * i2) + i4)) << 32) | (((long) ((i5 / 3) * i2)) & 4294967295L)));
                }
                ak3Var = new ak3(i, i3, arrayList);
            } else if (xd30Var instanceof ud30) {
                int i6 = iH / 2;
                int i7 = i6 + iN;
                int i8 = (iH - ((i6 * 2) + iN)) / 2;
                long j2 = ((long) (i8 + i7)) << 32;
                ak3Var = new ak3(i6, i6 + i7, iz4.j(new mug((((long) i8) << 32) | (((long) (i7 / 2)) & 4294967295L)), new mug(j2), new mug(j2 | (((long) i7) & 4294967295L))));
            } else if (xd30Var instanceof wd30) {
                int i9 = iH - (iN * 2);
                if (i9 < 0) {
                    i9 = 0;
                }
                long j3 = iN;
                ak3Var = new ak3(i9, iH, a.c(new mug((j3 & 4294967295L) | (j3 << 32))));
            }
            int i10 = ak3Var.c;
            if (!((i10 >= 0) & (i10 >= 0))) {
                img.a("width and height must be >= 0");
            }
            long jH = e96.h(i10, i10, i10, i10);
            List list2 = list;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((znk) it.next()).S(jH));
            }
            return ook.w0(ookVar, iH, ak3Var.d, new mdw(arrayList2, ak3Var, (byte) 5));
        }
        k530.a();
        return null;
    }
}
