package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sws {
    public final boolean a;
    public final boolean b;
    public final x8g c;
    public final int d;
    public final float e;

    public sws(boolean z, boolean z2) {
        x8g x8gVar;
        this.a = z;
        this.b = z2;
        if (z) {
            mx8 mx8Var = mx8.a;
            x8gVar = bx8.s;
        } else {
            mx8 mx8Var2 = mx8.a;
            x8gVar = cx8.I;
        }
        this.c = x8gVar;
        this.d = z ? R.string.unfollow : R.string.follow_member;
        this.e = z2 ? 0.5f : 1.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sws)) {
            return false;
        }
        sws swsVar = (sws) obj;
        return this.a == swsVar.a && this.b == swsVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return yjx.k("FollowStatus(isFollowing=", this.a, ", isUpdating=", this.b, ")");
    }
}
