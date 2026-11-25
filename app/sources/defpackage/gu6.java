package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.service.privacy.a;
import com.alltrails.alltrails.ui.content.ListId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gu6 {
    public final String a;
    public final String b;
    public final tt6 c;
    public final ListId d;
    public final int e;
    public final int f;
    public final a g;
    public final boolean h;
    public final boolean i;
    public final ck0 j;

    public gu6(String str, String str2, tt6 tt6Var, ListId listId, int i, int i2, a aVar, boolean z, boolean z2, ck0 ck0Var) {
        tt6Var.getClass();
        aVar.getClass();
        ck0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = tt6Var;
        this.d = listId;
        this.e = i;
        this.f = i2;
        this.g = aVar;
        this.h = z;
        this.i = z2;
        this.j = ck0Var;
    }

    public static gu6 a(gu6 gu6Var, String str, String str2, tt6 tt6Var, ListId listId, int i, a aVar, boolean z, ck0 ck0Var, int i2) {
        if ((i2 & 1) != 0) {
            str = gu6Var.a;
        }
        String str3 = str;
        if ((i2 & 2) != 0) {
            str2 = gu6Var.b;
        }
        String str4 = str2;
        tt6 tt6Var2 = (i2 & 4) != 0 ? gu6Var.c : tt6Var;
        ListId listId2 = (i2 & 8) != 0 ? gu6Var.d : listId;
        int i3 = (i2 & 16) != 0 ? gu6Var.e : i;
        int i4 = (i2 & 32) != 0 ? gu6Var.f : R.string.empty;
        a aVar2 = (i2 & 64) != 0 ? gu6Var.g : aVar;
        boolean z2 = (i2 & 128) != 0 ? gu6Var.h : false;
        boolean z3 = (i2 & 256) != 0 ? gu6Var.i : z;
        ck0 ck0Var2 = (i2 & 512) != 0 ? gu6Var.j : ck0Var;
        gu6Var.getClass();
        tt6Var2.getClass();
        aVar2.getClass();
        ck0Var2.getClass();
        return new gu6(str3, str4, tt6Var2, listId2, i3, i4, aVar2, z2, z3, ck0Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gu6)) {
            return false;
        }
        gu6 gu6Var = (gu6) obj;
        return this.a.equals(gu6Var.a) && this.b.equals(gu6Var.b) && Intrinsics.f(this.c, gu6Var.c) && this.d.equals(gu6Var.d) && this.e == gu6Var.e && this.f == gu6Var.f && Intrinsics.f(this.g, gu6Var.g) && this.h == gu6Var.h && this.i == gu6Var.i && this.j == gu6Var.j;
    }

    public final int hashCode() {
        return this.j.hashCode() + jg3.b(jg3.b((this.g.hashCode() + d6e.a(this.f, d6e.a(this.e, (this.d.hashCode() + ((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31, 31), 31)) * 31, 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CreateListViewState(name=", this.a, ", description=", this.b, ", editMode=");
        sbW.append(this.c);
        sbW.append(", listId=");
        sbW.append(this.d);
        sbW.append(", inputNameError=");
        h18.o(this.e, this.f, ", inputDescriptionError=", ", privacyLevel=", sbW);
        sbW.append(this.g);
        sbW.append(", loading=");
        sbW.append(this.h);
        sbW.append(", isCollaborative=");
        sbW.append(this.i);
        sbW.append(", creationScreen=");
        sbW.append(this.j);
        sbW.append(")");
        return sbW.toString();
    }
}
