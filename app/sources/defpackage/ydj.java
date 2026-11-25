package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ydj {
    public static final ydj c = new ydj(r4g.BASIC, true);
    public final r4g a;
    public final boolean b;

    public ydj(r4g r4gVar, boolean z) {
        r4gVar.getClass();
        this.a = r4gVar;
        this.b = z;
    }

    public static ydj a(r4g r4gVar, boolean z) {
        r4gVar.getClass();
        return new ydj(r4gVar, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ydj)) {
            return false;
        }
        ydj ydjVar = (ydj) obj;
        return this.a == ydjVar.a && this.b == ydjVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LogLevelPickerViewState(networkLogLevel=" + this.a + ", loading=" + this.b + ")";
    }
}
