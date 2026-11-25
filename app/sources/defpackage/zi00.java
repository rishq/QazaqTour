package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zi00 {
    public final ag9 a;
    public final if9 b;

    public zi00(ag9 ag9Var, if9 if9Var) {
        this.a = ag9Var;
        this.b = if9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi00)) {
            return false;
        }
        zi00 zi00Var = (zi00) obj;
        return Intrinsics.f(this.a, zi00Var.a) && this.b.equals(zi00Var.b);
    }

    public final int hashCode() {
        ag9 ag9Var = this.a;
        return this.b.hashCode() + ((ag9Var == null ? 0 : ag9Var.hashCode()) * 31);
    }

    public final String toString() {
        return "TrailReviewDifficulty(review=" + this.a + ", difficultyChips=" + this.b + ")";
    }
}
