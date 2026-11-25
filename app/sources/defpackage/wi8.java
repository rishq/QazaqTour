package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wi8 implements xi8 {
    public final List a;

    public /* synthetic */ wi8(List list) {
        this.a = list;
    }

    @Override // defpackage.xi8
    public final String a() {
        return "https://www.invalid.local/".concat(CollectionsKt.b0(this.a, "/", null, null, new xb8((byte) 24), 30));
    }

    @Override // defpackage.xi8
    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wi8) {
            return this.a.equals(((wi8) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("Universal(segments=", ")", this.a);
    }
}
