package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f7l {
    public final long a = System.nanoTime();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f7l) && this.a == ((f7l) obj).a && Float.compare(1.0f, 1.0f) == 0;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + h18.b(Long.hashCode(this.a) * 31, 1.0f, 31);
    }

    public final String toString() {
        return d6e.j(this.a, "PlayingAnimation(startTime=", ", speed=1.0, loop=true)");
    }
}
