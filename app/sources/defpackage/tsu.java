package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tsu implements p73 {
    public final ssu b;
    public final uo9 c;
    public final wo9 d;
    public final List e;
    public final boolean f;
    public final dru g;

    public tsu(ssu ssuVar, uo9 uo9Var, wo9 wo9Var, List list, boolean z, dru druVar) {
        ssuVar.getClass();
        uo9Var.getClass();
        wo9Var.getClass();
        list.getClass();
        druVar.getClass();
        this.b = ssuVar;
        this.c = uo9Var;
        this.d = wo9Var;
        this.e = list;
        this.f = z;
        this.g = druVar;
    }

    public static tsu c(tsu tsuVar, ssu ssuVar, uo9 uo9Var, wo9 wo9Var, ArrayList arrayList, boolean z, dru druVar, int i) {
        if ((i & 1) != 0) {
            ssuVar = tsuVar.b;
        }
        ssu ssuVar2 = ssuVar;
        if ((i & 2) != 0) {
            uo9Var = tsuVar.c;
        }
        uo9 uo9Var2 = uo9Var;
        if ((i & 4) != 0) {
            wo9Var = tsuVar.d;
        }
        wo9 wo9Var2 = wo9Var;
        List list = arrayList;
        if ((i & 8) != 0) {
            list = tsuVar.e;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            z = tsuVar.f;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            druVar = tsuVar.g;
        }
        dru druVar2 = druVar;
        tsuVar.getClass();
        ssuVar2.getClass();
        uo9Var2.getClass();
        wo9Var2.getClass();
        list2.getClass();
        druVar2.getClass();
        return new tsu(ssuVar2, uo9Var2, wo9Var2, list2, z2, druVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tsu)) {
            return false;
        }
        tsu tsuVar = (tsu) obj;
        return Intrinsics.f(this.b, tsuVar.b) && this.c == tsuVar.c && this.d == tsuVar.d && Intrinsics.f(this.e, tsuVar.e) && this.f == tsuVar.f && Intrinsics.f(this.g, tsuVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + jg3.b(fbu.b((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        return "SavedTabDownloadsViewState(content=" + this.b + ", selectedFilter=" + this.c + ", selectedSort=" + this.d + ", availableSortOrders=" + this.e + ", isSortSheetOpen=" + this.f + ", dialog=" + this.g + ")";
    }
}
