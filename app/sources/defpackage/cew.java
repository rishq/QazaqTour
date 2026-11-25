package defpackage;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class cew extends dew {
    public static final bew Companion = new bew();
    public final hnc b;

    public /* synthetic */ cew(int i, hnc hncVar) {
        if (1 == (i & 1)) {
            this.b = hncVar;
        } else {
            waj.j0(i, 1, aew.a.getDescriptor());
            throw null;
        }
    }

    @Override // defpackage.dew
    public final wyu a() {
        String str = (String) CollectionsKt.firstOrNull(this.b.c);
        return str != null ? new vyu(str) : syu.INSTANCE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cew) && Intrinsics.f(this.b, ((cew) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "FromDeepLink(deepLink=" + this.b + ")";
    }

    public cew(hnc hncVar) {
        this.b = hncVar;
    }
}
