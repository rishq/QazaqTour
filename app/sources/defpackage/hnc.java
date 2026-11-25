package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class hnc extends inc {
    public static final gnc Companion = new gnc();
    public static final xvh[] e;
    public final String b;
    public final List c;
    public final List d;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        e = new xvh[]{null, myh.a(f2iVar, new jyb((byte) 24)), myh.a(f2iVar, new jyb((byte) 25))};
    }

    public /* synthetic */ hnc(int i, String str, List list, List list2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, fnc.a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.c = list;
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hnc)) {
            return false;
        }
        hnc hncVar = (hnc) obj;
        return Intrinsics.f(this.b, hncVar.b) && Intrinsics.f(this.c, hncVar.c) && Intrinsics.f(this.d, hncVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.b(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FromNotification(postId=");
        sb.append(this.b);
        sb.append(", commentIds=");
        sb.append(this.c);
        sb.append(", notificationIds=");
        return u.l(")", sb, this.d);
    }

    public hnc(String str, List list, List list2) {
        str.getClass();
        list.getClass();
        list2.getClass();
        this.b = str;
        this.c = list;
        this.d = list2;
    }
}
