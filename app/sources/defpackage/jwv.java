package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jwv extends nwv {
    public final float b;
    public final float c;

    public jwv(float f, float f2) {
        super(f, f2);
        this.b = f;
        this.c = f2;
    }

    @Override // defpackage.nwv
    public final float a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jwv)) {
            return false;
        }
        jwv jwvVar = (jwv) obj;
        return fp9.b(this.b, jwvVar.b) && fp9.b(this.c, jwvVar.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }

    public final String toString() {
        return u.k("Custom(elevation=", fp9.c(this.b), ", yOffset=", fp9.c(this.c), ")");
    }
}
