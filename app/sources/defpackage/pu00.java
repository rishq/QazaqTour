package defpackage;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pu00 {
    public static final pu00 i = new pu00(null, null, null, null, null, (dw00) CollectionsKt.U(dw00.getEntries()), null, null);
    public final String a;
    public final guy b;
    public final tfg c;
    public final tfg d;
    public final String e;
    public final dw00 f;
    public final String g;
    public final yt00 h;

    public pu00(String str, guy guyVar, tfg tfgVar, tfg tfgVar2, String str2, dw00 dw00Var, String str3, yt00 yt00Var) {
        dw00Var.getClass();
        this.a = str;
        this.b = guyVar;
        this.c = tfgVar;
        this.d = tfgVar2;
        this.e = str2;
        this.f = dw00Var;
        this.g = str3;
        this.h = yt00Var;
    }

    public static pu00 a(pu00 pu00Var, String str, guy guyVar, tfg tfgVar, tfg tfgVar2, String str2, dw00 dw00Var, String str3, yt00 yt00Var, int i2) {
        if ((i2 & 1) != 0) {
            str = pu00Var.a;
        }
        String str4 = str;
        if ((i2 & 2) != 0) {
            guyVar = pu00Var.b;
        }
        guy guyVar2 = guyVar;
        if ((i2 & 4) != 0) {
            tfgVar = pu00Var.c;
        }
        tfg tfgVar3 = tfgVar;
        if ((i2 & 8) != 0) {
            tfgVar2 = pu00Var.d;
        }
        tfg tfgVar4 = tfgVar2;
        if ((i2 & 16) != 0) {
            str2 = pu00Var.e;
        }
        String str5 = str2;
        if ((i2 & 32) != 0) {
            dw00Var = pu00Var.f;
        }
        dw00 dw00Var2 = dw00Var;
        String str6 = (i2 & 64) != 0 ? pu00Var.g : str3;
        yt00 yt00Var2 = (i2 & 128) != 0 ? pu00Var.h : yt00Var;
        pu00Var.getClass();
        dw00Var2.getClass();
        return new pu00(str4, guyVar2, tfgVar3, tfgVar4, str5, dw00Var2, str6, yt00Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pu00)) {
            return false;
        }
        pu00 pu00Var = (pu00) obj;
        return Intrinsics.f(this.a, pu00Var.a) && Intrinsics.f(this.b, pu00Var.b) && Intrinsics.f(this.c, pu00Var.c) && Intrinsics.f(this.d, pu00Var.d) && Intrinsics.f(this.e, pu00Var.e) && this.f == pu00Var.f && Intrinsics.f(this.g, pu00Var.g) && Intrinsics.f(this.h, pu00Var.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        guy guyVar = this.b;
        int iHashCode2 = (iHashCode + (guyVar == null ? 0 : guyVar.hashCode())) * 31;
        tfg tfgVar = this.c;
        int iHashCode3 = (iHashCode2 + (tfgVar == null ? 0 : tfgVar.b.hashCode())) * 31;
        tfg tfgVar2 = this.d;
        int iHashCode4 = (iHashCode3 + (tfgVar2 == null ? 0 : tfgVar2.b.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (this.f.hashCode() + ((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.g;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        yt00 yt00Var = this.h;
        return iHashCode6 + (yt00Var != null ? yt00Var.hashCode() : 0);
    }

    public final String toString() {
        return "TripAssistantInputState(queryText=" + this.a + ", timeOfYear=" + this.b + ", difficulties=" + this.c + ", features=" + this.d + ", additionalNotes=" + this.e + ", expandedStep=" + this.f + ", userFirstName=" + this.g + ", generationError=" + this.h + ")";
    }
}
