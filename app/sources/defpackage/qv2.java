package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qv2 {
    public final String a;
    public final byte[] b;
    public final n5r c;

    public qv2(String str, byte[] bArr, n5r n5rVar) {
        this.a = str;
        this.b = bArr;
        this.c = n5rVar;
    }

    public static rt60 a() {
        rt60 rt60Var = new rt60();
        n5r n5rVar = n5r.DEFAULT;
        if (n5rVar != null) {
            rt60Var.d = n5rVar;
            return rt60Var;
        }
        k530.j("Null priority");
        return null;
    }

    public final qv2 b(n5r n5rVar) {
        rt60 rt60VarA = a();
        rt60VarA.F(this.a);
        if (n5rVar == null) {
            k530.j("Null priority");
            return null;
        }
        rt60VarA.d = n5rVar;
        rt60VarA.c = this.b;
        return rt60VarA.b();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qv2) {
            qv2 qv2Var = (qv2) obj;
            if (this.a.equals(qv2Var.a)) {
                if (Arrays.equals(this.b, qv2Var instanceof qv2 ? qv2Var.b : qv2Var.b) && this.c.equals(qv2Var.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return u.p(sb, strEncodeToString, ")");
    }
}
