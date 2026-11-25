package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mjc extends njc {
    public final long c;

    public mjc(long j) {
        super(j);
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mjc) && this.c == ((mjc) obj).c;
    }

    public final int hashCode() {
        return Integer.hashCode(R.dimen.space_16) + (Long.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.c, "Spacing(id=", ", dimenId=", R.dimen.space_16);
        sbN.append(")");
        return sbN.toString();
    }
}
