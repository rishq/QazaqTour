package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class cw20 {
    public static final bw20 Companion = new bw20();
    public final long a;
    public final long b;

    public /* synthetic */ cw20(long j, int i, long j2) {
        if ((i & 1) == 0) {
            this.a = 0L;
        } else {
            this.a = j;
        }
        if ((i & 2) == 0) {
            this.b = 0L;
        } else {
            this.b = j2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw20)) {
            return false;
        }
        cw20 cw20Var = (cw20) obj;
        return this.a == cw20Var.a && this.b == cw20Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.r(fbu.p(this.a, "WearSchemaElapsedTimeInfo(totalAccumulatedMs=", ", segmentStartMs="), ")", this.b);
    }

    public cw20(long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
