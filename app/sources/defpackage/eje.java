package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.date.GMTDateParser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.b;
import kotlin.text.c;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eje {
    public static final char[] a = {';', '/'};
    public static final Regex b = new Regex("^[\\dNnSsEeWw.,;/+\\-\\s]+$");
    public static final char[] c = {'N', 'n', 'S', GMTDateParser.SECONDS, 'E', 'e', 'W', 'w'};
    public static final Regex d = new Regex("[−—–]");
    public static final Regex e = new Regex("[°º˚⁰′''″\"\"“”  \\t\\r\\n]");
    public static final Regex f = new Regex("\\s+");

    public static int a(String str) {
        int i = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, null);
        if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
            return 0;
        }
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            if (e((String) it.next()) != null && (i = i + 1) < 0) {
                iz4.o();
                throw null;
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    public static Double b(yie yieVar, xie xieVar) {
        double d2;
        int i;
        Double d3 = yieVar.b;
        int sign = yieVar.f;
        aje ajeVar = yieVar.d;
        double dDoubleValue = (d3 != null ? d3.doubleValue() : 0.0d) / 60.0d;
        Double d4 = yieVar.c;
        double dDoubleValue2 = yieVar.a + dDoubleValue + ((d4 != null ? d4.doubleValue() : 0.0d) / 3600.0d);
        if (ajeVar == null) {
            d2 = dDoubleValue2 * ((double) sign);
            i = dje.a[xieVar.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return Double.valueOf(d2);
                    }
                    k530.a();
                    return null;
                }
                if (-180.0d <= d2 && d2 <= 180.0d) {
                    return Double.valueOf(d2);
                }
            } else if (-90.0d <= d2 && d2 <= 90.0d) {
                return Double.valueOf(d2);
            }
        } else if (!yieVar.e || sign != (-ajeVar.getSign())) {
            sign = ajeVar.getSign();
            d2 = dDoubleValue2 * ((double) sign);
            i = dje.a[xieVar.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return Double.valueOf(d2);
                    }
                    k530.a();
                    return null;
                }
                if (-180.0d <= d2) {
                    return Double.valueOf(d2);
                }
            } else if (-90.0d <= d2) {
                return Double.valueOf(d2);
            }
        }
        return null;
    }

    public static boolean c(String str) {
        String string = StringsKt.r0(str).toString();
        int length = string.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            char cCharAt = string.charAt(i);
            if (cCharAt == '.' || cCharAt == ',') {
                break;
            }
            i++;
        }
        if (i != -1) {
            String strSubstring = string.substring(i + 1);
            int length2 = strSubstring.length();
            for (int i2 = 0; i2 < length2; i2++) {
                if (!Character.isDigit(strSubstring.charAt(i2))) {
                    strSubstring = strSubstring.substring(0, i2);
                    break;
                }
            }
            if (strSubstring.length() > 6) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:118:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:123:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x0125  */
    /* JADX WARN: Code duplicated, block: B:57:0x0130  */
    /* JADX WARN: Code duplicated, block: B:60:0x013b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0147 A[LOOP:4: B:58:0x0135->B:63:0x0147, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    public static yie d(String str) {
        tz00 tz00Var;
        Pair pair;
        int i;
        boolean z;
        Double d2;
        boolean z2;
        Double d3;
        boolean z3;
        double dDoubleValue;
        double dDoubleValue2;
        aje ajeVarA;
        String strE;
        int i2;
        Pair pair2;
        String string = StringsKt.r0(str).toString();
        if (string.length() != 0) {
            String upperCase = string.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            boolean z4 = false;
            int i3 = 0;
            for (int i4 = 0; i4 < upperCase.length(); i4++) {
                if (StringsKt.M("NSEW", upperCase.charAt(i4))) {
                    i3++;
                }
            }
            if (i3 <= 1) {
                ArrayList arrayListO0 = CollectionsKt.O0(StringsKt__StringsKt.split$default(string, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, null));
                IntRange intRangeH = iz4.h(arrayListO0);
                Iterator it = CollectionsKt.M0(CollectionsKt.P0(w52.v(new Integer[]{intRangeH.isEmpty() ? null : Integer.valueOf(intRangeH.c), iz4.h(arrayListO0).isEmpty() ? null : 0}))).iterator();
                do {
                    if (!it.hasNext()) {
                        tz00Var = null;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    String str2 = (String) arrayListO0.get(iIntValue);
                    String upperCase2 = str2.toUpperCase(Locale.ROOT);
                    upperCase2.getClass();
                    if (upperCase2.length() != 0) {
                        Character chValueOf = upperCase2.length() == 0 ? null : Character.valueOf(upperCase2.charAt(0));
                        Character chValueOf2 = upperCase2.length() == 0 ? null : Character.valueOf(upperCase2.charAt(upperCase2.length() - 1));
                        if (chValueOf == null || chValueOf2 == null) {
                            pair2 = null;
                        } else {
                            char cCharValue = chValueOf2.charValue();
                            char cCharValue2 = chValueOf.charValue();
                            if (upperCase2.length() == 1) {
                                aje.Companion.getClass();
                                aje ajeVarA2 = zie.a(cCharValue2);
                                if (ajeVarA2 != null) {
                                    pair2 = new Pair("", ajeVarA2);
                                } else {
                                    pair2 = null;
                                }
                            } else {
                                aje.Companion.getClass();
                                aje ajeVarA3 = zie.a(cCharValue);
                                if (ajeVarA3 != null) {
                                    String strF = sdx.F(1, upperCase2);
                                    for (int i5 = 0; i5 < strF.length(); i5++) {
                                        if (Character.isLetter(strF.charAt(i5))) {
                                            ajeVarA3 = null;
                                            break;
                                        }
                                    }
                                    if (ajeVarA3 != null) {
                                        pair2 = new Pair(sdx.F(1, str2), ajeVarA3);
                                    } else {
                                        aje.Companion.getClass();
                                        ajeVarA = zie.a(cCharValue2);
                                        if (ajeVarA != null) {
                                            strE = sdx.E(1, upperCase2);
                                            for (i2 = 0; i2 < strE.length(); i2++) {
                                                if (Character.isLetter(strE.charAt(i2))) {
                                                    ajeVarA = null;
                                                    break;
                                                }
                                            }
                                            if (ajeVarA != null) {
                                                pair2 = new Pair(sdx.E(1, str2), ajeVarA);
                                            } else {
                                                pair2 = null;
                                            }
                                        } else {
                                            pair2 = null;
                                        }
                                    }
                                } else {
                                    aje.Companion.getClass();
                                    ajeVarA = zie.a(cCharValue2);
                                    if (ajeVarA != null) {
                                        strE = sdx.E(1, upperCase2);
                                        while (i2 < strE.length()) {
                                            if (Character.isLetter(strE.charAt(i2))) {
                                                ajeVarA = null;
                                                break;
                                            }
                                        }
                                        if (ajeVarA != null) {
                                            pair2 = new Pair(sdx.E(1, str2), ajeVarA);
                                        } else {
                                            pair2 = null;
                                        }
                                    } else {
                                        pair2 = null;
                                    }
                                }
                            }
                        }
                    } else {
                        pair2 = null;
                    }
                    tz00Var = pair2 != null ? new tz00(Integer.valueOf(iIntValue), (String) pair2.b, (aje) pair2.c) : null;
                } while (tz00Var == null);
                if (tz00Var != null) {
                    int iIntValue2 = ((Number) tz00Var.b).intValue();
                    String str3 = (String) tz00Var.c;
                    aje ajeVar = (aje) tz00Var.d;
                    if (str3.length() == 0) {
                        arrayListO0.remove(iIntValue2);
                    } else {
                        arrayListO0.set(iIntValue2, str3);
                    }
                    pair = new Pair(CollectionsKt.b0(arrayListO0, ServerSentEventKt.SPACE, null, null, null, 62), ajeVar);
                } else {
                    pair = new Pair(string, null);
                }
                String str4 = (String) pair.b;
                aje ajeVar2 = (aje) pair.c;
                String string2 = StringsKt.r0(str4).toString();
                if (c.t(string2, "-", false)) {
                    string2 = sdx.E(1, string2);
                    i = -1;
                    z = true;
                } else if (c.t(string2, Marker.ANY_NON_NULL_MARKER, false)) {
                    string2 = sdx.E(1, string2);
                    i = 1;
                    z = true;
                } else {
                    i = 1;
                    z = false;
                }
                String string3 = StringsKt.r0(string2).toString();
                int iIntValue3 = Integer.valueOf(i).intValue();
                List listSplit$default = StringsKt__StringsKt.split$default(string3, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, null);
                ArrayList arrayList = new ArrayList();
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    Double dE = e((String) it2.next());
                    if (dE != null) {
                        arrayList.add(dE);
                    }
                }
                if (!arrayList.isEmpty()) {
                    yie yieVar = new yie(ajeVar2, z, iIntValue3);
                    int size = arrayList.size();
                    if (size == 1) {
                        yieVar.a = Math.abs(((Number) arrayList.get(0)).doubleValue());
                        if (ajeVar2 != null || !c(string3)) {
                            d2 = yieVar.b;
                            if (d2 != null) {
                                dDoubleValue2 = d2.doubleValue();
                                if (dDoubleValue2 >= 0.0d) {
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            d3 = yieVar.c;
                            if (d3 != null) {
                                dDoubleValue = d3.doubleValue();
                                if (dDoubleValue >= 0.0d) {
                                }
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (Math.abs(yieVar.a) <= Double.MAX_VALUE) {
                                z4 = true;
                            }
                            if (!z2) {
                            }
                        }
                    } else if (size == 2) {
                        yieVar.a = Math.abs(((Number) arrayList.get(0)).doubleValue());
                        double dAbs = Math.abs(((Number) arrayList.get(1)).doubleValue());
                        yieVar.b = Double.valueOf(dAbs);
                        if (dAbs % 1.0d == 0.0d) {
                            d2 = yieVar.b;
                            if (d2 != null) {
                                dDoubleValue2 = d2.doubleValue();
                                if (dDoubleValue2 >= 0.0d) {
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            d3 = yieVar.c;
                            if (d3 != null) {
                                dDoubleValue = d3.doubleValue();
                                if (dDoubleValue >= 0.0d) {
                                }
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (Math.abs(yieVar.a) <= Double.MAX_VALUE) {
                                z4 = true;
                            }
                            if (!z2) {
                            }
                        }
                    } else if (size == 3) {
                        yieVar.a = Math.abs(((Number) arrayList.get(0)).doubleValue());
                        yieVar.b = Double.valueOf(Math.abs(((Number) arrayList.get(1)).doubleValue()));
                        yieVar.c = Double.valueOf(Math.abs(((Number) arrayList.get(2)).doubleValue()));
                        d2 = yieVar.b;
                        if (d2 != null) {
                            dDoubleValue2 = d2.doubleValue();
                            if (dDoubleValue2 >= 0.0d || dDoubleValue2 >= 60.0d) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else {
                            z2 = true;
                        }
                        d3 = yieVar.c;
                        if (d3 != null) {
                            dDoubleValue = d3.doubleValue();
                            if (dDoubleValue >= 0.0d || dDoubleValue >= 60.0d) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                        } else {
                            z3 = true;
                        }
                        if (Math.abs(yieVar.a) <= Double.MAX_VALUE && yieVar.a >= 0.0d) {
                            z4 = true;
                        }
                        if (!z2 && z3 && z4) {
                            return yieVar;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static Double e(String str) {
        String string = StringsKt.r0(str).toString();
        if (str.length() == 0) {
            string = null;
            break;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!StringsKt.M("0123456789.,+-", str.charAt(i))) {
                string = null;
                break;
            }
        }
        if (string == null) {
            return null;
        }
        String strReplace = string.replace(',', CoreConstants.DOT);
        strReplace.getClass();
        return b.f(strReplace);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    public static List f(String str) {
        List listC;
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (w52.u(a, str.charAt(i))) {
                break;
            }
            i++;
        }
        List listC2 = i == -1 ? null : a.c(new Pair(StringsKt.r0(sdx.J(i, str)).toString(), StringsKt.r0(str.substring(i + 1)).toString()));
        if (listC2 != null) {
            return listC2;
        }
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, null);
        if (listSplit$default.size() != 2) {
            listC = null;
        } else {
            String str2 = (String) CollectionsKt.W(0, listSplit$default);
            if (str2 == null) {
                str2 = "";
            }
            String str3 = (String) CollectionsKt.W(1, listSplit$default);
            String str4 = str3 != null ? str3 : "";
            boolean zL = StringsKt.L(str, ", ", false);
            boolean z = (StringsKt.L(str2, ",", false) && StringsKt.L(str4, ",", false)) ? false : true;
            if (zL || z) {
                listC = null;
            } else {
                listC = a.c(new Pair(StringsKt.r0(str2).toString(), StringsKt.r0(str4).toString()));
            }
        }
        if (listC != null) {
            return listC;
        }
        int iQ = StringsKt.Q(str, ',', 0, 6);
        List listC3 = iQ != -1 ? a.c(new Pair(StringsKt.r0(sdx.J(iQ, str)).toString(), StringsKt.r0(str.substring(iQ + 1)).toString())) : null;
        if (listC3 != null) {
            return listC3;
        }
        List listSplit$default2 = StringsKt__StringsKt.split$default(str, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, null);
        if (listSplit$default2.size() < 2) {
            return y9a.b;
        }
        IntRange intRangeL = ixr.l(1, listSplit$default2.size());
        ArrayList arrayList = new ArrayList(jz4.q(10, intRangeL));
        Iterator it = intRangeL.iterator();
        while (((oug) it).d) {
            int iNextInt = ((hug) it).nextInt();
            arrayList.add(new Pair(CollectionsKt.b0(listSplit$default2.subList(0, iNextInt), ServerSentEventKt.SPACE, null, null, null, 62), CollectionsKt.b0(listSplit$default2.subList(iNextInt, listSplit$default2.size()), ServerSentEventKt.SPACE, null, null, null, 62)));
        }
        return arrayList;
    }

    public static cje g(vie vieVar) {
        double d2 = vieVar.b;
        qt8 qt8Var = new qt8(d2);
        qt8 qt8Var2 = null;
        if (-90.0d > d2 || d2 > 90.0d) {
            qt8Var = null;
        }
        double d3 = vieVar.c;
        qt8 qt8Var3 = new qt8(d3);
        if (-180.0d <= d3 && d3 <= 180.0d) {
            qt8Var2 = qt8Var3;
        }
        return (qt8Var == null || qt8Var2 == null) ? egc.n : new bje(vieVar);
    }
}
