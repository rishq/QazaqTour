package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k5f implements m5f {
    public final tfg a;
    public final boolean b;
    public final Integer c;
    public final int d;
    public final boolean e;

    public k5f(tfg tfgVar, Integer num, boolean z) {
        int i;
        this.a = tfgVar;
        this.b = z;
        this.c = num;
        List list = tfgVar.b;
        boolean z2 = false;
        if (list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if ((((p5f) it.next()).b instanceof fth) && (i = i + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        this.d = i;
        Integer num2 = this.c;
        if (num2 != null && i >= num2.intValue()) {
            z2 = true;
        }
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k5f)) {
            return false;
        }
        k5f k5fVar = (k5f) obj;
        return this.a.equals(k5fVar.a) && this.b == k5fVar.b && Intrinsics.f(this.c, k5fVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(fbu.b(Integer.hashCode(3) * 31, 31, this.a.b), 31, this.b);
        Integer num = this.c;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayTiles(columns=3, items=");
        sb.append(this.a);
        sb.append(", showsHeatmapInfo=");
        sb.append(this.b);
        sb.append(", maxSelected=");
        return jwo.l(sb, this.c, ")");
    }
}
