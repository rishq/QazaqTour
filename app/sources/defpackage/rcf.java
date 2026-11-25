package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rcf {
    public final a8e a;
    public final pd00 b;
    public final List c;

    public rcf(a8e a8eVar, pd00 pd00Var, List list) {
        pd00Var.getClass();
        list.getClass();
        this.a = a8eVar;
        this.b = pd00Var;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rcf) {
            rcf rcfVar = (rcf) obj;
            if (this.a == rcfVar.a && Intrinsics.f(this.b, rcfVar.b) && Intrinsics.f(this.c, rcfVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GuideTrailPhotoGalleryContractParams(galleryDataManager=");
        sb.append(this.a);
        sb.append(", selectedTrailPhoto=");
        sb.append(this.b);
        sb.append(", trailPhotos=");
        return u.l(")", sb, this.c);
    }
}
