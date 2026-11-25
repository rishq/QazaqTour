package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum gy50 implements nr60 {
    CONSENT_STATUS_UNSPECIFIED(0),
    GRANTED(1),
    DENIED(2);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    gy50(int i) {
        this.b = i;
    }

    public static gy50 zza(int i) {
        if (i == 0) {
            return CONSENT_STATUS_UNSPECIFIED;
        }
        if (i == 1) {
            return GRANTED;
        }
        if (i != 2) {
            return null;
        }
        return DENIED;
    }

    public static lr60 zzb() {
        return hx50.d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + gy50.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.b) + " name=" + name() + '>';
    }

    public final int zza() {
        return this.b;
    }
}
