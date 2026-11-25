package defpackage;

import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cu40 {
    public final byte a;
    public final int b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public cu40(int i, int i2, int i3) {
        this.a = i;
        this.c = i2;
        this.b = i3;
    }

    public static cu40 a(zzr zzrVar) {
        if (zzrVar.e) {
            return new cu40(3, 0, 0);
        }
        if (zzrVar.j) {
            return new cu40(2, 0, 0);
        }
        return zzrVar.i ? new cu40(0, 0, 0) : new cu40(1, zzrVar.g, zzrVar.d);
    }

    public final boolean b() {
        return this.a == 3;
    }
}
