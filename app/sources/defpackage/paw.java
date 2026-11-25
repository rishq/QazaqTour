package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class paw extends saw {
    public final String d;
    public final maw e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public paw(String str, maw mawVar) {
        super(str, mawVar);
        str.getClass();
        this.d = str;
        this.e = mawVar;
    }

    @Override // defpackage.saw, defpackage.ptp
    public final fsp a() {
        return this.e;
    }

    @Override // defpackage.saw
    /* JADX INFO: renamed from: b */
    public final maw a() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof paw)) {
            return false;
        }
        paw pawVar = (paw) obj;
        return Intrinsics.f(this.d, pawVar.d) && this.e.equals(pawVar.e);
    }

    @Override // defpackage.saw, defpackage.cd20
    public final String getKey() {
        return this.d;
    }

    public final int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() * 31);
    }

    public final String toString() {
        return "Remote(key=" + this.d + ", payload=" + this.e + ")";
    }
}
