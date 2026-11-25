package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t600 {
    public final f7w a;
    public final o600 b;
    public final qa5 c;
    public final String d;
    public final v30 e;
    public final gr0 f;
    public final zi00 g;
    public final z7j h;

    public t600(f7w f7wVar, o600 o600Var, qa5 qa5Var, String str, v30 v30Var, gr0 gr0Var, zi00 zi00Var, z7j z7jVar) {
        f7wVar.getClass();
        gr0Var.getClass();
        this.a = f7wVar;
        this.b = o600Var;
        this.c = qa5Var;
        this.d = str;
        this.e = v30Var;
        this.f = gr0Var;
        this.g = zi00Var;
        this.h = z7jVar;
    }

    public static t600 a(t600 t600Var, f7w f7wVar, o600 o600Var, qa5 qa5Var, String str, v30 v30Var, gr0 gr0Var, zi00 zi00Var, z7j z7jVar, int i) {
        if ((i & 1) != 0) {
            f7wVar = t600Var.a;
        }
        f7w f7wVar2 = f7wVar;
        if ((i & 2) != 0) {
            o600Var = t600Var.b;
        }
        o600 o600Var2 = o600Var;
        if ((i & 4) != 0) {
            qa5Var = t600Var.c;
        }
        qa5 qa5Var2 = qa5Var;
        if ((i & 8) != 0) {
            str = t600Var.d;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            v30Var = t600Var.e;
        }
        v30 v30Var2 = v30Var;
        if ((i & 32) != 0) {
            gr0Var = t600Var.f;
        }
        gr0 gr0Var2 = gr0Var;
        zi00 zi00Var2 = (i & 64) != 0 ? t600Var.g : zi00Var;
        z7j z7jVar2 = (i & 128) != 0 ? t600Var.h : z7jVar;
        t600Var.getClass();
        f7wVar2.getClass();
        gr0Var2.getClass();
        return new t600(f7wVar2, o600Var2, qa5Var2, str2, v30Var2, gr0Var2, zi00Var2, z7jVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t600)) {
            return false;
        }
        t600 t600Var = (t600) obj;
        return this.a == t600Var.a && this.b.equals(t600Var.b) && Intrinsics.f(this.c, t600Var.c) && this.d.equals(t600Var.d) && Intrinsics.f(this.e, t600Var.e) && this.f == t600Var.f && Intrinsics.f(this.g, t600Var.g) && Intrinsics.f(this.h, t600Var.h);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        qa5 qa5Var = this.c;
        int iA = fbu.a((iHashCode + (qa5Var == null ? 0 : qa5Var.hashCode())) * 31, 31, this.d);
        v30 v30Var = this.e;
        int iHashCode2 = (this.f.hashCode() + ((iA + (v30Var == null ? 0 : Long.hashCode(v30Var.a))) * 31)) * 31;
        zi00 zi00Var = this.g;
        int iHashCode3 = (iHashCode2 + (zi00Var == null ? 0 : zi00Var.hashCode())) * 31;
        z7j z7jVar = this.h;
        return iHashCode3 + (z7jVar != null ? z7jVar.hashCode() : 0);
    }

    public final String toString() {
        return "TrailDifficultyViewState(requestedSheetState=" + this.a + ", trailDifficultyScreen=" + this.b + ", communityRating=" + this.c + ", trailDetailsOverViewDifficulty=" + this.d + ", trailRemoteId=" + this.e + ", trailDifficultyChipValue=" + this.f + ", trailReviewDifficulty=" + this.g + ", trailDifficultySubmissionEvent=" + this.h + ")";
    }
}
