package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f2l {
    public final e2l[] a;
    public final long b;

    public f2l(List list) {
        this((e2l[]) list.toArray(new e2l[0]));
    }

    public final f2l a(e2l... e2lVarArr) {
        if (e2lVarArr.length == 0) {
            return this;
        }
        String str = va20.a;
        e2l[] e2lVarArr2 = this.a;
        Object[] objArrCopyOf = Arrays.copyOf(e2lVarArr2, e2lVarArr2.length + e2lVarArr.length);
        System.arraycopy(e2lVarArr, 0, objArrCopyOf, e2lVarArr2.length, e2lVarArr.length);
        return new f2l(this.b, (e2l[]) objArrCopyOf);
    }

    public final f2l b(f2l f2lVar) {
        return f2lVar == null ? this : a(f2lVar.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f2l.class == obj.getClass()) {
            f2l f2lVar = (f2l) obj;
            if (Arrays.equals(this.a, f2lVar.a) && this.b == f2lVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return lwi.a0(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j;
        }
        sb.append(str);
        return sb.toString();
    }

    public f2l(long j, e2l... e2lVarArr) {
        this.b = j;
        this.a = e2lVarArr;
    }

    public f2l(e2l... e2lVarArr) {
        this(-9223372036854775807L, e2lVarArr);
    }
}
