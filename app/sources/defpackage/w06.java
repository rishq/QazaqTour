package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w06 extends y06 {
    public final long b;

    public w06(long j) {
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w06) && this.b == ((w06) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.blocked_members_description) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.b, "ConnectionHeaderMessageModel(id=", ", message=", R.string.blocked_members_description);
        sbN.append(")");
        return sbN.toString();
    }
}
