package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class xx00 {
    public static final wx00 Companion = new wx00();
    public static final xvh[] g;
    public final String a;
    public final String b;
    public final Integer c;
    public final List d;
    public final List e;
    public final String f;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        g = new xvh[]{null, null, null, myh.a(f2iVar, new wi00((byte) 29)), myh.a(f2iVar, new ux00((byte) 0)), null};
    }

    public /* synthetic */ xx00(int i, String str, String str2, Integer num, List list, List list2, String str3) {
        if (63 != (i & 63)) {
            waj.j0(i, 63, vx00.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = list;
        this.e = list2;
        this.f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xx00)) {
            return false;
        }
        xx00 xx00Var = (xx00) obj;
        return Intrinsics.f(this.a, xx00Var.a) && Intrinsics.f(this.b, xx00Var.b) && Intrinsics.f(this.c, xx00Var.c) && Intrinsics.f(this.d, xx00Var.d) && Intrinsics.f(this.e, xx00Var.e) && Intrinsics.f(this.f, xx00Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iB = fbu.b(fbu.b((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.d), 31, this.e);
        String str2 = this.f;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TripPlannerPromptParams(prompt=", this.a, ", whenToGo=", this.b, ", numDays=");
        sbW.append(this.c);
        sbW.append(", difficulty=");
        sbW.append(this.d);
        sbW.append(", trailPreferences=");
        sbW.append(this.e);
        sbW.append(", additionalNotes=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }

    public xx00(String str, String str2, Integer num, ArrayList arrayList, ArrayList arrayList2, String str3) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = str3;
    }
}
