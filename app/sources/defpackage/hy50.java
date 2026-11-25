package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum hy50 implements nr60 {
    CONSENT_TYPE_UNSPECIFIED(0),
    AD_STORAGE(1),
    ANALYTICS_STORAGE(2),
    AD_USER_DATA(3),
    AD_PERSONALIZATION(4);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    hy50(int i) {
        this.b = i;
    }

    public static hy50 zza(int i) {
        if (i == 0) {
            return CONSENT_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return AD_STORAGE;
        }
        if (i == 2) {
            return ANALYTICS_STORAGE;
        }
        if (i == 3) {
            return AD_USER_DATA;
        }
        if (i != 4) {
            return null;
        }
        return AD_PERSONALIZATION;
    }

    public static lr60 zzb() {
        return hx50.e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + hy50.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.b) + " name=" + name() + '>';
    }

    public final int zza() {
        return this.b;
    }
}
