package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zt2 extends ffj {
    public final long a;
    public final long b;
    public final cr2 c;
    public final Integer d;
    public final String e;
    public final ArrayList f;
    public final dtr g;

    public zt2(long j, long j2, cr2 cr2Var, Integer num, String str, ArrayList arrayList, dtr dtrVar) {
        this.a = j;
        this.b = j2;
        this.c = cr2Var;
        this.d = num;
        this.e = str;
        this.f = arrayList;
        this.g = dtrVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ffj)) {
            return false;
        }
        zt2 zt2Var = (zt2) ((ffj) obj);
        if (this.a != zt2Var.a || this.b != zt2Var.b || !this.c.equals(zt2Var.c)) {
            return false;
        }
        Integer num = zt2Var.d;
        Integer num2 = this.d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str = zt2Var.e;
        String str2 = this.e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!this.f.equals(zt2Var.f)) {
            return false;
        }
        dtr dtrVar = zt2Var.g;
        dtr dtrVar2 = this.g;
        if (dtrVar2 == null) {
            return dtrVar == null;
        }
        return dtrVar2.equals(dtrVar);
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.c.hashCode()) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int iHashCode3 = (((iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f.hashCode()) * 1000003;
        dtr dtrVar = this.g;
        return iHashCode3 ^ (dtrVar != null ? dtrVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }
}
