package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ov2 {
    public final String a;
    public final long b;
    public final nxy c;

    public ov2(String str, long j, nxy nxyVar) {
        this.a = str;
        this.b = j;
        this.c = nxyVar;
    }

    public static ko40 a() {
        ko40 ko40Var = new ko40();
        ko40Var.d = 0L;
        return ko40Var;
    }

    public final nxy b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final long d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ov2) {
            ov2 ov2Var = (ov2) obj;
            String str = ov2Var.a;
            String str2 = this.a;
            if (str2 != null ? str2.equals(str) : str == null) {
                if (this.b == ov2Var.b) {
                    nxy nxyVar = ov2Var.c;
                    nxy nxyVar2 = this.c;
                    if (nxyVar2 != null ? nxyVar2.equals(nxyVar) : nxyVar == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.b;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        nxy nxyVar = this.c;
        return i ^ (nxyVar != null ? nxyVar.hashCode() : 0);
    }

    public final String toString() {
        return "TokenResult{token=" + this.a + ", tokenExpirationTimestamp=" + this.b + ", responseCode=" + this.c + "}";
    }
}
