package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ra40 {
    public static final ra40 d = new ra40(1.0f, 1.0f);
    public final float a;
    public final float b;
    public final int c;

    static {
        int i = vi50.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public ra40(float f, float f2) {
        i150.d(f > 0.0f);
        i150.d(f2 > 0.0f);
        this.a = f;
        this.b = f2;
        this.c = Math.round(f * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ra40.class == obj.getClass()) {
            ra40 ra40Var = (ra40) obj;
            if (this.a == ra40Var.a && this.b == ra40Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.b) + ((Float.floatToRawIntBits(this.a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.a), Float.valueOf(this.b)};
        int i = vi50.a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
