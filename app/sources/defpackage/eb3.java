package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eb3 extends r9g {
    public final byte[] b;

    public eb3(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eb3.class != obj.getClass()) {
            return false;
        }
        eb3 eb3Var = (eb3) obj;
        return this.a.equals(eb3Var.a) && Arrays.equals(this.b, eb3Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + fbu.a(527, 31, this.a);
    }
}
