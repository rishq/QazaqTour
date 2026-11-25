package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pwy implements thy {
    public final String b;
    public final String c;

    public pwy(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.thy
    public final String G() {
        return thy.H(this.b, this.c, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pwy)) {
            return false;
        }
        pwy pwyVar = (pwy) obj;
        return Intrinsics.f(this.b, pwyVar.b) && Intrinsics.f(this.c, pwyVar.c);
    }

    @Override // defpackage.thy
    public final String getName() {
        return "toast_component";
    }

    public final int hashCode() {
        return fbu.a(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        return u.k("ToastTestTagParams(text=", this.b, ", actionText=", this.c, ", additionalContext=null)");
    }
}
