package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum yw50 implements nr60 {
    UNKNOWN_COMPARISON_TYPE(0),
    LESS_THAN(1),
    GREATER_THAN(2),
    EQUAL(3),
    BETWEEN(4);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    yw50(int i) {
        this.b = i;
    }

    public static yw50 zza(int i) {
        if (i == 0) {
            return UNKNOWN_COMPARISON_TYPE;
        }
        if (i == 1) {
            return LESS_THAN;
        }
        if (i == 2) {
            return GREATER_THAN;
        }
        if (i == 3) {
            return EQUAL;
        }
        if (i != 4) {
            return null;
        }
        return BETWEEN;
    }

    public static lr60 zzb() {
        return hx50.b;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + yw50.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.b) + " name=" + name() + '>';
    }

    public final int zza() {
        return this.b;
    }
}
