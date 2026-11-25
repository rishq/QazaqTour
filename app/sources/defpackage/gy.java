package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gy {
    public final cpy a;
    public final fy b;
    public final List c;

    public gy(cpy cpyVar, fy fyVar, List list) {
        fyVar.getClass();
        list.getClass();
        this.a = cpyVar;
        this.b = fyVar;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy)) {
            return false;
        }
        gy gyVar = (gy) obj;
        return this.a.equals(gyVar.a) && this.b == gyVar.b && Intrinsics.f(this.c, gyVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AlertGroupViewState(title=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", alerts=");
        return u.l(")", sb, this.c);
    }
}
