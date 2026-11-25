package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eu9 implements thy {
    public final String b;

    public eu9(String str) {
        this.b = str;
    }

    @Override // defpackage.thy
    public final String G() {
        return thy.H(this.b, "dropdown_button");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eu9) && Intrinsics.f(this.b, ((eu9) obj).b);
    }

    @Override // defpackage.thy
    public final String getName() {
        return "dropdownbutton_component";
    }

    public final int hashCode() {
        String str = this.b;
        return ((str == null ? 0 : str.hashCode()) * 31) + 1779587872;
    }

    public final String toString() {
        return d6e.B("DropdownButtonTestTagParams(text=", this.b, ", additionalContext=dropdown_button)");
    }
}
