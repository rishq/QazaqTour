package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class grd implements Comparable {
    public static final grd c;
    public static final grd d;
    public static final grd e;
    public static final grd f;
    public static final grd g;
    public static final grd h;
    public static final grd i;
    public static final grd j;
    public static final grd k;
    public final int b;

    static {
        grd grdVar = new grd(100);
        grd grdVar2 = new grd(200);
        grd grdVar3 = new grd(300);
        grd grdVar4 = new grd(400);
        c = grdVar4;
        grd grdVar5 = new grd(500);
        d = grdVar5;
        grd grdVar6 = new grd(600);
        e = grdVar6;
        grd grdVar7 = new grd(700);
        f = grdVar7;
        grd grdVar8 = new grd(800);
        grd grdVar9 = new grd(900);
        g = grdVar3;
        h = grdVar4;
        i = grdVar5;
        j = grdVar6;
        k = grdVar7;
        iz4.j(grdVar, grdVar2, grdVar3, grdVar4, grdVar5, grdVar6, grdVar7, grdVar8, grdVar9);
    }

    public grd(int i2) {
        this.b = i2;
        boolean z = false;
        if (1 <= i2 && i2 < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        hmg.a("Font weight can be in range [1, 1000]. Current value: " + i2);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(grd grdVar) {
        return Intrinsics.g(this.b, grdVar.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof grd) {
            return this.b == ((grd) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return rr4.p(new StringBuilder("FontWeight(weight="), this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
