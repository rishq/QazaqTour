package defpackage;

import ch.qos.logback.core.pattern.parser.Parser;
import com.mapbox.common.MapboxServices;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j240 implements b140, Iterable {
    public final String b;

    public j240(String str) {
        if (str != null) {
            this.b = str;
        } else {
            k530.l("StringValue cannot be null.");
            throw null;
        }
    }

    @Override // defpackage.b140
    public final Double c() {
        String str = this.b;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // defpackage.b140
    public final String d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j240) {
            return this.b.equals(((j240) obj).b);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.b140
    public final b140 f(String str, gi40 gi40Var, ArrayList arrayList) {
        String str2;
        String str3;
        String str4;
        int i;
        int i2;
        int i3;
        gi40 gi40Var2;
        String str5 = "hasOwnProperty";
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || Parser.REPLACE_CONVERTER_WORD.equals(str) || MapboxServices.SEARCH.equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "trim";
        } else {
            str2 = "trim";
            if (!str2.equals(str)) {
                k530.l(str.concat(" is not a String function"));
                return null;
            }
        }
        byte b = -1;
        switch (str.hashCode()) {
            case -1789698943:
                str5 = str5;
                str3 = "charAt";
                str4 = "toString";
                if (str.equals(str5)) {
                    b = 0;
                }
                break;
            case -1776922004:
                str3 = "charAt";
                str4 = "toString";
                str5 = str5;
                if (str.equals(str4)) {
                    b = 1;
                }
                break;
            case -1464939364:
                str3 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    str5 = str5;
                    str4 = "toString";
                    b = 2;
                } else {
                    str4 = "toString";
                }
                break;
            case -1361633751:
                str3 = "charAt";
                if (str.equals(str3)) {
                    b = 3;
                }
                str4 = "toString";
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    b = 4;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b = 5;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case -906336856:
                if (str.equals(MapboxServices.SEARCH)) {
                    b = 6;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    b = 7;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b = 8;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    b = 9;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case 3568674:
                if (str.equals(str2)) {
                    b = 10;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case 103668165:
                if (str.equals("match")) {
                    b = 11;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b = 12;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case 109648666:
                if (str.equals("split")) {
                    b = HttpConstants.CR;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b = 14;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case 1094496948:
                if (str.equals(Parser.REPLACE_CONVERTER_WORD)) {
                    b = 15;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b = 16;
                }
                str3 = "charAt";
                str4 = "toString";
                break;
            default:
                str3 = "charAt";
                str4 = "toString";
                break;
        }
        String strD = "undefined";
        String str6 = str5;
        String str7 = this.b;
        switch (b) {
            case 0:
                y450.e(1, str6, arrayList);
                b140 b140VarP = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                if (!"length".equals(b140VarP.d())) {
                    double dDoubleValue = b140VarP.c().doubleValue();
                    if (dDoubleValue != Math.floor(dDoubleValue) || (i = (int) dDoubleValue) < 0 || i >= str7.length()) {
                        return b140.v1;
                    }
                }
                return b140.u1;
            case 1:
                y450.e(0, str4, arrayList);
                return this;
            case 2:
                y450.e(0, "toLocaleLowerCase", arrayList);
                return new j240(str7.toLowerCase());
            case 3:
                y450.n(1, str3, arrayList);
                int iA = !arrayList.isEmpty() ? (int) y450.a(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue()) : 0;
                return (iA < 0 || iA >= str7.length()) ? b140.w1 : new j240(String.valueOf(str7.charAt(iA)));
            case 4:
                if (!arrayList.isEmpty()) {
                    StringBuilder sb = new StringBuilder(str7);
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        sb.append(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(i4)).d());
                    }
                    return new j240(sb.toString());
                }
                return this;
            case 5:
                y450.e(0, "toLowerCase", arrayList);
                return new j240(str7.toLowerCase(Locale.ENGLISH));
            case 6:
                y450.n(1, MapboxServices.SEARCH, arrayList);
                Matcher matcher = Pattern.compile(arrayList.isEmpty() ? "undefined" : ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).d()).matcher(str7);
                return matcher.find() ? new ow30(Double.valueOf(matcher.start())) : new ow30(Double.valueOf(-1.0d));
            case 7:
                y450.e(0, "toLocaleUpperCase", arrayList);
                return new j240(str7.toUpperCase());
            case 8:
                y450.n(2, "lastIndexOf", arrayList);
                strD = arrayList.size() > 0 ? ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).d() : "undefined";
                double dDoubleValue2 = arrayList.size() < 2 ? Double.NaN : ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue();
                return new ow30(Double.valueOf(str7.lastIndexOf(strD, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : y450.a(dDoubleValue2)))));
            case 9:
                y450.e(0, "toUpperCase", arrayList);
                return new j240(str7.toUpperCase(Locale.ENGLISH));
            case 10:
                y450.e(0, "toUpperCase", arrayList);
                return new j240(str7.trim());
            case 11:
                y450.n(1, "match", arrayList);
                Matcher matcher2 = Pattern.compile(arrayList.size() <= 0 ? "" : ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).d()).matcher(str7);
                return matcher2.find() ? new cu30(new j240(matcher2.group())) : b140.q1;
            case 12:
                y450.n(2, "slice", arrayList);
                double dA = y450.a(!arrayList.isEmpty() ? ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue() : 0.0d);
                int iMax = (int) (dA < 0.0d ? Math.max(((double) str7.length()) + dA, 0.0d) : Math.min(dA, str7.length()));
                double dA2 = y450.a(arrayList.size() > 1 ? ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue() : str7.length());
                return new j240(str7.substring(iMax, Math.max(0, ((int) (dA2 < 0.0d ? Math.max(((double) str7.length()) + dA2, 0.0d) : Math.min(dA2, str7.length()))) - iMax) + iMax));
            case 13:
                y450.n(2, "split", arrayList);
                if (str7.length() == 0) {
                    return new cu30(this);
                }
                ArrayList arrayList2 = new ArrayList();
                if (arrayList.isEmpty()) {
                    arrayList2.add(this);
                } else {
                    String strD2 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).d();
                    long j = arrayList.size() > 1 ? ((long) y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue())) & 4294967295L : 2147483647L;
                    if (j == 0) {
                        return new cu30();
                    }
                    String[] strArrSplit = str7.split(Pattern.quote(strD2), ((int) j) + 1);
                    int length = strArrSplit.length;
                    if (!strD2.isEmpty() || strArrSplit.length <= 0) {
                        i2 = 0;
                    } else {
                        boolean zIsEmpty = strArrSplit[0].isEmpty();
                        i2 = zIsEmpty;
                        if (strArrSplit[strArrSplit.length - 1].isEmpty()) {
                            length = strArrSplit.length - 1;
                            i2 = zIsEmpty;
                        }
                    }
                    if (strArrSplit.length > j) {
                        length--;
                    }
                    while (i2 < length) {
                        arrayList2.add(new j240(strArrSplit[i2]));
                        i2++;
                    }
                }
                return new cu30(arrayList2);
            case 14:
                y450.n(2, "substring", arrayList);
                int iA2 = !arrayList.isEmpty() ? (int) y450.a(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue()) : 0;
                int iA3 = arrayList.size() > 1 ? (int) y450.a(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue()) : str7.length();
                int iMin = Math.min(Math.max(iA2, 0), str7.length());
                int iMin2 = Math.min(Math.max(iA3, 0), str7.length());
                return new j240(str7.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
            case 15:
                y450.n(2, Parser.REPLACE_CONVERTER_WORD, arrayList);
                boolean zIsEmpty2 = arrayList.isEmpty();
                b140 b140VarA = b140.p1;
                if (!zIsEmpty2) {
                    strD = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).d();
                    if (arrayList.size() > 1) {
                        b140VarA = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
                    }
                }
                int iIndexOf = str7.indexOf(strD);
                if (iIndexOf >= 0) {
                    if (b140VarA instanceof sy30) {
                        i3 = 0;
                        b140VarA = ((sy30) b140VarA).a(gi40Var, Arrays.asList(new j240(strD), new ow30(Double.valueOf(iIndexOf)), this));
                    } else {
                        i3 = 0;
                    }
                    return new j240(d6e.B(str7.substring(i3, iIndexOf), b140VarA.d(), str7.substring(strD.length() + iIndexOf)));
                }
                return this;
            case 16:
                y450.n(2, "indexOf", arrayList);
                if (arrayList.size() <= 0) {
                    gi40Var2 = gi40Var;
                } else {
                    gi40Var2 = gi40Var;
                    strD = ((g620) gi40Var2.d).p(gi40Var2, (b140) arrayList.get(0)).d();
                }
                return new ow30(Double.valueOf(str7.indexOf(strD, (int) y450.a(arrayList.size() < 2 ? 0.0d : ((g620) gi40Var2.d).p(gi40Var2, (b140) arrayList.get(1)).c().doubleValue()))));
            default:
                k530.l("Command not supported");
                return null;
        }
    }

    @Override // defpackage.b140
    public final Iterator h() {
        return new t340(this, (byte) 1);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.b140
    public final b140 i() {
        return new j240(this.b);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new t340(this, (byte) 0);
    }

    @Override // defpackage.b140
    public final Boolean k() {
        return Boolean.valueOf(!this.b.isEmpty());
    }

    public final String toString() {
        return d6e.B("\"", this.b, "\"");
    }
}
