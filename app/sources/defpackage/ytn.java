package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ytn implements ztn {
    public final long a;
    public final File b;
    public final List c;
    public final gso d;
    public final xtn e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final String i;
    public final boolean j;

    public /* synthetic */ ytn(long j, File file, List list, gso gsoVar, String str, String str2, int i) {
        this(j, file, list, gsoVar, null, false, false, (i & 128) != 0 ? null : str, (i & 256) != 0 ? null : str2, false);
    }

    public static ytn a(ytn ytnVar, ArrayList arrayList, xtn xtnVar, boolean z, boolean z2, boolean z3, int i) {
        long j = ytnVar.a;
        File file = ytnVar.b;
        List list = arrayList;
        if ((i & 4) != 0) {
            list = ytnVar.c;
        }
        List list2 = list;
        gso gsoVar = ytnVar.d;
        if ((i & 16) != 0) {
            xtnVar = ytnVar.e;
        }
        xtn xtnVar2 = xtnVar;
        boolean z4 = (i & 32) != 0 ? ytnVar.f : z;
        boolean z5 = (i & 64) != 0 ? ytnVar.g : z2;
        String str = ytnVar.h;
        String str2 = ytnVar.i;
        boolean z6 = (i & 512) != 0 ? ytnVar.j : z3;
        file.getClass();
        list2.getClass();
        return new ytn(j, file, list2, gsoVar, xtnVar2, z4, z5, str, str2, z6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ytn)) {
            return false;
        }
        ytn ytnVar = (ytn) obj;
        return this.a == ytnVar.a && Intrinsics.f(this.b, ytnVar.b) && Intrinsics.f(this.c, ytnVar.c) && Intrinsics.f(this.d, ytnVar.d) && this.e == ytnVar.e && this.f == ytnVar.f && this.g == ytnVar.g && Intrinsics.f(this.h, ytnVar.h) && Intrinsics.f(this.i, ytnVar.i) && this.j == ytnVar.j;
    }

    public final int hashCode() {
        int iB = fbu.b((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31, this.c);
        gso gsoVar = this.d;
        int iHashCode = (iB + (gsoVar == null ? 0 : gsoVar.hashCode())) * 31;
        xtn xtnVar = this.e;
        int iB2 = jg3.b(jg3.b((iHashCode + (xtnVar == null ? 0 : xtnVar.hashCode())) * 31, 31, this.f), 31, this.g);
        String str = this.h;
        int iHashCode2 = (iB2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        return Boolean.hashCode(this.j) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Success(localId=" + this.a + ", imageFile=" + this.b + ", sections=" + this.c + ", paddleViewState=" + this.d + ", errorToast=" + this.e + ", isDeleteModalShowing=" + this.f + ", isDeleteLoading=" + this.g + ", referenceFullScreenShown=" + this.h + ", uri=" + this.i + ", showThanksForReportingPopup=" + this.j + ")";
    }

    public ytn(long j, File file, List list, gso gsoVar, xtn xtnVar, boolean z, boolean z2, String str, String str2, boolean z3) {
        file.getClass();
        list.getClass();
        this.a = j;
        this.b = file;
        this.c = list;
        this.d = gsoVar;
        this.e = xtnVar;
        this.f = z;
        this.g = z2;
        this.h = str;
        this.i = str2;
        this.j = z3;
    }
}
