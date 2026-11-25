package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iyj extends kyj {
    public final float d;

    public iyj(float f) {
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iyj) && Float.compare(this.d, ((iyj) obj).d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d);
    }

    @Override // defpackage.kyj
    public final String toString() {
        return u.i("Progress(animProgress=", this.d, ")");
    }
}
