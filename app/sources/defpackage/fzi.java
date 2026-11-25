package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class fzi extends qzi {
    public static final ezi Companion = new ezi();
    public final boolean d;
    public final long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fzi(long j, boolean z, int i, boolean z2) {
        super(z, 0);
        if (7 != (i & 7)) {
            waj.j0(i, 7, dzi.a.getDescriptor());
            throw null;
        }
        this.d = z2;
        this.e = j;
    }

    public final long b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fzi)) {
            return false;
        }
        fzi fziVar = (fzi) obj;
        return this.d == fziVar.d && this.e == fziVar.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + (Boolean.hashCode(this.d) * 31);
    }

    public final String toString() {
        return "CustomRoutesAndMaps(isCurrentSelfUser=" + this.d + ", userRemoteId=" + this.e + ")";
    }

    public fzi(boolean z, long j) {
        super(z);
        this.d = z;
        this.e = j;
    }
}
