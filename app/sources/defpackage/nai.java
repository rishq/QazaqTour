package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nai implements pai {
    public final float a;

    public nai(float f) {
        this.a = f;
    }

    @Override // defpackage.pai
    public final rai a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nai) && Float.compare(this.a, ((nai) obj).a) == 0;
    }

    @Override // defpackage.pai
    public final cpy getLabel() {
        return null;
    }

    public final int hashCode() {
        return Float.hashCode(this.a) * 31;
    }

    public final String toString() {
        return u.i("PercentOffset(label=null, percent=", this.a, ", markerColors=null)");
    }
}
