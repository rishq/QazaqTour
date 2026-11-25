package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class axo implements rxo {
    public static final zwo Companion = new zwo();
    public final String a;
    public final x8v b;

    public /* synthetic */ axo(int i, String str, x8v x8vVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = x8vVar;
        }
    }

    @Override // defpackage.rxo
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof axo)) {
            return false;
        }
        axo axoVar = (axo) obj;
        return Intrinsics.f(this.a, axoVar.a) && Intrinsics.f(this.b, axoVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        x8v x8vVar = this.b;
        return iHashCode + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        return "Divider(sectionId=" + this.a + ", eventProperties=" + this.b + ")";
    }
}
