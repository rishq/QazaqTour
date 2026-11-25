package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum m760 implements nr60 {
    UNKNOWN(0),
    STRING(1),
    NUMBER(2),
    BOOLEAN(3),
    STATEMENT(4);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    m760(int i) {
        this.b = i;
    }

    public static m760 zza(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return STRING;
        }
        if (i == 2) {
            return NUMBER;
        }
        if (i == 3) {
            return BOOLEAN;
        }
        if (i != 4) {
            return null;
        }
        return STATEMENT;
    }

    public static lr60 zzb() {
        return hx50.i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + m760.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.b) + " name=" + name() + '>';
    }

    public final int zza() {
        return this.b;
    }
}
