package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ea4 {
    public static final /* synthetic */ int e = 0;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    static {
        new ea4(R.dimen.space_24, 0, 14);
    }

    public /* synthetic */ ea4(int i, int i2, int i3) {
        this(i, (i3 & 2) != 0 ? R.dimen.spacer_empty : i2, (i3 & 4) != 0 ? R.dimen.spacer_empty : R.dimen.space_24, (i3 & 8) == 0 ? R.dimen.space_24 : R.dimen.spacer_empty);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ea4)) {
            return false;
        }
        ea4 ea4Var = (ea4) obj;
        return this.a == ea4Var.a && this.b == ea4Var.b && this.c == ea4Var.c && this.d == ea4Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return rr4.g(this.c, this.d, ", endRes=", ")", d6e.s(this.a, this.b, "CardPaddingModel(bottomRes=", ", topRes=", ", startRes="));
    }

    public ea4(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }
}
