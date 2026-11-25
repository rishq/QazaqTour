package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jyf extends kyf {
    public final float a;

    public jyf(float f) {
        this.a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jyf) && r2j.C(this.a, ((jyf) obj).a);
    }

    public final int hashCode() {
        return r2j.I(this.a);
    }

    public final String toString() {
        return d6e.B("Visible(resultsBottomSheetExpandedOffset=", r2j.W(this.a), ")");
    }
}
