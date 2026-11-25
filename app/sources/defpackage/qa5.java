package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qa5 {
    public final String a;
    public final double b;
    public final af9 c;

    public qa5(String str, double d, af9 af9Var) {
        str.getClass();
        this.a = str;
        this.b = d;
        this.c = af9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qa5)) {
            return false;
        }
        qa5 qa5Var = (qa5) obj;
        return Intrinsics.f(this.a, qa5Var.a) && Double.compare(this.b, qa5Var.b) == 0 && this.c.equals(qa5Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "CommunityRating(displayDifficulty=" + this.a + ", averageDifficultyPercentage=" + this.b + ", difficultyBreakdown=" + this.c + ")";
    }
}
