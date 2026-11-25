package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b7y {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final a7y e;
    public final List f;

    public b7y(boolean z, boolean z2, boolean z3, boolean z4, a7y a7yVar, List list) {
        list.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = a7yVar;
        this.f = list;
    }

    public static b7y a(b7y b7yVar, boolean z, boolean z2, boolean z3, boolean z4, a7y a7yVar, ArrayList arrayList, int i) {
        if ((i & 1) != 0) {
            z = b7yVar.a;
        }
        boolean z5 = z;
        if ((i & 2) != 0) {
            z2 = b7yVar.b;
        }
        boolean z6 = z2;
        if ((i & 4) != 0) {
            z3 = b7yVar.c;
        }
        boolean z7 = z3;
        if ((i & 8) != 0) {
            z4 = b7yVar.d;
        }
        boolean z8 = z4;
        if ((i & 16) != 0) {
            a7yVar = b7yVar.e;
        }
        a7y a7yVar2 = a7yVar;
        List list = arrayList;
        if ((i & 32) != 0) {
            list = b7yVar.f;
        }
        List list2 = list;
        b7yVar.getClass();
        list2.getClass();
        return new b7y(z5, z6, z7, z8, a7yVar2, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b7y)) {
            return false;
        }
        b7y b7yVar = (b7y) obj;
        return this.a == b7yVar.a && this.b == b7yVar.b && this.c == b7yVar.c && this.d == b7yVar.d && this.e.equals(b7yVar.e) && Intrinsics.f(this.f, b7yVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + jg3.b(jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d)) * 31);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("TagalongDrawerViewState(showDrawer=", this.a, ", showDrawerCta=", this.b, ", disableCta=");
        cy3.r(", isViewerActivityOwner=", ", owner=", sbE, this.c, this.d);
        sbE.append(this.e);
        sbE.append(", tagalongs=");
        sbE.append(this.f);
        sbE.append(")");
        return sbE.toString();
    }
}
