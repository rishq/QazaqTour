package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vbd {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public /* synthetic */ vbd(int i, float f, float f2, float f3) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) == 0 ? 1.0f : 0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vbd)) {
            return false;
        }
        vbd vbdVar = (vbd) obj;
        return Float.compare(this.a, vbdVar.a) == 0 && Float.compare(this.b, vbdVar.b) == 0 && Float.compare(this.c, vbdVar.c) == 0 && Float.compare(this.d, vbdVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + h18.b(h18.b(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Float4(x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", z=");
        sb.append(this.c);
        sb.append(", w=");
        return cy3.m(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public vbd(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public vbd(ubd ubdVar, float f) {
        this(ubdVar.a, ubdVar.b, ubdVar.c, f);
    }
}
