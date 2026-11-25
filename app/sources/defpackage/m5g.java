package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m5g {
    public final /* synthetic */ byte a;
    public int b;
    public final ArrayList c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public List i;

    public m5g(uu uuVar, uyt uytVar, xv3 xv3Var, pxa pxaVar) {
        List<Proxy> listL;
        this.a = (byte) 1;
        uytVar.getClass();
        pxaVar.getClass();
        this.d = uuVar;
        this.e = uytVar;
        this.f = xv3Var;
        this.g = pxaVar;
        y9a y9aVar = y9a.b;
        this.h = y9aVar;
        this.i = y9aVar;
        this.c = new ArrayList();
        n5g n5gVar = uuVar.i;
        Proxy proxy = uuVar.g;
        pxaVar.proxySelectStart(xv3Var, n5gVar);
        if (proxy != null) {
            listL = a.c(proxy);
        } else {
            URI uriI = n5gVar.i();
            if (uriI.getHost() == null) {
                listL = ua20.l(Proxy.NO_PROXY);
            } else {
                List<Proxy> listSelect = uuVar.h.select(uriI);
                List<Proxy> list = listSelect;
                if (list == null || list.isEmpty()) {
                    listL = ua20.l(Proxy.NO_PROXY);
                } else {
                    listSelect.getClass();
                    listL = ua20.x(listSelect);
                }
            }
        }
        this.h = listL;
        this.b = 0;
        pxaVar.proxySelectEnd(xv3Var, n5gVar, listL);
    }

    public void a(String str) {
        int i = 0;
        while (true) {
            int iG = ua20.g(str, i, str.length(), "/\\");
            m5g m5gVar = this;
            String str2 = str;
            m5gVar.g(str2, i, iG, iG < str.length(), false);
            i = iG + 1;
            if (i > str2.length()) {
                return;
            }
            this = m5gVar;
            str = str2;
        }
    }

    public void b(String str, String str2) {
        str.getClass();
        ArrayList arrayList = (ArrayList) this.i;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i = arrayList;
        }
        arrayList.add(pk5.A(0, 0, 219, str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false));
        ArrayList arrayList2 = (ArrayList) this.i;
        arrayList2.getClass();
        arrayList2.add(str2 != null ? pk5.A(0, 0, 219, str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false) : null);
    }

    public n5g c() {
        ArrayList arrayList;
        String str = (String) this.d;
        if (str == null) {
            k530.f("scheme == null");
            return null;
        }
        String strI = pk5.I(0, 0, 7, (String) this.e);
        String strI2 = pk5.I(0, 0, 7, (String) this.f);
        String str2 = (String) this.g;
        if (str2 == null) {
            k530.f("host == null");
            return null;
        }
        int iD = d();
        ArrayList arrayList2 = this.c;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(pk5.I(0, 0, 7, (String) it.next()));
        }
        ArrayList<String> arrayList4 = (ArrayList) this.i;
        if (arrayList4 != null) {
            arrayList = new ArrayList(jz4.q(10, arrayList4));
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? pk5.I(0, 0, 3, str3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = (String) this.h;
        return new n5g(str, strI, strI2, str2, iD, arrayList3, arrayList, str4 != null ? pk5.I(0, 0, 7, str4) : null, toString());
    }

    public int d() {
        int i = this.b;
        if (i != -1) {
            return i;
        }
        String str = (String) this.d;
        str.getClass();
        if (Intrinsics.f(str, "http")) {
            return 80;
        }
        return Intrinsics.f(str, "https") ? 443 : -1;
    }

    public boolean e() {
        return this.b < ((List) this.h).size() || !this.c.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0026  */
    public void f(n5g n5gVar, String str) {
        int i;
        char c;
        int i2;
        char c2;
        int iG;
        char c3;
        int i3;
        int i4;
        char c4;
        int i5;
        char c5;
        char cCharAt;
        String str2 = str;
        str2.getClass();
        byte[] bArr = ua20.a;
        int iN = ua20.n(0, str2.length(), str2);
        int iO = ua20.o(iN, str2.length(), str2);
        int i6 = -1;
        if (iO - iN >= 2) {
            char cCharAt2 = str2.charAt(iN);
            if ((Intrinsics.g(cCharAt2, 97) >= 0 && Intrinsics.g(cCharAt2, 122) <= 0) || (Intrinsics.g(cCharAt2, 65) >= 0 && Intrinsics.g(cCharAt2, 90) <= 0)) {
                i = iN + 1;
                while (true) {
                    if (i < iO) {
                        char cCharAt3 = str2.charAt(i);
                        if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                            if (cCharAt3 == ':') {
                                break;
                            } else {
                                break;
                            }
                        }
                        i++;
                    }
                    i = -1;
                    break;
                }
            } else {
                i = -1;
                break;
            }
        } else {
            i = -1;
            break;
        }
        int i7 = 1;
        if (i != -1) {
            if (c.s(iN, true, str2, "https:")) {
                this.d = "https";
                iN += 6;
            } else {
                if (!c.s(iN, true, str2, "http:")) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str2.substring(0, i) + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                this.d = "http";
                iN += 5;
            }
        } else {
            if (n5gVar == null) {
                k530.l("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str2.length() > 6 ? sdx.J(6, str2).concat("...") : str2));
                return;
            }
            this.d = n5gVar.a;
        }
        int i8 = iN;
        int i9 = 0;
        while (true) {
            c = '/';
            i2 = i7;
            c2 = CoreConstants.ESCAPE_CHAR;
            if (i8 >= iO || !((cCharAt = str2.charAt(i8)) == '\\' || cCharAt == '/')) {
                break;
            }
            i9++;
            i8++;
            i7 = i2;
        }
        char c6 = '?';
        char c7 = '#';
        if (i9 >= 2 || n5gVar == null || !Intrinsics.f(n5gVar.a, (String) this.d)) {
            int i10 = iN + i9;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                iG = ua20.g(str2, i10, iO, "@/\\?#");
                byte bCharAt = iG != iO ? str2.charAt(iG) : (byte) -1;
                if (bCharAt == -1 || bCharAt == c7 || bCharAt == c || bCharAt == c2 || bCharAt == c6) {
                    break;
                }
                if (bCharAt == 64) {
                    if (i12 == 0) {
                        int iF = ua20.f(str2, i10, iG, CoreConstants.COLON_CHAR);
                        c4 = c6;
                        String strA = pk5.A(i10, iF, 240, str2, " \"':;<=>@[]^`{}|/\\?#", true);
                        if (i11 != 0) {
                            strA = u.p(new StringBuilder((String) this.e), "%40", strA);
                        }
                        this.e = strA;
                        if (iF != iG) {
                            int i13 = iF + 1;
                            i5 = iG;
                            this.f = pk5.A(i13, i5, 240, str, " \"':;<=>@[]^`{}|/\\?#", true);
                            i12 = i2;
                        } else {
                            i5 = iG;
                        }
                        str2 = str;
                        i11 = i2;
                    } else {
                        c4 = c6;
                        i5 = iG;
                        StringBuilder sb = new StringBuilder((String) this.f);
                        sb.append("%40");
                        str2 = str;
                        sb.append(pk5.A(i10, i5, 240, str2, " \"':;<=>@[]^`{}|/\\?#", true));
                        this.f = sb.toString();
                    }
                    i10 = i5 + 1;
                    c6 = c4;
                    c7 = '#';
                    c2 = CoreConstants.ESCAPE_CHAR;
                    c = '/';
                }
            }
            int i14 = i10;
            c3 = c6;
            iN = iG;
            int i15 = i14;
            while (true) {
                if (i15 >= iN) {
                    i3 = iN;
                    break;
                }
                char cCharAt4 = str2.charAt(i15);
                if (cCharAt4 == '[') {
                    do {
                        i15++;
                        if (i15 >= iN) {
                            break;
                        }
                    } while (str2.charAt(i15) != ']');
                } else if (cCharAt4 == ':') {
                    i3 = i15;
                    break;
                }
                i15++;
            }
            int i16 = i3 + 1;
            if (i16 < iN) {
                this.g = uq50.i0(pk5.I(i14, i3, 4, str2));
                try {
                    i4 = Integer.parseInt(pk5.A(i16, iN, 248, str2, "", false));
                    if (i2 > i4 || i4 >= 65536) {
                        i4 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.b = i4;
                if (i4 == -1) {
                    i1f.g(34, "Invalid URL port: \"", str2.substring(i16, iN));
                    return;
                }
            } else {
                this.g = uq50.i0(pk5.I(i14, i3, 4, str2));
                String str3 = (String) this.d;
                str3.getClass();
                if (str3.equals("http")) {
                    i6 = 80;
                } else if (str3.equals("https")) {
                    i6 = 443;
                }
                this.b = i6;
            }
            if (((String) this.g) == null) {
                i1f.g(34, "Invalid URL host: \"", str2.substring(i14, i3));
                return;
            }
        } else {
            this.e = n5gVar.e();
            this.f = n5gVar.a();
            this.g = n5gVar.d;
            this.b = n5gVar.e;
            ArrayList arrayList = this.c;
            arrayList.clear();
            arrayList.addAll(n5gVar.c());
            if (iN == iO || str2.charAt(iN) == '#') {
                String strD = n5gVar.d();
                this.i = strD != null ? pk5.J(pk5.A(0, 0, 211, strD, " \"'<>#", true)) : null;
            }
            c3 = '?';
        }
        int iG2 = ua20.g(str2, iN, iO, "?#");
        h(iN, iG2, str2);
        if (iG2 >= iO || str2.charAt(iG2) != c3) {
            c5 = '#';
        } else {
            c5 = '#';
            int iF2 = ua20.f(str2, iG2, iO, '#');
            this.i = pk5.J(pk5.A(iG2 + 1, iF2, 208, str2, " \"'<>#", true));
            iG2 = iF2;
        }
        if (iG2 >= iO || str2.charAt(iG2) != c5) {
            return;
        }
        this.h = pk5.A(iG2 + 1, iO, SyslogConstants.LOG_LOCAL6, str2, "", true);
    }

    public void g(String str, int i, int i2, boolean z, boolean z2) {
        String strA = pk5.A(i, i2, 240, str, " \"<>^`{}|/\\?#", z2);
        if (strA.equals(".") || strA.equalsIgnoreCase("%2e")) {
            return;
        }
        boolean zEquals = strA.equals(CallerDataConverter.DEFAULT_RANGE_DELIMITER);
        ArrayList arrayList = this.c;
        if (zEquals || strA.equalsIgnoreCase("%2e.") || strA.equalsIgnoreCase(".%2e") || strA.equalsIgnoreCase("%2e%2e")) {
            if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                arrayList.add("");
                return;
            } else {
                arrayList.set(arrayList.size() - 1, "");
                return;
            }
        }
        if (((CharSequence) u.f(1, arrayList)).length() == 0) {
            arrayList.set(arrayList.size() - 1, strA);
        } else {
            arrayList.add(strA);
        }
        if (z) {
            arrayList.add("");
        }
    }

    public void h(int i, int i2, String str) {
        if (i == i2) {
            return;
        }
        char cCharAt = str.charAt(i);
        ArrayList arrayList = this.c;
        if (cCharAt == '/' || cCharAt == '\\') {
            arrayList.clear();
            arrayList.add("");
            i++;
        } else {
            arrayList.set(arrayList.size() - 1, "");
        }
        int i3 = i;
        while (i3 < i2) {
            int iG = ua20.g(str, i3, i2, "/\\");
            boolean z = iG < i2;
            this = this;
            str = str;
            this.g(str, i3, iG, z, true);
            i3 = z ? iG + 1 : iG;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                String str = (String) this.d;
                if (str != null) {
                    sb.append(str);
                    sb.append("://");
                } else {
                    sb.append("//");
                }
                if (((String) this.e).length() > 0 || ((String) this.f).length() > 0) {
                    sb.append((String) this.e);
                    if (((String) this.f).length() > 0) {
                        sb.append(CoreConstants.COLON_CHAR);
                        sb.append((String) this.f);
                    }
                    sb.append('@');
                }
                String str2 = (String) this.g;
                if (str2 != null) {
                    if (StringsKt.M(str2, CoreConstants.COLON_CHAR)) {
                        sb.append('[');
                        sb.append((String) this.g);
                        sb.append(']');
                    } else {
                        sb.append((String) this.g);
                    }
                }
                int i = -1;
                if (this.b != -1 || ((String) this.d) != null) {
                    int iD = d();
                    String str3 = (String) this.d;
                    if (str3 == null) {
                        sb.append(CoreConstants.COLON_CHAR);
                        sb.append(iD);
                    } else {
                        if (str3.equals("http")) {
                            i = 80;
                        } else if (str3.equals("https")) {
                            i = 443;
                        }
                        if (iD != i) {
                            sb.append(CoreConstants.COLON_CHAR);
                            sb.append(iD);
                        }
                    }
                }
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    sb.append('/');
                    sb.append((String) arrayList.get(i2));
                }
                if (((ArrayList) this.i) != null) {
                    sb.append('?');
                    ArrayList arrayList2 = (ArrayList) this.i;
                    arrayList2.getClass();
                    pk5.K(sb, arrayList2);
                }
                if (((String) this.h) != null) {
                    sb.append('#');
                    sb.append((String) this.h);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public m5g() {
        this.a = (byte) 0;
        this.e = "";
        this.f = "";
        this.b = -1;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add("");
    }
}
