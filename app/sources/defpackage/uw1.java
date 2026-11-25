package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uw1 {
    public final mbo a;
    public final double b;
    public final double c;
    public final double d;

    public uw1(mbo mboVar) {
        this.a = mboVar;
        float[] fArr = mboVar.a;
        float degrees = ((float) Math.toDegrees(fArr[0])) % 360.0f;
        if (degrees != 0.0f && Math.signum(degrees) != Math.signum(360.0f)) {
            degrees += 360.0f;
        }
        this.b = degrees;
        float degrees2 = ((float) Math.toDegrees(fArr[1])) % 360.0f;
        if (degrees2 != 0.0f && Math.signum(degrees2) != Math.signum(360.0f)) {
            degrees2 += 360.0f;
        }
        this.c = degrees2;
        float degrees3 = ((float) Math.toDegrees(fArr[2])) % 360.0f;
        if (degrees3 != 0.0f && Math.signum(degrees3) != Math.signum(360.0f)) {
            degrees3 += 360.0f;
        }
        this.d = degrees3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uw1) && this.a.equals(((uw1) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a.a);
    }

    public final String toString() {
        return "Camera(orientation=" + this.a + ")";
    }
}
