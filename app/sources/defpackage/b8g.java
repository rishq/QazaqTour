package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b8g implements thy {
    public final String b;
    public final String c;

    public b8g(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.thy
    public final String G() {
        return thy.H(this.b, this.c, "icon_button_component");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8g)) {
            return false;
        }
        b8g b8gVar = (b8g) obj;
        return Intrinsics.f(this.b, b8gVar.b) && Intrinsics.f(this.c, b8gVar.c);
    }

    @Override // defpackage.thy
    public final String getName() {
        return "iconbutton_component";
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) - 872157386;
    }

    public final String toString() {
        return u.k("IconButtonTestTagParams(contentDescription=", this.b, ", onClickLabel=", this.c, ", additionalContext=icon_button_component)");
    }
}
