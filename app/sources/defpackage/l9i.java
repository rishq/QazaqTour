package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l9i implements g430 {
    public final g430 a;
    public final int b;

    public l9i(g430 g430Var, int i) {
        this.a = g430Var;
        this.b = i;
    }

    @Override // defpackage.g430
    public final int a(j39 j39Var) {
        if ((this.b & 16) != 0) {
            return this.a.a(j39Var);
        }
        return 0;
    }

    @Override // defpackage.g430
    public final int b(j39 j39Var, huh huhVar) {
        if (((huhVar == huh.Ltr ? 4 : 1) & this.b) != 0) {
            return this.a.b(j39Var, huhVar);
        }
        return 0;
    }

    @Override // defpackage.g430
    public final int c(j39 j39Var) {
        if ((this.b & 32) != 0) {
            return this.a.c(j39Var);
        }
        return 0;
    }

    @Override // defpackage.g430
    public final int d(j39 j39Var, huh huhVar) {
        if (((huhVar == huh.Ltr ? 8 : 2) & this.b) != 0) {
            return this.a.d(j39Var, huhVar);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l9i)) {
            return false;
        }
        l9i l9iVar = (l9i) obj;
        return Intrinsics.f(this.a, l9iVar.a) && this.b == l9iVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.a);
        sb.append(" only ");
        StringBuilder sb2 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb3 = new StringBuilder();
        int i = this.b;
        int i2 = z7j.a;
        if ((i & i2) == i2) {
            z7j.a0("Start", sb3);
        }
        int i3 = z7j.c;
        if ((i & i3) == i3) {
            z7j.a0("Left", sb3);
        }
        if ((i & 16) == 16) {
            z7j.a0("Top", sb3);
        }
        int i4 = z7j.b;
        if ((i & i4) == i4) {
            z7j.a0("End", sb3);
        }
        int i5 = z7j.d;
        if ((i & i5) == i5) {
            z7j.a0("Right", sb3);
        }
        if ((i & 32) == 32) {
            z7j.a0("Bottom", sb3);
        }
        sb2.append(sb3.toString());
        sb2.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        sb.append((Object) sb2.toString());
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
