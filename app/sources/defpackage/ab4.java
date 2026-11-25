package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ab4 extends gb4 {
    public final String a;
    public final String b;

    public ab4(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab4)) {
            return false;
        }
        ab4 ab4Var = (ab4) obj;
        return Intrinsics.f(this.a, ab4Var.a) && Intrinsics.f(this.b, ab4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("PetCard(avatarUrl=", d6e.B("AvatarUrl(value=", this.a, ")"), ", petPhotoUrl=", d6e.B("PetPhotoUrl(value=", this.b, ")"), ")");
    }
}
