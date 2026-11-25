package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.Image;
import com.mapbox.maps.ImageContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uex {
    public final String a;
    public final Image b;
    public final Float c;
    public final List d;
    public final List e;
    public final ImageContent f;

    public uex(String str, Image image, Float f, List list, List list2, ImageContent imageContent) {
        str.getClass();
        image.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = image;
        this.c = f;
        this.d = list;
        this.e = list2;
        this.f = imageContent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uex)) {
            return false;
        }
        uex uexVar = (uex) obj;
        return Intrinsics.f(this.a, uexVar.a) && Intrinsics.f(this.b, uexVar.b) && Intrinsics.f(this.c, uexVar.c) && Intrinsics.f(this.d, uexVar.d) && Intrinsics.f(this.e, uexVar.e) && Intrinsics.f(this.f, uexVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Float f = this.c;
        int iB = fbu.b(fbu.b((iHashCode + (f == null ? 0 : f.hashCode())) * 961, 31, this.d), 31, this.e);
        ImageContent imageContent = this.f;
        return iB + (imageContent != null ? imageContent.hashCode() : 0);
    }

    public final String toString() {
        return "StyleImage(imageId=" + this.a + ", image=" + this.b + ", scale=" + this.c + ", sdf=false, stretchX=" + this.d + ", stretchY=" + this.e + ", content=" + this.f + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
