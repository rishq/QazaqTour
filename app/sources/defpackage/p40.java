package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p40 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final e40 e;
    public final ArrayList f;
    public final long g;
    public final String h;
    public final long i;
    public final long j;

    public p40(String str, boolean z, boolean z2, String str2, e40 e40Var, ArrayList arrayList, long j, String str3, long j2, long j3) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = str2;
        this.e = e40Var;
        this.f = arrayList;
        this.g = j;
        this.h = str3;
        this.i = j2;
        this.j = j3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    /* JADX WARN: Code duplicated, block: B:28:0x003e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0072  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        if (this == obj) {
            return true;
        }
        if (obj instanceof p40) {
            p40 p40Var = (p40) obj;
            String str = p40Var.a;
            String str2 = this.a;
            if (str2 == null) {
                if (str == null) {
                    zEquals = true;
                } else {
                    zEquals = false;
                }
            } else if (str == null) {
                zEquals = false;
            } else {
                zEquals = str2.equals(str);
            }
            if (zEquals && this.b == p40Var.b && this.c == p40Var.c) {
                String str3 = p40Var.d;
                String str4 = this.d;
                if (str4 == null) {
                    if (str3 == null) {
                        zEquals2 = true;
                    } else {
                        zEquals2 = false;
                    }
                } else if (str3 == null) {
                    zEquals2 = false;
                } else {
                    zEquals2 = str4.equals(str3);
                }
                if (zEquals2 && Intrinsics.f(this.e, p40Var.e) && this.f.equals(p40Var.f) && this.g == p40Var.g) {
                    String str5 = p40Var.h;
                    String str6 = this.h;
                    if (str6 == null) {
                        if (str5 == null) {
                            zEquals3 = true;
                        } else {
                            zEquals3 = false;
                        }
                    } else if (str5 == null) {
                        zEquals3 = false;
                    } else {
                        zEquals3 = str6.equals(str5);
                    }
                    if (zEquals3 && this.i == p40Var.i && this.j == p40Var.j) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iB = jg3.b(jg3.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.c);
        String str2 = this.d;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        e40 e40Var = this.e;
        int iB2 = u.b(jwo.c(this.f, (iHashCode + (e40Var == null ? 0 : e40Var.hashCode())) * 31, 31), 31, this.g);
        String str3 = this.h;
        return Long.hashCode(this.j) + u.b((iB2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.i);
    }

    public final String toString() {
        String str = this.a;
        String strB = str == null ? "null" : d6e.B("Description(value=", str, ")");
        String str2 = this.d;
        String strB2 = str2 == null ? "null" : d6e.B("RouteLineDisplayColor(value=", str2, ")");
        String strJ = d6e.j(this.g, "RouteRowId(id=", ")");
        String str3 = this.h;
        String strB3 = str3 != null ? d6e.B("Name(value=", str3, ")") : "null";
        String strJ2 = d6e.j(this.i, "RouteRemoteId(id=", ")");
        String strJ3 = d6e.j(this.j, "SequenceNum(value=", ")");
        StringBuilder sbR = sh5.r(this.b, "Route(description=", strB, ", descriptionIsAiGenerated=", ", isLinkedToNextSegment=");
        jg3.n(", lineDisplayColor=", strB2, ", lineGeoStats=", sbR, this.c);
        sbR.append(this.e);
        sbR.append(", lineSegments=");
        sbR.append(this.f);
        sbR.append(", localId=");
        rr4.B(sbR, strJ, ", name=", strB3, ", remoteId=");
        return rr4.r(sbR, strJ2, ", sequenceNum=", strJ3, ")");
    }
}
