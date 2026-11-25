package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pr2 extends hq6 {
    public final String a;
    public final byte[] b;

    public pr2(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hq6) {
            hq6 hq6Var = (hq6) obj;
            pr2 pr2Var = (pr2) hq6Var;
            if (this.a.equals(pr2Var.a)) {
                if (Arrays.equals(this.b, hq6Var instanceof pr2 ? ((pr2) hq6Var).b : pr2Var.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "File{filename=" + this.a + ", contents=" + Arrays.toString(this.b) + "}";
    }
}
