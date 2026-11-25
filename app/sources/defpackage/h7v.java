package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h7v implements l7v {
    public final List a;

    public h7v(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // defpackage.l7v
    public final int a() {
        return 5;
    }

    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h7v) && Intrinsics.f(this.a, ((h7v) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("QuerySuggestionGroup(suggestions=", ")", this.a);
    }
}
