package defpackage;

import com.qazaqtour.qazaqtour.ui.content.ListId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eoi extends goi {
    public final String a;
    public final String b;
    public final boolean c;
    public final ListId d;
    public final Long e;
    public final pm9 f;

    public eoi(String str, String str2, boolean z, ListId listId, Long l) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = listId;
        this.e = l;
        this.f = pm9.c;
    }

    public static eoi j(eoi eoiVar) {
        String str = eoiVar.a;
        String str2 = eoiVar.b;
        boolean z = eoiVar.c;
        ListId listId = eoiVar.d;
        eoiVar.getClass();
        Long l = eoiVar.e;
        eoiVar.getClass();
        str.getClass();
        str2.getClass();
        listId.getClass();
        return new eoi(str, str2, z, listId, l);
    }

    @Override // defpackage.goi
    public final String b() {
        return this.b;
    }

    @Override // defpackage.goi
    public final pm9 c() {
        return this.f;
    }

    @Override // defpackage.goi
    public final boolean d() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eoi)) {
            return false;
        }
        eoi eoiVar = (eoi) obj;
        return Intrinsics.f(this.a, eoiVar.a) && Intrinsics.f(this.b, eoiVar.b) && this.c == eoiVar.c && Intrinsics.f(this.d, eoiVar.d) && Intrinsics.f(this.e, eoiVar.e);
    }

    @Override // defpackage.goi
    public final ListId f() {
        return this.d;
    }

    @Override // defpackage.goi
    public final String g() {
        return this.a;
    }

    public final int hashCode() {
        int iB = jg3.b((this.d.hashCode() + jg3.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 961, 31, false);
        Long l = this.e;
        return iB + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CustomRoutesAndMapsListUiModel(name=", this.a, ", description=", this.b, ", isEmpty=");
        sbW.append(this.c);
        sbW.append(", listId=");
        sbW.append(this.d);
        sbW.append(", order=null, editMode=false, thumbnailMapRemoteId=");
        return h18.m(sbW, this.e, ")");
    }

    public /* synthetic */ eoi(String str, String str2, boolean z, Long l) {
        this(str, str2, z, new ListId(0L, 0L), l);
    }
}
