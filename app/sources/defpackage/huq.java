package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class huq {
    public final gg9[] a;

    public huq(gg9[] gg9VarArr) {
        this.a = gg9VarArr;
    }

    public final int a(gg9 gg9Var) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i] == gg9Var) {
                return i;
            }
        }
        return -1;
    }

    public final Double[] b() {
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            arrayList.add(Double.valueOf(this.a[i].getPrecision()));
        }
        return (Double[]) arrayList.toArray(new Double[0]);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof huq)) {
            return false;
        }
        huq huqVar = (huq) obj;
        if (Arrays.equals(this.a, huqVar.a)) {
            return Arrays.equals(b(), huqVar.b());
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(b()) + ((Arrays.hashCode(this.a) + 31) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PolylineEncodingFormat [dimensions=");
        String string = Arrays.toString(this.a);
        string.getClass();
        sb.append(string);
        sb.append(", precisions=");
        String string2 = Arrays.toString(b());
        string2.getClass();
        sb.append(string2);
        sb.append("]");
        return sb.toString();
    }
}
