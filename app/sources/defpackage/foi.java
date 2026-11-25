package defpackage;

import com.alltrails.alltrails.ui.content.ListId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class foi extends goi {
    public final ListId a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final pm9 f;

    public foi(ListId listId, String str, String str2, boolean z, boolean z2, pm9 pm9Var) {
        str.getClass();
        pm9Var.getClass();
        this.a = listId;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = z2;
        this.f = pm9Var;
    }

    public static foi j(foi foiVar, pm9 pm9Var, int i) {
        ListId listId = foiVar.a;
        String str = foiVar.b;
        String str2 = foiVar.c;
        boolean z = foiVar.d;
        foiVar.getClass();
        boolean z2 = (i & 32) != 0 ? foiVar.e : false;
        if ((i & 64) != 0) {
            pm9Var = foiVar.f;
        }
        pm9 pm9Var2 = pm9Var;
        foiVar.getClass();
        foiVar.getClass();
        str.getClass();
        pm9Var2.getClass();
        return new foi(listId, str, str2, z, z2, pm9Var2);
    }

    @Override // defpackage.goi
    public final String b() {
        return this.c;
    }

    @Override // defpackage.goi
    public final pm9 c() {
        return this.f;
    }

    @Override // defpackage.goi
    public final boolean d() {
        return false;
    }

    @Override // defpackage.goi
    public final boolean e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof foi)) {
            return false;
        }
        foi foiVar = (foi) obj;
        return this.a.equals(foiVar.a) && Intrinsics.f(this.b, foiVar.b) && this.c.equals(foiVar.c) && this.d == foiVar.d && this.e == foiVar.e && Intrinsics.f(this.f, foiVar.f);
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
        return null;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + ((this.f.hashCode() + jg3.b(jg3.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 961, this.d), 31, this.e)) * 31);
    }

    @Override // defpackage.goi
    public final boolean i() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FavoritesListUiModel(listId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", description=");
        hza.j(this.c, ", isEmpty=", ", order=null, editMode=", sb, this.d);
        sb.append(this.e);
        sb.append(", downloadIndicatorViewState=");
        sb.append(this.f);
        sb.append(", downloadable=false)");
        return sb.toString();
    }
}
