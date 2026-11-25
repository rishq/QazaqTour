package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p5q implements w5q {
    public final k5q a;

    public p5q(k5q k5qVar) {
        this.a = k5qVar;
        k5qVar.getCommand();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p5q) && this.a == ((p5q) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RecorderCommand(command=" + this.a + ")";
    }
}
