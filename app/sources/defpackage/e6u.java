package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class e6u {
    public static final d6u Companion = new d6u();
    public static final xvh[] g;
    public final List a;
    public final String b;
    public final glv c;
    public final Boolean d;
    public final q3n e;
    public final String f;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        g = new xvh[]{myh.a(f2iVar, new o4u((byte) 2)), null, myh.a(f2iVar, new o4u((byte) 3)), null, null, null};
    }

    public /* synthetic */ e6u(int i, List list, String str, glv glvVar, Boolean bool, q3n q3nVar, String str2) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, c6u.a.getDescriptor());
            throw null;
        }
        this.a = list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = glvVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bool;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = q3nVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e6u)) {
            return false;
        }
        e6u e6uVar = (e6u) obj;
        return Intrinsics.f(this.a, e6uVar.a) && Intrinsics.f(this.b, e6uVar.b) && this.c == e6uVar.c && Intrinsics.f(this.d, e6uVar.d) && Intrinsics.f(this.e, e6uVar.e) && Intrinsics.f(this.f, e6uVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        glv glvVar = this.c;
        int iHashCode3 = (iHashCode2 + (glvVar == null ? 0 : glvVar.hashCode())) * 31;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        q3n q3nVar = this.e;
        int iHashCode5 = (iHashCode4 + (q3nVar == null ? 0 : Boolean.hashCode(q3nVar.a))) * 31;
        String str2 = this.f;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "RouteSummaryRequestApiModel(polylines=" + this.a + ", userPrompt=" + this.b + ", sentenceUnits=" + this.c + ", includePois=" + this.d + ", validation=" + this.e + ", model=" + this.f + ")";
    }

    public e6u(ArrayList arrayList, String str, glv glvVar, Boolean bool, q3n q3nVar) {
        this.a = arrayList;
        this.b = str;
        this.c = glvVar;
        this.d = bool;
        this.e = q3nVar;
        this.f = null;
    }
}
