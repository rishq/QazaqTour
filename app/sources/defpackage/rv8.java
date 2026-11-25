package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rv8 implements ky9 {
    public final int a;
    public final int b;

    public rv8(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        hmg.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // defpackage.ky9
    public final void a(qz9 qz9Var) {
        int i = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = i + 1;
            int i4 = qz9Var.b;
            if (i4 <= i3) {
                i = i4;
                break;
            }
            i = (Character.isHighSurrogate(qz9Var.b((i4 - i3) + (-1))) && Character.isLowSurrogate(qz9Var.b(qz9Var.b - i3))) ? i + 2 : i3;
        }
        int iJ = 0;
        for (int i5 = 0; i5 < this.b; i5++) {
            int i6 = iJ + 1;
            int i7 = qz9Var.c;
            ps4 ps4Var = qz9Var.a;
            if (i7 + i6 >= ps4Var.j()) {
                iJ = ps4Var.j() - qz9Var.c;
                break;
            }
            iJ = (Character.isHighSurrogate(qz9Var.b((qz9Var.c + i6) + (-1))) && Character.isLowSurrogate(qz9Var.b(qz9Var.c + i6))) ? iJ + 2 : i6;
        }
        int i8 = qz9Var.c;
        qz9Var.a(i8, iJ + i8);
        int i9 = qz9Var.b;
        qz9Var.a(i9 - i, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rv8)) {
            return false;
        }
        rv8 rv8Var = (rv8) obj;
        return this.a == rv8Var.a && this.b == rv8Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.a);
        sb.append(", lengthAfterCursor=");
        return rr4.p(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
