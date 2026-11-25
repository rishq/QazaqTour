package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class er50 implements cr50 {
    public final String a;

    public er50(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof er50) {
            return this.a.equals(((er50) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
