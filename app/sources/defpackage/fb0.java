package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class fb0 implements fsp {
    public static final eb0 Companion = new eb0();
    public static final fb0 b = new fb0(60);
    public static final fb0 c = new fb0(15);
    public final int a;

    public /* synthetic */ fb0(int i, int i2) {
        if (1 == (i & 1)) {
            this.a = i2;
        } else {
            waj.j0(i, 1, db0.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fb0) && this.a == ((fb0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.h(this.a, "AmplitudeLocationBatchingPayload(maxUpdateIntervalSeconds=", ")");
    }

    public fb0(int i) {
        this.a = i;
    }
}
