package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kjc extends njc {
    public final long c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kjc(int i, long j, int i2, int i3) {
        super(j);
        i = (i3 & 16) != 0 ? R.dimen.space_16 : i;
        i2 = (i3 & 32) != 0 ? R.dimen.space_16 : i2;
        this.c = j;
        this.d = R.dimen.space_24;
        this.e = R.dimen.space_24;
        this.f = i;
        this.g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kjc)) {
            return false;
        }
        kjc kjcVar = (kjc) obj;
        return this.c == kjcVar.c && this.d == kjcVar.d && this.e == kjcVar.e && this.f == kjcVar.f && this.g == kjcVar.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + d6e.a(this.f, d6e.a(this.e, d6e.a(this.d, d6e.a(R.attr.denaliColorBorderSeparator, Long.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.c, "CommunityGenericDividerModel(id=", ", background=", R.attr.denaliColorBorderSeparator);
        fbu.r(this.d, this.e, ", marginStart=", ", marginEnd=", sbN);
        fbu.r(this.f, this.g, ", marginTop=", ", marginBottom=", sbN);
        sbN.append(")");
        return sbN.toString();
    }
}
