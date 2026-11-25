package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tu30 extends pu30 {
    public final String b;
    public final byte[] c;

    public tu30(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tu30.class != obj.getClass()) {
            return false;
        }
        tu30 tu30Var = (tu30) obj;
        String str = tu30Var.b;
        int i = vi50.a;
        return this.b.equals(str) && Arrays.equals(this.c, tu30Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ((this.b.hashCode() + 527) * 31);
    }

    @Override // defpackage.pu30
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
