package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum cx50 implements nr60 {
    UNKNOWN_MATCH_TYPE(0),
    REGEXP(1),
    BEGINS_WITH(2),
    ENDS_WITH(3),
    PARTIAL(4),
    EXACT(5),
    IN_LIST(6);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    cx50(int i) {
        this.b = i;
    }

    public static cx50 zza(int i) {
        switch (i) {
            case 0:
                return UNKNOWN_MATCH_TYPE;
            case 1:
                return REGEXP;
            case 2:
                return BEGINS_WITH;
            case 3:
                return ENDS_WITH;
            case 4:
                return PARTIAL;
            case 5:
                return EXACT;
            case 6:
                return IN_LIST;
            default:
                return null;
        }
    }

    public static lr60 zzb() {
        return hx50.c;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + cx50.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.b) + " name=" + name() + '>';
    }

    public final int zza() {
        return this.b;
    }
}
