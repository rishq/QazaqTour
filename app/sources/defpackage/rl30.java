package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rl30 {
    public int a;
    public long b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rl30)) {
            return false;
        }
        rl30 rl30Var = (rl30) obj;
        return this.a == rl30Var.a && this.b == rl30Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RecordingMetric(sampleCount=" + this.a + ", total=" + this.b + ")";
    }
}
