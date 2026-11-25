package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u1x {
    public static final tjf c;
    public static final u1x d;
    public final tfg a;
    public final l3w b;

    static {
        tjf tjfVar = new tjf(new bpy(R.string.parks_passport_stamp_book_share_message), null, tjf.d);
        c = tjfVar;
        d = new u1x(isg.H(new e1x[0]), new j3w(tjfVar));
    }

    public u1x(tfg tfgVar, l3w l3wVar) {
        this.a = tfgVar;
        this.b = l3wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1x)) {
            return false;
        }
        u1x u1xVar = (u1x) obj;
        return this.a.equals(u1xVar.a) && this.b.equals(u1xVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "StampShareViewState(items=" + this.a + ", shareViewState=" + this.b + ")";
    }
}
