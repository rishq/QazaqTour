package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f440 {
    public final s340[] a;

    public f440(List list) {
        this.a = (s340[]) list.toArray(new s340[0]);
    }

    public final f440 a(s340... s340VarArr) {
        int length = s340VarArr.length;
        if (length == 0) {
            return this;
        }
        int i = vi50.a;
        s340[] s340VarArr2 = this.a;
        int length2 = s340VarArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(s340VarArr2, length2 + length);
        System.arraycopy(s340VarArr, 0, objArrCopyOf, length2, length);
        return new f440((s340[]) objArrCopyOf);
    }

    public final f440 b(f440 f440Var) {
        return f440Var == null ? this : a(f440Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && f440.class == obj.getClass() && Arrays.equals(this.a, ((f440) obj).a);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.a) * 31) - Integer.MAX_VALUE;
    }

    public final String toString() {
        return d6e.B("entries=", Arrays.toString(this.a), "");
    }

    public f440(s340... s340VarArr) {
        this.a = s340VarArr;
    }
}
