package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ssm extends ul2 {
    public final List a;
    public final a8k b;
    public final a8e c;

    public ssm(List list, a8k a8kVar, a8e a8eVar) {
        a8eVar.getClass();
        this.a = list;
        this.b = a8kVar;
        this.c = a8eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ssm)) {
            return false;
        }
        ssm ssmVar = (ssm) obj;
        return this.a.equals(ssmVar.a) && this.b.equals(ssmVar.b) && Intrinsics.f(this.c, ssmVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "OnLaunchMapPhotoGalleryEvent(mapPhotos=" + this.a + ", selectedMapPhoto=" + this.b + ", galleryDataManager=" + this.c + ")";
    }
}
