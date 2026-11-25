package defpackage;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.ktor.sse.ServerSentEventKt;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class oy30 {
    public static final Pattern a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    public static final Pattern b = Pattern.compile("(\\S+?):(\\S+)");
    public static final Map c;
    public static final Map d;

    static {
        HashMap map = new HashMap();
        yjx.q(255, 255, 255, map, "white");
        yjx.q(0, 255, 0, map, "lime");
        yjx.q(0, 255, 255, map, "cyan");
        yjx.q(255, 0, 0, map, "red");
        yjx.q(255, 255, 0, map, "yellow");
        yjx.q(255, 0, 255, map, "magenta");
        yjx.q(0, 0, 255, map, "blue");
        yjx.q(0, 0, 0, map, "black");
        c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        yjx.q(255, 255, 255, map2, "bg_white");
        yjx.q(0, 255, 0, map2, "bg_lime");
        yjx.q(0, 255, 255, map2, "bg_cyan");
        yjx.q(255, 0, 0, map2, "bg_red");
        yjx.q(255, 255, 0, map2, "bg_yellow");
        yjx.q(255, 0, 255, map2, "bg_magenta");
        yjx.q(0, 0, 255, map2, "bg_blue");
        yjx.q(0, 0, 0, map2, "bg_black");
        d = Collections.unmodifiableMap(map2);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0214  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Instruction removed from duplicated block: B:125:0x0214, please report this as an issue */
    public static SpannedString a(String str, String str2, List list) {
        int i;
        int i2;
        int i3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            String strTrim = "";
            if (i5 >= str2.length()) {
                break;
            }
            int i6 = i5 + 1;
            char cCharAt = str2.charAt(i5);
            if (cCharAt == '&') {
                int iIndexOf = str2.indexOf(59, i6);
                int iIndexOf2 = str2.indexOf(32, i6);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i6, iIndexOf);
                    int iHashCode = strSubstring.hashCode();
                    if (iHashCode != 3309) {
                        if (iHashCode != 3464) {
                            if (iHashCode != 96708) {
                                if (iHashCode == 3374865 && strSubstring.equals("nbsp")) {
                                    spannableStringBuilder.append(' ');
                                } else {
                                    uwm.T("WebvttCueParser", "ignoring unsupported entity: '&" + strSubstring + ";'");
                                }
                            } else if (strSubstring.equals("amp")) {
                                spannableStringBuilder.append('&');
                            } else {
                                uwm.T("WebvttCueParser", "ignoring unsupported entity: '&" + strSubstring + ";'");
                            }
                        } else if (strSubstring.equals("lt")) {
                            spannableStringBuilder.append('<');
                        } else {
                            uwm.T("WebvttCueParser", "ignoring unsupported entity: '&" + strSubstring + ";'");
                        }
                    } else if (strSubstring.equals("gt")) {
                        spannableStringBuilder.append('>');
                    } else {
                        uwm.T("WebvttCueParser", "ignoring unsupported entity: '&" + strSubstring + ";'");
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) ServerSentEventKt.SPACE);
                    }
                    i5 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
                i4 = 0;
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
            } else if (i6 < str2.length()) {
                char cCharAt2 = str2.charAt(i6);
                int iIndexOf3 = str2.indexOf(62, i6);
                int length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                int i7 = length - 2;
                if (str2.charAt(i7) == '/') {
                    i2 = i4;
                    i = 1;
                } else {
                    i = i4;
                    i2 = i;
                }
                int i8 = i5 + (cCharAt2 == '/' ? 2 : 1);
                if (i == 0) {
                    i7 = length - 1;
                }
                String strSubstring2 = str2.substring(i8, i7);
                if (strSubstring2.trim().isEmpty()) {
                    i3 = i2;
                } else {
                    String strTrim2 = strSubstring2.trim();
                    i150.d(!strTrim2.isEmpty());
                    int i9 = vi50.a;
                    String str3 = strTrim2.split("[ \\.]", 2)[i2];
                    int iHashCode2 = str3.hashCode();
                    if (iHashCode2 == 98 ? !str3.equals("b") : iHashCode2 == 99 ? !str3.equals("c") : iHashCode2 == 105 ? !str3.equals(IntegerTokenConverter.CONVERTER_KEY) : iHashCode2 == 3650 ? !str3.equals("rt") : iHashCode2 == 3314158 ? !str3.equals("lang") : iHashCode2 == 3511770 ? !str3.equals("ruby") : iHashCode2 == 117 ? !str3.equals("u") : !(iHashCode2 == 118 && str3.equals("v"))) {
                        i3 = i2;
                    } else {
                        if (cCharAt2 == '/') {
                            while (!arrayDeque.isEmpty()) {
                                my30 my30Var = (my30) arrayDeque.pop();
                                e(str, my30Var, arrayList, spannableStringBuilder, list);
                                if (arrayDeque.isEmpty()) {
                                    arrayList.clear();
                                } else {
                                    arrayList.add(new ly30(my30Var, spannableStringBuilder.length()));
                                }
                                if (my30Var.a.equals(str3)) {
                                    break;
                                }
                            }
                        } else if (i == 0) {
                            int length2 = spannableStringBuilder.length();
                            String strTrim3 = strSubstring2.trim();
                            i150.d(!strTrim3.isEmpty());
                            int iIndexOf4 = strTrim3.indexOf(ServerSentEventKt.SPACE);
                            if (iIndexOf4 == -1) {
                                i3 = i2;
                            } else {
                                strTrim = strTrim3.substring(iIndexOf4).trim();
                                i3 = i2;
                                strTrim3 = strTrim3.substring(i3, iIndexOf4);
                            }
                            String[] strArrSplit = strTrim3.split("\\.", -1);
                            String str4 = strArrSplit[i3];
                            HashSet hashSet = new HashSet();
                            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                                hashSet.add(strArrSplit[i10]);
                            }
                            arrayDeque.push(new my30(str4, length2, strTrim, hashSet));
                        }
                        i3 = i2;
                    }
                }
                i5 = length;
                i4 = i3;
            }
            i5 = i6;
            i4 = 0;
        }
        while (!arrayDeque.isEmpty()) {
            e(str, (my30) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        e(str, new my30("", i4, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    public static int b(List list, String str, my30 my30Var) {
        ArrayList arrayListD = d(list, str, my30Var);
        for (int i = 0; i < arrayListD.size(); i++) {
            int i2 = ((ny30) arrayListD.get(i)).c.o;
            if (i2 != -1) {
                return i2;
            }
        }
        return -1;
    }

    public static ky30 c(String str, Matcher matcher, rd50 rd50Var, ArrayList arrayList) {
        z130 z130Var = new z130();
        try {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw null;
            }
            z130Var.a = f9j.N(strGroup);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null) {
                throw null;
            }
            z130Var.b = f9j.N(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            f(strGroup3, z130Var);
            StringBuilder sb = new StringBuilder();
            String strF = rd50Var.F(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strF)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strF.trim());
                strF = rd50Var.F(StandardCharsets.UTF_8);
            }
            z130Var.c = a(str, sb.toString(), arrayList);
            return new ky30(z130Var.b().a(), z130Var.a, z130Var.b);
        } catch (IllegalArgumentException unused) {
            uwm.T("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    public static ArrayList d(List list, String str, my30 my30Var) {
        int size;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            jy30 jy30Var = (jy30) list.get(i);
            String str2 = my30Var.a;
            Set set = my30Var.d;
            String str3 = my30Var.c;
            if (!jy30Var.a.isEmpty() || !jy30Var.b.isEmpty() || !jy30Var.c.isEmpty() || !jy30Var.d.isEmpty()) {
                int iA = jy30.a(jy30Var.d, jy30.a(jy30Var.b, jy30.a(jy30Var.a, 0, Pow2.MAX_POW2, str), 2, str2), 4, str3);
                if (iA == -1 || !set.containsAll(jy30Var.c)) {
                    size = 0;
                } else {
                    size = iA + (jy30Var.c.size() * 4);
                }
            } else if (TextUtils.isEmpty(str2)) {
                size = 1;
            } else {
                size = 0;
            }
            if (size > 0) {
                arrayList.add(new ny30(size, jy30Var));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static void e(String str, my30 my30Var, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i;
        int i2;
        int i3;
        int i4 = my30Var.b;
        int length = spannableStringBuilder.length();
        String str2 = my30Var.a;
        int iHashCode = str2.hashCode();
        int i5 = -1;
        if (iHashCode != 0) {
            if (iHashCode != 105) {
                if (iHashCode != 3314158) {
                    if (iHashCode == 3511770) {
                        if (!str2.equals("ruby")) {
                            return;
                        }
                        int iB = b(list2, str, my30Var);
                        ArrayList arrayList = new ArrayList(list.size());
                        arrayList.addAll(list);
                        Collections.sort(arrayList, ly30.c);
                        int i6 = my30Var.b;
                        int i7 = 0;
                        int length2 = 0;
                        while (i7 < arrayList.size()) {
                            if ("rt".equals(((ly30) arrayList.get(i7)).a.a)) {
                                ly30 ly30Var = (ly30) arrayList.get(i7);
                                int iB2 = b(list2, str, ly30Var.a);
                                if (iB2 == i5) {
                                    iB2 = iB != i5 ? iB : 1;
                                }
                                int i8 = ly30Var.a.b - length2;
                                int i9 = ly30Var.b - length2;
                                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i8, i9);
                                spannableStringBuilder.delete(i8, i9);
                                spannableStringBuilder.setSpan(new rz40(charSequenceSubSequence.toString(), iB2), i6, i8, 33);
                                length2 += charSequenceSubSequence.length();
                                i6 = i8;
                            }
                            i7++;
                            i5 = -1;
                        }
                    } else if (iHashCode != 98) {
                        if (iHashCode == 99) {
                            if (!str2.equals("c")) {
                                return;
                            }
                            for (String str3 : my30Var.d) {
                                Map map = c;
                                if (map.containsKey(str3)) {
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i4, length, 33);
                                } else {
                                    Map map2 = d;
                                    if (map2.containsKey(str3)) {
                                        spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i4, length, 33);
                                    }
                                }
                            }
                        } else if (iHashCode != 117) {
                            if (iHashCode != 118 || !str2.equals("v")) {
                                return;
                            } else {
                                spannableStringBuilder.setSpan(new t050(my30Var.c), i4, length, 33);
                            }
                        } else if (!str2.equals("u")) {
                            return;
                        } else {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
                        }
                    } else if (!str2.equals("b")) {
                        return;
                    } else {
                        spannableStringBuilder.setSpan(new StyleSpan(1), i4, length, 33);
                    }
                } else if (!str2.equals("lang")) {
                    return;
                }
            } else if (!str2.equals(IntegerTokenConverter.CONVERTER_KEY)) {
                return;
            } else {
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, length, 33);
            }
        } else if (!str2.equals("")) {
            return;
        }
        ArrayList arrayListD = d(list2, str, my30Var);
        for (int i10 = 0; i10 < arrayListD.size(); i10++) {
            jy30 jy30Var = ((ny30) arrayListD.get(i10)).c;
            int i11 = jy30Var.k;
            if (i11 == -1 && jy30Var.l == -1) {
                i = -1;
            } else {
                i = (jy30Var.l == 1 ? (char) 2 : (char) 0) | (i11 == 1 ? (char) 1 : (char) 0);
            }
            if (i != -1) {
                int i12 = jy30Var.k;
                if (i12 == -1 && jy30Var.l == -1) {
                    i3 = -1;
                    i2 = 1;
                } else {
                    i2 = 1;
                    i3 = (i12 == 1 ? 1 : 0) | (jy30Var.l == 1 ? 2 : 0);
                }
                a050.d(spannableStringBuilder, new StyleSpan(i3), i4, length);
            } else {
                i2 = 1;
            }
            if (jy30Var.j == i2) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
            }
            if (jy30Var.g) {
                if (!jy30Var.g) {
                    k530.f("Font color not defined");
                    return;
                }
                a050.d(spannableStringBuilder, new ForegroundColorSpan(jy30Var.f), i4, length);
            }
            if (jy30Var.i) {
                if (!jy30Var.i) {
                    k530.f("Background color not defined.");
                    return;
                }
                a050.d(spannableStringBuilder, new BackgroundColorSpan(jy30Var.h), i4, length);
            }
            if (jy30Var.e != null) {
                a050.d(spannableStringBuilder, new TypefaceSpan(jy30Var.e), i4, length);
            }
            int i13 = jy30Var.m;
            if (i13 == 1) {
                a050.d(spannableStringBuilder, new AbsoluteSizeSpan((int) jy30Var.n, true), i4, length);
            } else if (i13 == 2) {
                a050.d(spannableStringBuilder, new RelativeSizeSpan(jy30Var.n), i4, length);
            } else if (i13 == 3) {
                a050.d(spannableStringBuilder, new RelativeSizeSpan(jy30Var.n / 100.0f), i4, length);
            }
            if (jy30Var.p) {
                spannableStringBuilder.setSpan(new iz40(), i4, length, 33);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x009e A[Catch: NumberFormatException -> 0x01ab, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01ab, blocks: (B:6:0x0022, B:9:0x003a, B:11:0x0042, B:13:0x004a, B:15:0x0052, B:16:0x0059, B:18:0x0061, B:19:0x007e, B:32:0x00a8, B:31:0x009e, B:33:0x00ac, B:35:0x00b2, B:57:0x00f8, B:56:0x00f0, B:58:0x00fe, B:59:0x0106, B:81:0x014a, B:80:0x0140, B:82:0x014e, B:84:0x0154, B:100:0x0188, B:99:0x0181, B:101:0x018e, B:103:0x0196, B:104:0x01a0), top: B:108:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f0 A[Catch: NumberFormatException -> 0x01ab, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01ab, blocks: (B:6:0x0022, B:9:0x003a, B:11:0x0042, B:13:0x004a, B:15:0x0052, B:16:0x0059, B:18:0x0061, B:19:0x007e, B:32:0x00a8, B:31:0x009e, B:33:0x00ac, B:35:0x00b2, B:57:0x00f8, B:56:0x00f0, B:58:0x00fe, B:59:0x0106, B:81:0x014a, B:80:0x0140, B:82:0x014e, B:84:0x0154, B:100:0x0188, B:99:0x0181, B:101:0x018e, B:103:0x0196, B:104:0x01a0), top: B:108:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0140 A[Catch: NumberFormatException -> 0x01ab, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01ab, blocks: (B:6:0x0022, B:9:0x003a, B:11:0x0042, B:13:0x004a, B:15:0x0052, B:16:0x0059, B:18:0x0061, B:19:0x007e, B:32:0x00a8, B:31:0x009e, B:33:0x00ac, B:35:0x00b2, B:57:0x00f8, B:56:0x00f0, B:58:0x00fe, B:59:0x0106, B:81:0x014a, B:80:0x0140, B:82:0x014e, B:84:0x0154, B:100:0x0188, B:99:0x0181, B:101:0x018e, B:103:0x0196, B:104:0x01a0), top: B:108:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x017f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0181 A[Catch: NumberFormatException -> 0x01ab, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01ab, blocks: (B:6:0x0022, B:9:0x003a, B:11:0x0042, B:13:0x004a, B:15:0x0052, B:16:0x0059, B:18:0x0061, B:19:0x007e, B:32:0x00a8, B:31:0x009e, B:33:0x00ac, B:35:0x00b2, B:57:0x00f8, B:56:0x00f0, B:58:0x00fe, B:59:0x0106, B:81:0x014a, B:80:0x0140, B:82:0x014e, B:84:0x0154, B:100:0x0188, B:99:0x0181, B:101:0x018e, B:103:0x0196, B:104:0x01a0), top: B:108:0x0022 }] */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0112, code lost:
    
        if (r6.equals("start") != false) goto L81;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void f(java.lang.String r16, defpackage.z130 r17) {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy30.f(java.lang.String, z130):void");
    }
}
