package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bbj implements dbj {
    public static final bbj a = new bbj();
    public static final uaj b = uaj.LowPower;
    public static final short c = 30000;
    public static final float d = 1000.0f;

    @Override // defpackage.dbj
    public final long a() {
        return 0L;
    }

    @Override // defpackage.dbj
    public final Long b() {
        return Long.valueOf(c);
    }

    @Override // defpackage.dbj
    public final long c() {
        return 60000L;
    }

    @Override // defpackage.dbj
    public final uaj d() {
        return b;
    }

    @Override // defpackage.dbj
    public final float e() {
        return d;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof bbj);
    }

    public final int hashCode() {
        return -1419405359;
    }

    public final String toString() {
        return "LowAccuracy";
    }
}
