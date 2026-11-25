package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class efi {
    public final cpy a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;

    public efi(cpy cpyVar, long j, long j2, int i, int i2) {
        cpyVar.getClass();
        this.a = cpyVar;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof efi)) {
            return false;
        }
        efi efiVar = (efi) obj;
        return Intrinsics.f(this.a, efiVar.a) && l220.b(this.b, efiVar.b) && h0t.a(this.c, efiVar.c) && this.d == efiVar.d && this.e == efiVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + d6e.a(this.d, u.b(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        String strD = l220.d(this.b);
        String strValueOf = String.valueOf(this.c);
        StringBuilder sb = new StringBuilder("ListCompletionSheetViewState(listTitle=");
        sb.append(this.a);
        sb.append(", listRemoteId=");
        sb.append(strD);
        sb.append(", ownerRemoteId=");
        fbu.s(this.d, strValueOf, ", completedTrails=", ", totalTrails=", sb);
        return d6e.q(sb, ")", this.e);
    }
}
