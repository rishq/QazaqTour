package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qoy {
    public static final soy[] b = {new soy(0), new soy(4294967296L), new soy(8589934592L)};
    public static final long c = roy.l(0, Float.NaN);
    public final long a;

    public /* synthetic */ qoy(long j) {
        this.a = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final long b(long j) {
        return b[(int) ((j & 1095216660480L) >>> 32)].a;
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static String d(long j) {
        long jB = b(j);
        if (soy.a(jB, 0L)) {
            return "Unspecified";
        }
        if (soy.a(jB, 4294967296L)) {
            return c(j) + ".sp";
        }
        if (!soy.a(jB, 8589934592L)) {
            return "Invalid";
        }
        return c(j) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qoy) {
            return this.a == ((qoy) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d(this.a);
    }
}
