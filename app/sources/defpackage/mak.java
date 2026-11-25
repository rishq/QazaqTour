package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mak extends rak {
    public final String b;
    public final a8k c;
    public final List d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mak(a8k a8kVar, String str, List list) {
        super(str);
        str.getClass();
        a8kVar.getClass();
        list.getClass();
        this.b = str;
        this.c = a8kVar;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mak)) {
            return false;
        }
        mak makVar = (mak) obj;
        return Intrinsics.f(this.b, makVar.b) && Intrinsics.f(this.c, makVar.c) && Intrinsics.f(this.d, makVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapPhotoSelection(source=");
        sb.append(this.b);
        sb.append(", selectedPhoto=");
        sb.append(this.c);
        sb.append(", allPhotos=");
        return u.l(")", sb, this.d);
    }
}
