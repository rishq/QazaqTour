package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class fln {
    public static final eln Companion = new eln();
    public static final xvh[] i = {null, null, null, null, null, myh.a(f2i.PUBLICATION, new c3n(5)), null, null};
    public final Long a;
    public final double b;
    public final String c;
    public final String d;
    public final okn e;
    public final List f;
    public final iln g;
    public final aln h;

    public /* synthetic */ fln(int i2, Long l, double d, String str, String str2, okn oknVar, List list, iln ilnVar, aln alnVar) {
        if (6 != (i2 & 6)) {
            waj.j0(i2, 6, dln.a.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        this.b = d;
        this.c = str;
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = oknVar;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = list;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = ilnVar;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = alnVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fln)) {
            return false;
        }
        fln flnVar = (fln) obj;
        return Intrinsics.f(this.a, flnVar.a) && Double.compare(this.b, flnVar.b) == 0 && Intrinsics.f(this.c, flnVar.c) && Intrinsics.f(this.d, flnVar.d) && Intrinsics.f(this.e, flnVar.e) && Intrinsics.f(this.f, flnVar.f) && Intrinsics.f(this.g, flnVar.g) && Intrinsics.f(this.h, flnVar.h);
    }

    public final int hashCode() {
        Long l = this.a;
        int iA = fbu.a(jg3.a(this.b, (l == null ? 0 : l.hashCode()) * 31, 31), 31, this.c);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        okn oknVar = this.e;
        int iHashCode2 = (iHashCode + (oknVar == null ? 0 : oknVar.hashCode())) * 31;
        List list = this.f;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        iln ilnVar = this.g;
        int iHashCode4 = (iHashCode3 + (ilnVar == null ? 0 : ilnVar.hashCode())) * 31;
        aln alnVar = this.h;
        return iHashCode4 + (alnVar != null ? alnVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Suggestion(id=");
        sb.append(this.a);
        sb.append(", probability=");
        sb.append(this.b);
        rr4.B(sb, ", displayName=", this.c, ", subTitle=", this.d);
        sb.append(", description=");
        sb.append(this.e);
        sb.append(", images=");
        sb.append(this.f);
        sb.append(", taxonomy=");
        sb.append(this.g);
        sb.append(", safety=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
