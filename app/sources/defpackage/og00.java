package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class og00 implements eh00 {
    public final List a;
    public final List b;

    public og00() {
        y9a y9aVar = y9a.b;
        y9aVar.getClass();
        y9aVar.getClass();
        this.a = y9aVar;
        this.b = y9aVar;
    }

    @Override // defpackage.fh00
    public final String a() {
        return "trail_route_closed_collapsed_image_id";
    }

    @Override // defpackage.fh00
    public final int b() {
        return R.drawable.map_pin_collapsed_closed;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof og00)) {
            return false;
        }
        og00 og00Var = (og00) obj;
        return this.a.equals(og00Var.a) && this.b.equals(og00Var.b);
    }

    public final int hashCode() {
        return fbu.b(fbu.b(Integer.hashCode(R.drawable.map_pin_collapsed_closed) * 31, 31, this.a), 31, this.b);
    }

    public final String toString() {
        return u.l(", contentZone=null)", yjx.o("ClosedCollapsed(imageResId=", R.drawable.map_pin_collapsed_closed, ", stretchX=", this.a, ", stretchY="), this.b);
    }
}
