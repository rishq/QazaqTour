package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum ia40 implements th60 {
    ENUM_FALSE(0),
    ENUM_TRUE(1),
    ENUM_UNKNOWN(1000);

    public static final xpu c = new xpu(HttpConstants.CR);
    public static final int zzd = 0;
    public static final int zze = 1;
    public static final int zzf = 1000;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    ia40(int i) {
        this.b = i;
    }

    public static ia40 zzb(int i) {
        if (i == 0) {
            return ENUM_FALSE;
        }
        if (i == 1) {
            return ENUM_TRUE;
        }
        if (i != 1000) {
            return null;
        }
        return ENUM_UNKNOWN;
    }

    public static uh60 zzd() {
        return c;
    }

    public static vh60 zze() {
        return n140.t;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(zza());
    }

    public final int zza() {
        return this.b;
    }
}
