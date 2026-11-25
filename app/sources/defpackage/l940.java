package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum l940 implements th60 {
    UNSPECIFIED(0),
    IN_MEMORY(1);

    public static final wku c = new wku(HttpConstants.CR);
    public static final int zzc = 0;
    public static final int zzd = 1;
    public final boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    l940(int i) {
        this.b = i;
    }

    public static l940 zzb(int i) {
        if (i == 0) {
            return UNSPECIFIED;
        }
        if (i != 1) {
            return null;
        }
        return IN_MEMORY;
    }

    public static uh60 zzd() {
        return c;
    }

    public static vh60 zze() {
        return n140.q;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(zza());
    }

    public final int zza() {
        return this.b ? 1 : 0;
    }
}
