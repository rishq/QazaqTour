package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qjc extends rjc {
    public final a36 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qjc(a36 a36Var) {
        super(a36Var.f);
        a36Var.getClass();
        this.b = a36Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qjc) && Intrinsics.f(this.b, ((qjc) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "FeedFollowSuggestionModel(connectionSuggestionItemModel=" + this.b + ")";
    }
}
