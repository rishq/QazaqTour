package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum ga40 implements th60 {
    PLATFORM_UNSPECIFIED(0),
    IOS(1),
    ANDROID(2);

    public static final onu c = new onu(HttpConstants.CR);
    public static final int zzd = 0;
    public static final int zze = 1;
    public static final int zzf = 2;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    ga40(int i) {
        this.b = i;
    }

    public static ga40 zzb(int i) {
        if (i == 0) {
            return PLATFORM_UNSPECIFIED;
        }
        if (i == 1) {
            return IOS;
        }
        if (i != 2) {
            return null;
        }
        return ANDROID;
    }

    public static uh60 zzd() {
        return c;
    }

    public static vh60 zze() {
        return n140.s;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(zza());
    }

    public final int zza() {
        return this.b;
    }
}
