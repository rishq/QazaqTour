package defpackage;

import com.alltrails.alltrails.ui.content.ListId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class doi extends goi {
    public final ListId a;
    public final String b;
    public final String c;
    public final Boolean d;
    public final boolean e;
    public final fy10 f;
    public final Integer g;
    public final boolean h;
    public final pm9 i;
    public final String j;

    public doi(ListId listId, String str, String str2, Boolean bool, boolean z, fy10 fy10Var, Integer num, boolean z2, pm9 pm9Var) {
        str.getClass();
        fy10Var.getClass();
        pm9Var.getClass();
        this.a = listId;
        this.b = str;
        this.c = str2;
        this.d = bool;
        this.e = z;
        this.f = fy10Var;
        this.g = num;
        this.h = z2;
        this.i = pm9Var;
        i2l metadata = fy10Var.getMetadata();
        this.j = metadata != null ? metadata.getCreatedAt() : null;
    }

    public static doi j(doi doiVar, boolean z, fy10 fy10Var, Integer num, pm9 pm9Var, int i) {
        ListId listId = doiVar.a;
        String str = doiVar.b;
        String str2 = doiVar.c;
        Boolean bool = doiVar.d;
        if ((i & 16) != 0) {
            z = doiVar.e;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            fy10Var = doiVar.f;
        }
        fy10 fy10Var2 = fy10Var;
        if ((i & 64) != 0) {
            num = doiVar.g;
        }
        Integer num2 = num;
        boolean z3 = doiVar.h;
        if ((i & 256) != 0) {
            pm9Var = doiVar.i;
        }
        pm9 pm9Var2 = pm9Var;
        doiVar.getClass();
        doiVar.getClass();
        listId.getClass();
        str.getClass();
        str2.getClass();
        fy10Var2.getClass();
        pm9Var2.getClass();
        return new doi(listId, str, str2, bool, z2, fy10Var2, num2, z3, pm9Var2);
    }

    @Override // defpackage.goi
    public final String b() {
        return this.c;
    }

    @Override // defpackage.goi
    public final pm9 c() {
        return this.i;
    }

    @Override // defpackage.goi
    public final boolean e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof doi)) {
            return false;
        }
        doi doiVar = (doi) obj;
        return Intrinsics.f(this.a, doiVar.a) && Intrinsics.f(this.b, doiVar.b) && Intrinsics.f(this.c, doiVar.c) && Intrinsics.f(this.d, doiVar.d) && this.e == doiVar.e && Intrinsics.f(this.f, doiVar.f) && Intrinsics.f(this.g, doiVar.g) && this.h == doiVar.h && Intrinsics.f(this.i, doiVar.i);
    }

    @Override // defpackage.goi
    public final ListId f() {
        return this.a;
    }

    @Override // defpackage.goi
    public final String g() {
        return this.b;
    }

    @Override // defpackage.goi
    public final Integer h() {
        return this.g;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Boolean bool = this.d;
        int iHashCode = (this.f.hashCode() + jg3.b((iA + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.e)) * 31;
        Integer num = this.g;
        return Boolean.hashCode(false) + ((this.i.hashCode() + jg3.b((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.h)) * 31);
    }

    @Override // defpackage.goi
    public final boolean i() {
        return this.h;
    }

    public final fy10 k() {
        return this.f;
    }

    public final String toString() {
        return "CustomListUiModel(listId=" + this.a + ", name=" + this.b + ", description=" + this.c + ", isEmpty=" + this.d + ", editMode=" + this.e + ", list=" + this.f + ", order=" + this.g + ", isCollaborative=" + this.h + ", downloadIndicatorViewState=" + this.i + ", downloadable=false)";
    }

    public doi(ListId listId, String str, String str2, Boolean bool, fy10 fy10Var, boolean z) {
        this(listId, str, str2, bool, false, fy10Var, fy10Var.getOrder(), z, pm9.c);
    }
}
