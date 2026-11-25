package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x4j implements i4e {
    public final /* synthetic */ p5j b;

    public x4j(p5j p5jVar) {
        this.b = p5jVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x4j) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(2, this.b, p5j.class, "onSearchResultClicked", "onSearchResultClicked(Lcom/alltrails/shared/search/domain/android/SearchViewItem$Suggestion;I)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
