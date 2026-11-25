package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q8z {
    public final int a;
    public final p8z b;
    public final boolean c;

    public q8z(int i, p8z p8zVar) {
        p8zVar.getClass();
        this.a = i;
        this.b = p8zVar;
        this.c = p8zVar.isPlaying();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q8z)) {
            return false;
        }
        q8z q8zVar = (q8z) obj;
        return this.a == q8zVar.a && this.b == q8zVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TourPlaybackState(progress=" + this.a + ", state=" + this.b + ")";
    }
}
