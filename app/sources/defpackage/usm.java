package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class usm extends ul2 {
    public final List a;
    public final pd00 b;
    public final a8e c;

    public usm(a8e a8eVar, pd00 pd00Var, List list) {
        pd00Var.getClass();
        a8eVar.getClass();
        this.a = list;
        this.b = pd00Var;
        this.c = a8eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof usm)) {
            return false;
        }
        usm usmVar = (usm) obj;
        return this.a.equals(usmVar.a) && Intrinsics.f(this.b, usmVar.b) && Intrinsics.f(this.c, usmVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "OnLaunchTrailPhotoGalleryEvent(trailPhotos=" + this.a + ", selectedTrailPhoto=" + this.b + ", galleryDataManager=" + this.c + ")";
    }
}
