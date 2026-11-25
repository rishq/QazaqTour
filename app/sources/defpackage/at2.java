package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class at2 extends w4b {
    public final byte[] a;
    public final byte[] b;

    public at2(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w4b) {
            w4b w4bVar = (w4b) obj;
            boolean z = w4bVar instanceof at2;
            at2 at2Var = (at2) w4bVar;
            if (Arrays.equals(this.a, z ? at2Var.a : at2Var.a)) {
                at2 at2Var2 = (at2) w4bVar;
                if (Arrays.equals(this.b, z ? at2Var2.b : at2Var2.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((Arrays.hashCode(this.a) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.a) + ", encryptedBlob=" + Arrays.toString(this.b) + "}";
    }
}
