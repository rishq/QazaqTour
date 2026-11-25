package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qf00 implements fh00 {
    public final List a;
    public final List b;

    public qf00() {
        y9a y9aVar = y9a.b;
        y9aVar.getClass();
        y9aVar.getClass();
        this.a = y9aVar;
        this.b = y9aVar;
    }

    @Override // defpackage.fh00
    public final String a() {
        throw null;
    }

    @Override // defpackage.fh00
    public final int b() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qf00)) {
            return false;
        }
        qf00 qf00Var = (qf00) obj;
        return this.a.equals(qf00Var.a) && this.b.equals(qf00Var.b);
    }

    public final int hashCode() {
        return fbu.b(fbu.b(Integer.hashCode(R.drawable.map_pin_custom_route_selected) * 31, 31, this.a), 31, this.b);
    }

    public final String toString() {
        return u.l(", contentZone=null)", yjx.o("Selected(imageResId=", R.drawable.map_pin_custom_route_selected, ", stretchX=", this.a, ", stretchY="), this.b);
    }
}
