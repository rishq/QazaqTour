package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.contentlist.collablists.CollabListSnackbarConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lg6 {
    public final List a;
    public final List b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final CollabListSnackbarConfig g;
    public final qzi h;
    public final lxm i;
    public final boolean j;

    public lg6(List list, List list2, boolean z, boolean z2, boolean z3, boolean z4, CollabListSnackbarConfig collabListSnackbarConfig, qzi qziVar, lxm lxmVar, boolean z5) {
        list.getClass();
        list2.getClass();
        lxmVar.getClass();
        this.a = list;
        this.b = list2;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = collabListSnackbarConfig;
        this.h = qziVar;
        this.i = lxmVar;
        this.j = z5;
    }

    public static lg6 a(lg6 lg6Var, List list, List list2, boolean z, boolean z2, boolean z3, boolean z4, qzi qziVar, lxm lxmVar, boolean z5, int i) {
        if ((i & 1) != 0) {
            list = lg6Var.a;
        }
        List list3 = list;
        if ((i & 2) != 0) {
            list2 = lg6Var.b;
        }
        List list4 = list2;
        if ((i & 4) != 0) {
            z = lg6Var.c;
        }
        boolean z6 = z;
        if ((i & 8) != 0) {
            z2 = lg6Var.d;
        }
        boolean z7 = z2;
        boolean z8 = (i & 16) != 0 ? lg6Var.e : z3;
        boolean z9 = (i & 32) != 0 ? lg6Var.f : z4;
        lg6Var.getClass();
        lg6Var.getClass();
        CollabListSnackbarConfig collabListSnackbarConfig = lg6Var.g;
        qzi qziVar2 = (i & 512) != 0 ? lg6Var.h : qziVar;
        lxm lxmVar2 = (i & 1024) != 0 ? lg6Var.i : lxmVar;
        boolean z10 = (i & 2048) != 0 ? lg6Var.j : z5;
        lg6Var.getClass();
        list3.getClass();
        list4.getClass();
        lxmVar2.getClass();
        return new lg6(list3, list4, z6, z7, z8, z9, collabListSnackbarConfig, qziVar2, lxmVar2, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lg6)) {
            return false;
        }
        lg6 lg6Var = (lg6) obj;
        return Intrinsics.f(this.a, lg6Var.a) && Intrinsics.f(this.b, lg6Var.b) && this.c == lg6Var.c && this.d == lg6Var.d && this.e == lg6Var.e && this.f == lg6Var.f && this.g.equals(lg6Var.g) && Intrinsics.f(this.h, lg6Var.h) && Intrinsics.f(this.i, lg6Var.i) && this.j == lg6Var.j;
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + d6e.a(R.string.saved_filter_hint_list, jg3.b(jg3.b(jg3.b(jg3.b(jg3.b(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, false), 31)) * 31;
        qzi qziVar = this.h;
        int iHashCode2 = qziVar != null ? qziVar.hashCode() : 0;
        return Boolean.hashCode(this.j) + ((this.i.hashCode() + ((iHashCode + iHashCode2) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("ContentListViewState(contentListUiModels=", ", contentListUiModelsReorderable=", ", requiresSync=", this.a, this.b);
        cy3.r(", isRefreshing=", ", isEditMode=", sbX, this.c, this.d);
        cy3.r(", isFiltered=", ", showNavigateOnCard=false, filterHintTextResourceId=", sbX, this.e, this.f);
        sbX.append(R.string.saved_filter_hint_list);
        sbX.append(", toastConfig=");
        sbX.append(this.g);
        sbX.append(", loadConfig=");
        sbX.append(this.h);
        sbX.append(", networkConstraintTier=");
        sbX.append(this.i);
        sbX.append(", isUploadingRoute=");
        return u.m(")", sbX, this.j);
    }
}
