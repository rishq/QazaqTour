package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ou30 extends pu30 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public ou30(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ou30.class != obj.getClass()) {
            return false;
        }
        ou30 ou30Var = (ou30) obj;
        String str = ou30Var.b;
        int i = vi50.a;
        return Objects.equals(this.b, str) && this.c.equals(ou30Var.c) && this.d.equals(ou30Var.d) && Arrays.equals(this.e, ou30Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + (((str != null ? str.hashCode() : 0) + 527) * 31)) * 31)) * 31);
    }

    @Override // defpackage.pu30
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
