package defpackage;

import com.mapbox.maps.ImageContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bg00 implements mg00 {
    public final int a;
    public final List b;
    public final List c;
    public final ImageContent d;

    public bg00(int i, List list, List list2, ImageContent imageContent) {
        list.getClass();
        list2.getClass();
        this.a = i;
        this.b = list;
        this.c = list2;
        this.d = imageContent;
    }

    @Override // defpackage.fh00
    public final String a() {
        return "trail_head_completed_selected_image_id";
    }

    @Override // defpackage.fh00
    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg00)) {
            return false;
        }
        bg00 bg00Var = (bg00) obj;
        return this.a == bg00Var.a && Intrinsics.f(this.b, bg00Var.b) && Intrinsics.f(this.c, bg00Var.c) && Intrinsics.f(this.d, bg00Var.d);
    }

    public final int hashCode() {
        int iB = fbu.b(fbu.b(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        ImageContent imageContent = this.d;
        return iB + (imageContent == null ? 0 : imageContent.hashCode());
    }

    public final String toString() {
        return yjx.l(yjx.o("CompletedSelected(imageResId=", this.a, ", stretchX=", this.b, ", stretchY="), this.c, ", contentZone=", this.d, ")");
    }
}
