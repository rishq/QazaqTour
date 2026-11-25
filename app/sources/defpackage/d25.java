package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d25 {
    public final q15 a;
    public final long b;
    public final Function1 c;
    public final Function1 d;
    public final int e;
    public final boolean f;

    public d25(q15 q15Var, long j, Function1 function1, Function1 function2) {
        q15Var.getClass();
        this.a = q15Var;
        this.b = j;
        this.c = function1;
        this.d = function2;
        this.e = q15Var.getCanDelete() ? 0 : 8;
        this.f = q15Var.getAuthor().getRemoteId() != j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d25)) {
            return false;
        }
        d25 d25Var = (d25) obj;
        return Intrinsics.f(this.a, d25Var.a) && this.b == d25Var.b && this.c.equals(d25Var.c) && this.d.equals(d25Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "CommentItemBindingModel(comment=" + this.a + ", currentUserId=" + this.b + ", onCommentAuthorClicked=" + this.c + ", onDeleteClicked=" + this.d + ")";
    }
}
