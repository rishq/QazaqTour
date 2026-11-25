package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class clj extends dlj {
    public final float a;

    public clj(float f) {
        this.a = f;
    }

    @Override // defpackage.dlj
    public final float a(elj eljVar) {
        eljVar.getClass();
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof clj) {
            return Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.a, ((clj) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a) + (Float.hashCode(0.0f) * 31);
    }

    public final String toString() {
        return u.i("Progress(min=0.0, max=", this.a, ")");
    }
}
