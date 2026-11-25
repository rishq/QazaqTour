package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sg20 {
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public sg20(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sg20)) {
            return false;
        }
        sg20 sg20Var = (sg20) obj;
        return this.a.equals(sg20Var.a) && this.b == sg20Var.b && this.c == sg20Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoCarouselState(items=");
        sb.append(this.a);
        sb.append(", canAddVideo=");
        sb.append(this.b);
        sb.append(", hasAttemptedLoad=");
        return u.m(")", sb, this.c);
    }
}
