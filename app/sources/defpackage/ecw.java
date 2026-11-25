package defpackage;

import java.net.URL;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ecw implements ns5 {
    public final String a;
    public final int b;
    public final int c;
    public final sbo d;
    public final String e;
    public final String f;
    public final List g;

    public ecw(String str, int i, int i2, sbo sboVar, String str2, String str3, List list) {
        if (str == null) {
            yll.n("description may not be null", null);
            throw null;
        }
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = sboVar;
        this.e = str2;
        this.f = str3;
        this.g = list;
    }

    public static ns5 c(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            yll.n("can't merge empty list of origins", null);
            return null;
        }
        if (arrayList.size() == 1) {
            return (ns5) arrayList.iterator().next();
        }
        if (arrayList.size() == 2) {
            Iterator it = arrayList.iterator();
            return d((ecw) it.next(), (ecw) it.next());
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add((ecw) ((ns5) it2.next()));
        }
        while (arrayList2.size() > 2) {
            ecw ecwVar = (ecw) u.f(1, arrayList2);
            arrayList2.remove(arrayList2.size() - 1);
            ecw ecwVar2 = (ecw) arrayList2.get(arrayList2.size() - 1);
            arrayList2.remove(arrayList2.size() - 1);
            ecw ecwVar3 = (ecw) arrayList2.get(arrayList2.size() - 1);
            arrayList2.remove(arrayList2.size() - 1);
            arrayList2.add(g(ecwVar3, ecwVar2) >= g(ecwVar2, ecwVar) ? d(d(ecwVar3, ecwVar2), ecwVar) : d(ecwVar3, d(ecwVar2, ecwVar)));
        }
        return c(arrayList2);
    }

    public static ecw d(ecw ecwVar, ecw ecwVar2) {
        int i;
        int iMax;
        List list;
        sbo sboVar = ecwVar.d;
        String str = ecwVar.f;
        String str2 = ecwVar.e;
        List list2 = ecwVar.g;
        sbo sboVar2 = ecwVar2.d;
        List list3 = ecwVar2.g;
        if (sboVar != sboVar2) {
            sboVar = sbo.GENERIC;
        }
        sbo sboVar3 = sboVar;
        String strJ = ecwVar.a;
        String strSubstring = ecwVar2.a;
        if (strJ.startsWith("merge of ")) {
            strJ = strJ.substring(9);
        }
        if (strSubstring.startsWith("merge of ")) {
            strSubstring = strSubstring.substring(9);
        }
        if (strJ.equals(strSubstring)) {
            int iMin = ecwVar.b;
            int i2 = ecwVar2.b;
            if (iMin < 0) {
                iMin = i2;
            } else if (i2 >= 0) {
                iMin = Math.min(iMin, i2);
            }
            iMax = Math.max(ecwVar.c, ecwVar2.c);
            i = iMin;
        } else {
            String strB = ecwVar.b();
            String strB2 = ecwVar2.b();
            if (strB.startsWith("merge of ")) {
                strB = strB.substring(9);
            }
            if (strB2.startsWith("merge of ")) {
                strB2 = strB2.substring(9);
            }
            strJ = u.j("merge of ", strB, ",", strB2);
            i = -1;
            iMax = -1;
        }
        String str3 = strJ;
        String str4 = rr5.a(str2, ecwVar2.e) ? str2 : null;
        String str5 = rr5.a(str, ecwVar2.f) ? str : null;
        if (rr5.a(list2, list3)) {
            list = list2;
        } else {
            ArrayList arrayList = new ArrayList();
            if (list2 != null) {
                arrayList.addAll(list2);
            }
            if (list3 != null) {
                arrayList.addAll(list3);
            }
            list = arrayList;
        }
        return new ecw(str3, i, iMax, sboVar3, str4, str5, list);
    }

    public static ecw e(URL url, String str) {
        String str2;
        if (url != null) {
            str2 = str + " @ " + url.toExternalForm();
        } else {
            str2 = str;
        }
        return new ecw(str2, -1, -1, sbo.RESOURCE, url != null ? url.toExternalForm() : null, str, null);
    }

    public static ecw f(String str) {
        return new ecw(str, -1, -1, sbo.GENERIC, null, null, null);
    }

    public static int g(ecw ecwVar, ecw ecwVar2) {
        int i = ecwVar.d == ecwVar2.d ? 1 : 0;
        if (!ecwVar.a.equals(ecwVar2.a)) {
            return i;
        }
        int i2 = i + 1;
        if (ecwVar.b == ecwVar2.b) {
            i2 = i + 2;
        }
        if (ecwVar.c == ecwVar2.c) {
            i2++;
        }
        if (rr5.a(ecwVar.e, ecwVar2.e)) {
            i2++;
        }
        return rr5.a(ecwVar.f, ecwVar2.f) ? i2 + 1 : i2;
    }

    public final ecw a(List list) {
        List list2 = this.g;
        if (rr5.a(list, list2) || list == null) {
            return this;
        }
        if (list2 == null) {
            return i(list);
        }
        ArrayList arrayList = new ArrayList(list2.size() + list.size());
        arrayList.addAll(list2);
        arrayList.addAll(list);
        return i(arrayList);
    }

    public final String b() {
        String str = this.a;
        int i = this.b;
        if (i < 0) {
            return str;
        }
        int i2 = this.c;
        if (i2 == i) {
            return str + ": " + i;
        }
        return str + ": " + i + "-" + i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ecw) {
            ecw ecwVar = (ecw) obj;
            if (this.a.equals(ecwVar.a) && this.b == ecwVar.b && this.c == ecwVar.c && this.d == ecwVar.d && rr5.a(this.e, ecwVar.e) && rr5.a(this.f, ecwVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final EnumMap h() {
        EnumMap enumMap = new EnumMap(umv.class);
        enumMap.put(umv.ORIGIN_DESCRIPTION, this.a);
        int i = this.b;
        if (i >= 0) {
            enumMap.put(umv.ORIGIN_LINE_NUMBER, Integer.valueOf(i));
        }
        int i2 = this.c;
        if (i2 >= 0) {
            enumMap.put(umv.ORIGIN_END_LINE_NUMBER, Integer.valueOf(i2));
        }
        enumMap.put(umv.ORIGIN_TYPE, Integer.valueOf(this.d.ordinal()));
        String str = this.e;
        if (str != null) {
            enumMap.put(umv.ORIGIN_URL, str);
        }
        String str2 = this.f;
        if (str2 != null) {
            enumMap.put(umv.ORIGIN_RESOURCE, str2);
        }
        List list = this.g;
        if (list != null) {
            enumMap.put(umv.ORIGIN_COMMENTS, list);
        }
        return enumMap;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((((fbu.a(41, 41, this.a) + this.b) * 41) + this.c) * 41)) * 41;
        String str = this.e;
        if (str != null) {
            iHashCode = fbu.a(iHashCode, 41, str);
        }
        String str2 = this.f;
        return str2 != null ? fbu.a(iHashCode, 41, str2) : iHashCode;
    }

    public final ecw i(List list) {
        if (rr5.a(list, this.g)) {
            return this;
        }
        return new ecw(this.a, this.b, this.c, this.d, this.e, this.f, list);
    }

    public final ecw j(int i) {
        if (i == this.b && i == this.c) {
            return this;
        }
        return new ecw(this.a, i, i, this.d, this.e, this.f, this.g);
    }

    public final String toString() {
        return u.p(new StringBuilder("ConfigOrigin("), this.a, ")");
    }
}
