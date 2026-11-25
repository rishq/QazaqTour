package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class u54 {
    public static final t54 Companion = new t54();
    public final String a;

    public /* synthetic */ u54(String str) {
        this.a = str;
    }

    public static String a(String str) {
        return d6e.B("CampaignId(value=", str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u54) {
            return Intrinsics.f(this.a, ((u54) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return a(this.a);
    }
}
