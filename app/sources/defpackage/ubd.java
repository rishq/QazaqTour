package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ubd {
    public final float a;
    public final float b;
    public final float c;

    public ubd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public static ubd a(ubd ubdVar, float f, int i) {
        float f2 = ubdVar.a;
        if ((i & 2) != 0) {
            f = ubdVar.b;
        }
        return new ubd(f2, f, ubdVar.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ubd)) {
            return false;
        }
        ubd ubdVar = (ubd) obj;
        return Float.compare(this.a, ubdVar.a) == 0 && Float.compare(this.b, ubdVar.b) == 0 && Float.compare(this.c, ubdVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + h18.b(Float.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Float3(x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", z=");
        return cy3.m(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
