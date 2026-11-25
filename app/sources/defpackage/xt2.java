package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xt2 extends ddj {
    public final long a;
    public final Integer b;
    public final vf5 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final dxm h;
    public final w4b i;

    public xt2(long j, Integer num, vf5 vf5Var, long j2, byte[] bArr, String str, long j3, dxm dxmVar, w4b w4bVar) {
        this.a = j;
        this.b = num;
        this.c = vf5Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = dxmVar;
        this.i = w4bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ddj) {
            ddj ddjVar = (ddj) obj;
            xt2 xt2Var = (xt2) ddjVar;
            if (this.a == xt2Var.a) {
                Integer num = xt2Var.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    vf5 vf5Var = xt2Var.c;
                    vf5 vf5Var2 = this.c;
                    if (vf5Var2 != null ? vf5Var2.equals(vf5Var) : vf5Var == null) {
                        if (this.d == xt2Var.d) {
                            if (Arrays.equals(this.e, ddjVar instanceof xt2 ? ((xt2) ddjVar).e : xt2Var.e)) {
                                String str = xt2Var.f;
                                String str2 = this.f;
                                if (str2 != null ? str2.equals(str) : str == null) {
                                    if (this.g == xt2Var.g) {
                                        dxm dxmVar = xt2Var.h;
                                        dxm dxmVar2 = this.h;
                                        if (dxmVar2 != null ? dxmVar2.equals(dxmVar) : dxmVar == null) {
                                            w4b w4bVar = xt2Var.i;
                                            w4b w4bVar2 = this.i;
                                            if (w4bVar2 != null ? w4bVar2.equals(w4bVar) : w4bVar == null) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        vf5 vf5Var = this.c;
        int iHashCode2 = (iHashCode ^ (vf5Var == null ? 0 : vf5Var.hashCode())) * 1000003;
        long j2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (iHashCode4 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        dxm dxmVar = this.h;
        int iHashCode5 = (i2 ^ (dxmVar == null ? 0 : dxmVar.hashCode())) * 1000003;
        w4b w4bVar = this.i;
        return iHashCode5 ^ (w4bVar != null ? w4bVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
