package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nch implements Comparable {
    public final int b;
    public final int c;
    public final int d;

    static {
        new nch(b3l.g.a);
        new nch(b3l.h.a);
    }

    public nch(int i, int i2, int i3) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        if (i < 0) {
            k530.l("Major version should be not less than 0");
            throw null;
        }
        if (i2 < 0) {
            k530.l("Minor version should be not less than 0");
            throw null;
        }
        if (i3 >= 0) {
            return;
        }
        k530.l("Patch version should be not less than 0");
        throw null;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(nch nchVar) {
        nchVar.getClass();
        int iG = Intrinsics.g(this.b, nchVar.b);
        if (iG != 0) {
            return iG;
        }
        int iG2 = Intrinsics.g(this.c, nchVar.c);
        return iG2 != 0 ? iG2 : Intrinsics.g(this.d, nchVar.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!nch.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        nch nchVar = (nch) obj;
        return this.b == nchVar.b && this.c == nchVar.c && this.d == nchVar.d;
    }

    public final int hashCode() {
        return (((this.b * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append(CoreConstants.DOT);
        sb.append(this.c);
        sb.append(CoreConstants.DOT);
        sb.append(this.d);
        return sb.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nch(int[] iArr) {
        this(iArr[0], iArr[1], iArr[2]);
        iArr.getClass();
    }
}
