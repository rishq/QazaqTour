package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class za3 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final ya3 f;
    public final ArrayList g;
    public final ArrayList h;

    public za3(gcr gcrVar) {
        Object next;
        ya3 ya3Var;
        ya3 ya3Var2;
        String str;
        String str2 = gcrVar.c;
        str2.getClass();
        String str3 = gcrVar.d;
        str3.getClass();
        String str4 = gcrVar.e;
        str4.getClass();
        String str5 = gcrVar.f;
        str5.getClass();
        String str6 = gcrVar.g;
        str6.getClass();
        ArrayList arrayList = gcrVar.j;
        arrayList.getClass();
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            str = ((fcr) next).b;
            if (str == null) {
                break;
            }
        } while (!StringsKt.T(str));
        next.getClass();
        fcr fcrVar = (fcr) next;
        dcr dcrVar = (dcr) fcrVar.d.a.get(0);
        String str7 = fcrVar.a;
        str7.getClass();
        String str8 = fcrVar.c;
        str8.getClass();
        long j = dcrVar.b;
        String str9 = dcrVar.c;
        str9.getClass();
        String str10 = dcrVar.a;
        str10.getClass();
        String str11 = dcrVar.d;
        str11.getClass();
        ya3 ya3Var3 = new ya3(str7, str8, j, str9, str10, str11, dcrVar.f, dcrVar.e, fcrVar.e);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((fcr) obj).e.contains(wa3.Trial.getValue())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Iterator it2 = arrayList2.iterator(); it2.hasNext(); it2 = it2) {
            fcr fcrVar2 = (fcr) it2.next();
            dcr dcrVar2 = (dcr) CollectionsKt.W(0, fcrVar2.d.a);
            if (dcrVar2 == null) {
                ya3Var2 = null;
            } else {
                String str12 = fcrVar2.b;
                str12.getClass();
                String str13 = fcrVar2.c;
                str13.getClass();
                long j2 = dcrVar2.b;
                String str14 = dcrVar2.c;
                str14.getClass();
                String str15 = dcrVar2.a;
                str15.getClass();
                String str16 = dcrVar2.d;
                str16.getClass();
                ya3Var2 = new ya3(str12, str13, j2, str14, str15, str16, dcrVar2.f, dcrVar2.e, fcrVar2.e);
            }
            if (ya3Var2 != null) {
                arrayList3.add(ya3Var2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            ArrayList arrayList5 = ((fcr) obj2).e;
            wa3.Companion.getClass();
            Set set = wa3.c;
            set.getClass();
            if (!arrayList5.isEmpty() && !set.isEmpty()) {
                HashSet hashSetK0 = CollectionsKt.K0(set);
                if (!arrayList5.isEmpty()) {
                    Iterator it3 = arrayList5.iterator();
                    while (it3.hasNext()) {
                        if (hashSetK0.contains(it3.next())) {
                            arrayList4.add(obj2);
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Iterator it4 = arrayList4.iterator(); it4.hasNext(); it4 = it4) {
            fcr fcrVar3 = (fcr) it4.next();
            dcr dcrVar3 = (dcr) CollectionsKt.W(0, fcrVar3.d.a);
            if (dcrVar3 == null) {
                ya3Var = null;
            } else {
                String str17 = fcrVar3.b;
                str17.getClass();
                String str18 = fcrVar3.c;
                str18.getClass();
                long j3 = dcrVar3.b;
                String str19 = dcrVar3.c;
                str19.getClass();
                String str20 = dcrVar3.a;
                str20.getClass();
                String str21 = dcrVar3.d;
                str21.getClass();
                ya3Var = new ya3(str17, str18, j3, str19, str20, str21, dcrVar3.f, dcrVar3.e, fcrVar3.e);
            }
            if (ya3Var != null) {
                arrayList6.add(ya3Var);
            }
        }
        this.a = str2;
        this.b = str3;
        this.c = str4;
        this.d = str5;
        this.e = str6;
        this.f = ya3Var3;
        this.g = arrayList3;
        this.h = arrayList6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za3)) {
            return false;
        }
        za3 za3Var = (za3) obj;
        return Intrinsics.f(this.a, za3Var.a) && Intrinsics.f(this.b, za3Var.b) && Intrinsics.f(this.c, za3Var.c) && Intrinsics.f(this.d, za3Var.d) && Intrinsics.f(this.e, za3Var.e) && this.f.equals(za3Var.f) && Intrinsics.f(this.g, za3Var.g) && Intrinsics.f(this.h, za3Var.h);
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + fbu.a(fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31;
        ArrayList arrayList = this.g;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList arrayList2 = this.h;
        return iHashCode2 + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("FromProductDetails(productId=", this.a, ", type=", this.b, ", title=");
        rr4.B(sbW, this.c, ", name=", this.d, ", description=");
        sbW.append(this.e);
        sbW.append(", baseOffer=");
        sbW.append(this.f);
        sbW.append(", trialOffers=");
        sbW.append(this.g);
        sbW.append(", discountPriceOffers=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }
}
