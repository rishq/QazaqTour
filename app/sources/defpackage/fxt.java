package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fxt implements jxt {
    public final ixt a;
    public final int b;

    public fxt(ixt ixtVar) {
        int i;
        ixtVar.getClass();
        this.a = ixtVar;
        int i2 = ext.a[ixtVar.ordinal()];
        if (i2 == 1) {
            i = R.string.custom_routes_route_assistant_error_title;
        } else {
            if (i2 != 2) {
                k530.a();
                throw null;
            }
            i = R.string.custom_routes_route_assistant_error_descriptions_title;
        }
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fxt) && this.a == ((fxt) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Error(reason=" + this.a + ")";
    }
}
