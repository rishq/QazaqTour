package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v6y extends w6y {
    public final boolean d;
    public final cpy e;
    public final int f;

    public v6y(boolean z, cpy cpyVar, int i) {
        super(new bpy(R.string.tagalong_accept_tag_subtitle), new bpy(R.string.tagalong_accept_tag_button_text), null);
        this.d = z;
        this.e = cpyVar;
        this.f = i;
    }

    @Override // defpackage.w6y
    public final boolean b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v6y)) {
            return false;
        }
        v6y v6yVar = (v6y) obj;
        return this.d == v6yVar.d && this.e.equals(v6yVar.e) && this.f == v6yVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + rr4.b(this.e, Boolean.hashCode(this.d) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InviteAccepted(isVisible=");
        sb.append(this.d);
        sb.append(", title=");
        sb.append(this.e);
        sb.append(", imageRes=");
        return d6e.q(sb, ")", this.f);
    }
}
