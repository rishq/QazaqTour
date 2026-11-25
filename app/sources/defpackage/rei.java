package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rei {
    public final String a;
    public final String b;
    public final List c;
    public final int d;
    public final int e;
    public final int f;
    public final Integer g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final pm9 k;
    public final int l;
    public final lxm m;

    public rei(String str, String str2, List list, int i, int i2, int i3, Integer num, boolean z, boolean z2, pm9 pm9Var, int i4, lxm lxmVar, int i5) {
        num = (i5 & 64) != 0 ? null : num;
        z = (i5 & 128) != 0 ? false : z;
        z2 = (i5 & 1024) != 0 ? false : z2;
        pm9Var = (i5 & 2048) != 0 ? pm9.c : pm9Var;
        i4 = (i5 & 4096) != 0 ? 8 : i4;
        str.getClass();
        str2.getClass();
        list.getClass();
        pm9Var.getClass();
        lxmVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = num;
        this.h = z;
        this.i = true;
        this.j = z2;
        this.k = pm9Var;
        this.l = i4;
        this.m = lxmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rei)) {
            return false;
        }
        rei reiVar = (rei) obj;
        return Intrinsics.f(this.a, reiVar.a) && Intrinsics.f(this.b, reiVar.b) && Intrinsics.f(this.c, reiVar.c) && this.d == reiVar.d && this.e == reiVar.e && this.f == reiVar.f && Intrinsics.f(this.g, reiVar.g) && this.h == reiVar.h && this.i == reiVar.i && this.j == reiVar.j && Intrinsics.f(this.k, reiVar.k) && this.l == reiVar.l && Intrinsics.f(this.m, reiVar.m);
    }

    public final int hashCode() {
        int iA = d6e.a(this.f, d6e.a(this.e, d6e.a(this.d, fbu.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31), 31);
        Integer num = this.g;
        return this.m.hashCode() + d6e.a(this.l, (this.k.hashCode() + jg3.b(jg3.b(jg3.b(jg3.b((iA + (num == null ? 0 : num.hashCode())) * 31, 31, this.h), 31, false), 31, this.i), 31, this.j)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ListBindingModel(name=", this.a, ", description=", this.b, ", thumbnailUrl=");
        sbW.append(this.c);
        sbW.append(", thumbnailVisibility=");
        sbW.append(this.d);
        sbW.append(", drawableResource=");
        h18.o(this.e, this.f, ", fixedImageVisibility=", ", order=", sbW);
        sbW.append(this.g);
        sbW.append(", editMode=");
        sbW.append(this.h);
        sbW.append(", isEmpty=false, showChevron=");
        cy3.r(", isCollaborative=", ", downloadIndicatorViewState=", sbW, this.i, this.j);
        sbW.append(this.k);
        sbW.append(", downloadIndicatorVisibility=");
        sbW.append(this.l);
        sbW.append(", networkConstraintTier=");
        sbW.append(this.m);
        sbW.append(")");
        return sbW.toString();
    }
}
