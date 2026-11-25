package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uak extends rak {
    public final String b;
    public final long c;
    public final List d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uak(String str, List list, long j) {
        super(str);
        list.getClass();
        this.b = str;
        this.c = j;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uak)) {
            return false;
        }
        uak uakVar = (uak) obj;
        return this.b.equals(uakVar.b) && this.c == uakVar.c && Intrinsics.f(this.d, uakVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.c, "TrailPhotoSelection(source=", this.b, ", selectedRemoteId=");
        sbT.append(", allPhotos=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
