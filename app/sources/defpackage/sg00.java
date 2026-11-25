package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sg00 implements eh00 {
    public final List a;
    public final List b;

    public sg00() {
        y9a y9aVar = y9a.b;
        y9aVar.getClass();
        y9aVar.getClass();
        this.a = y9aVar;
        this.b = y9aVar;
    }

    @Override // defpackage.fh00
    public final String a() {
        return "trail_route_completed_collapsed_image_id";
    }

    @Override // defpackage.fh00
    public final int b() {
        return R.drawable.map_pin_collapsed_completed;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sg00)) {
            return false;
        }
        sg00 sg00Var = (sg00) obj;
        return this.a.equals(sg00Var.a) && this.b.equals(sg00Var.b);
    }

    public final int hashCode() {
        return fbu.b(fbu.b(Integer.hashCode(R.drawable.map_pin_collapsed_completed) * 31, 31, this.a), 31, this.b);
    }

    public final String toString() {
        return u.l(", contentZone=null)", yjx.o("CompletedCollapsed(imageResId=", R.drawable.map_pin_collapsed_completed, ", stretchX=", this.a, ", stretchY="), this.b);
    }
}
