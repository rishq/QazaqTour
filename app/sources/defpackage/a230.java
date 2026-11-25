package defpackage;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import ch.qos.logback.classic.Level;
import io.ktor.http.ContentDisposition;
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
/* JADX INFO: loaded from: classes2.dex */
public abstract class a230 {
    public static final Pattern a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");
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

    public static void a(String str, x130 x130Var, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i;
        int i2;
        int i3;
        int i4 = x130Var.b;
        int length = spannableStringBuilder.length();
        String str2 = x130Var.a;
        str2.getClass();
        int i5 = -1;
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i4, length, 33);
                break;
            case "c":
                for (String str3 : x130Var.d) {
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
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
                break;
            case "v":
                spannableStringBuilder.setSpan(new bq20(x130Var.c), i4, length, 33);
                break;
            case "ruby":
                int iC = c(list2, str, x130Var);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, w130.c);
                int i6 = x130Var.b;
                int i7 = 0;
                int length2 = 0;
                while (i7 < arrayList.size()) {
                    if ("rt".equals(((w130) arrayList.get(i7)).a.a)) {
                        w130 w130Var = (w130) arrayList.get(i7);
                        int iC2 = c(list2, str, w130Var.a);
                        if (iC2 == i5) {
                            iC2 = iC != i5 ? iC : 1;
                        }
                        int i8 = w130Var.a.b - length2;
                        int i9 = w130Var.b - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i8, i9);
                        spannableStringBuilder.delete(i8, i9);
                        spannableStringBuilder.setSpan(new odu(charSequenceSubSequence.toString(), iC2), i6, i8, 33);
                        length2 = charSequenceSubSequence.length() + length2;
                        i6 = i8;
                    }
                    i7++;
                    i5 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList arrayListB = b(list2, str, x130Var);
        for (int i10 = 0; i10 < arrayListB.size(); i10++) {
            u130 u130Var = ((y130) arrayListB.get(i10)).c;
            int i11 = u130Var.l;
            if (i11 == -1 && u130Var.m == -1) {
                i = -1;
            } else {
                i = (u130Var.m == 1 ? (char) 2 : (char) 0) | (i11 == 1 ? (char) 1 : (char) 0);
            }
            if (i != -1) {
                int i12 = u130Var.l;
                if (i12 == -1 && u130Var.m == -1) {
                    i3 = -1;
                    i2 = 1;
                } else {
                    i2 = 1;
                    i3 = (i12 == 1 ? 1 : 0) | (u130Var.m == 1 ? 2 : 0);
                }
                iaj.P(spannableStringBuilder, new StyleSpan(i3), i4, length);
            } else {
                i2 = 1;
            }
            if (u130Var.j == i2) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i4, length, 33);
            }
            if (u130Var.k == i2) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
            }
            if (u130Var.g) {
                if (!u130Var.g) {
                    k530.f("Font color not defined");
                    return;
                }
                iaj.P(spannableStringBuilder, new ForegroundColorSpan(u130Var.f), i4, length);
            }
            if (u130Var.i) {
                if (!u130Var.i) {
                    k530.f("Background color not defined.");
                    return;
                }
                iaj.P(spannableStringBuilder, new BackgroundColorSpan(u130Var.h), i4, length);
            }
            if (u130Var.e != null) {
                iaj.P(spannableStringBuilder, new TypefaceSpan(u130Var.e), i4, length);
            }
            int i13 = u130Var.n;
            if (i13 == 1) {
                iaj.P(spannableStringBuilder, new AbsoluteSizeSpan((int) u130Var.o, true), i4, length);
            } else if (i13 == 2) {
                iaj.P(spannableStringBuilder, new RelativeSizeSpan(u130Var.o), i4, length);
            } else if (i13 == 3) {
                iaj.P(spannableStringBuilder, new RelativeSizeSpan(u130Var.o / 100.0f), i4, length);
            }
            if (u130Var.q) {
                spannableStringBuilder.setSpan(new w0g(), i4, length, 33);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static ArrayList b(List list, String str, x130 x130Var) {
        ?? size;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            u130 u130Var = (u130) list.get(i);
            String str2 = x130Var.a;
            Set set = x130Var.d;
            String str3 = x130Var.c;
            if (u130Var.a.isEmpty() && u130Var.b.isEmpty() && u130Var.c.isEmpty() && u130Var.d.isEmpty()) {
                size = TextUtils.isEmpty(str2);
            } else {
                int iA = u130.a(u130Var.d, u130.a(u130Var.b, u130.a(u130Var.a, 0, Pow2.MAX_POW2, str), 2, str2), 4, str3);
                size = (iA == -1 || !set.containsAll(u130Var.c)) ? 0 : iA + (u130Var.c.size() * 4);
            }
            if (size > 0) {
                arrayList.add(new y130(size, u130Var));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int c(List list, String str, x130 x130Var) {
        ArrayList arrayListB = b(list, str, x130Var);
        for (int i = 0; i < arrayListB.size(); i++) {
            int i2 = ((y130) arrayListB.get(i)).c.p;
            if (i2 != -1) {
                return i2;
            }
        }
        return -1;
    }

    public static v130 d(String str, Matcher matcher, lop lopVar, ArrayList arrayList) {
        z130 z130Var = new z130();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            z130Var.a = c230.c(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            z130Var.b = c230.c(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            e(strGroup3, z130Var);
            StringBuilder sb = new StringBuilder();
            String strN = lopVar.n(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strN)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strN.trim());
                strN = lopVar.n(StandardCharsets.UTF_8);
            }
            z130Var.c = f(str, sb.toString(), arrayList);
            return new v130(z130Var.a().a(), z130Var.a, z130Var.b);
        } catch (IllegalArgumentException unused) {
            sm30.I("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void e(String str, z130 z130Var) {
        int i;
        int i2;
        int i3;
        Matcher matcher = b.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    g(strGroup2, z130Var);
                } else {
                    if ("align".equals(strGroup)) {
                        switch (strGroup2) {
                            case "center":
                            case "middle":
                                i = 2;
                                break;
                            case "end":
                                i = 3;
                                break;
                            case "left":
                                i = 4;
                                break;
                            case "right":
                                i = 5;
                                break;
                            case "start":
                                i = 1;
                                break;
                            default:
                                sm30.I("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                                i = 2;
                                break;
                        }
                        z130Var.d = i;
                    } else if ("position".equals(strGroup)) {
                        int iIndexOf = strGroup2.indexOf(44);
                        if (iIndexOf != -1) {
                            String strSubstring = strGroup2.substring(iIndexOf + 1);
                            switch (strSubstring) {
                                case "line-left":
                                case "start":
                                    i2 = 0;
                                    break;
                                case "center":
                                case "middle":
                                    i2 = 1;
                                    break;
                                case "line-right":
                                case "end":
                                    i2 = 2;
                                    break;
                                default:
                                    sm30.I("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                                    i2 = Integer.MIN_VALUE;
                                    break;
                            }
                            z130Var.i = i2;
                            strGroup2 = strGroup2.substring(0, iIndexOf);
                        }
                        z130Var.h = c230.b(strGroup2);
                    } else if (ContentDisposition.Parameters.Size.equals(strGroup)) {
                        z130Var.j = c230.b(strGroup2);
                    } else if ("vertical".equals(strGroup)) {
                        if (strGroup2.equals("lr")) {
                            i3 = 2;
                        } else if (strGroup2.equals("rl")) {
                            i3 = 1;
                        } else {
                            sm30.I("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i3 = Integer.MIN_VALUE;
                        }
                        z130Var.k = i3;
                    } else {
                        sm30.I("WebvttCueParser", "Unknown cue setting " + strGroup + ServerSentEventKt.COLON + strGroup2);
                    }
                }
            } catch (NumberFormatException unused) {
                sm30.I("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    public static SpannedString f(String str, String str2, List list) {
        char c2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            String strTrim = "";
            if (i >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    a(str, (x130) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                a(str, new x130("", 0, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char cCharAt = str2.charAt(i);
            if (cCharAt == '&') {
                i++;
                int iIndexOf = str2.indexOf(59, i);
                int iIndexOf2 = str2.indexOf(32, i);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i, iIndexOf);
                    switch (strSubstring) {
                        case "gt":
                            spannableStringBuilder.append('>');
                            break;
                        case "lt":
                            spannableStringBuilder.append('<');
                            break;
                        case "amp":
                            spannableStringBuilder.append('&');
                            break;
                        case "nbsp":
                            spannableStringBuilder.append(' ');
                            break;
                        default:
                            sm30.I("WebvttCueParser", "ignoring unsupported entity: '&" + strSubstring + ";'");
                            break;
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) ServerSentEventKt.SPACE);
                    }
                    i = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i++;
            } else {
                int length = i + 1;
                if (length < str2.length()) {
                    boolean z = str2.charAt(length) == '/';
                    int iIndexOf3 = str2.indexOf(62, length);
                    length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                    int i2 = length - 2;
                    boolean z2 = str2.charAt(i2) == '/';
                    int i3 = i + (z ? 2 : 1);
                    if (!z2) {
                        i2 = length - 1;
                    }
                    String strSubstring2 = str2.substring(i3, i2);
                    if (!strSubstring2.trim().isEmpty()) {
                        String strTrim2 = strSubstring2.trim();
                        ln1.w(!strTrim2.isEmpty());
                        String str3 = va20.a;
                        String str4 = strTrim2.split("[ \\.]", 2)[0];
                        str4.getClass();
                        switch (str4) {
                            case "b":
                            case "c":
                            case "i":
                            case "u":
                            case "v":
                            case "rt":
                            case "lang":
                            case "ruby":
                                if (!z) {
                                    if (!z2) {
                                        int length2 = spannableStringBuilder.length();
                                        String strTrim3 = strSubstring2.trim();
                                        ln1.w(!strTrim3.isEmpty());
                                        int iIndexOf4 = strTrim3.indexOf(ServerSentEventKt.SPACE);
                                        if (iIndexOf4 == -1) {
                                            c2 = 0;
                                        } else {
                                            strTrim = strTrim3.substring(iIndexOf4).trim();
                                            c2 = 0;
                                            strTrim3 = strTrim3.substring(0, iIndexOf4);
                                        }
                                        String[] strArrSplit = strTrim3.split("\\.", -1);
                                        String str5 = strArrSplit[c2];
                                        HashSet hashSet = new HashSet();
                                        for (int i4 = 1; i4 < strArrSplit.length; i4++) {
                                            hashSet.add(strArrSplit[i4]);
                                        }
                                        arrayDeque.push(new x130(str5, length2, strTrim, hashSet));
                                    }
                                    break;
                                } else {
                                    while (!arrayDeque.isEmpty()) {
                                        x130 x130Var = (x130) arrayDeque.pop();
                                        a(str, x130Var, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new w130(x130Var, spannableStringBuilder.length()));
                                        }
                                        if (x130Var.a.equals(str4)) {
                                            break;
                                        }
                                    }
                                    break;
                                }
                                break;
                        }
                    }
                }
                i = length;
            }
        }
    }

    public static void g(String str, z130 z130Var) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(iIndexOf + 1);
            int i = 2;
            switch (strSubstring) {
                case "center":
                case "middle":
                    i = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i = 0;
                    break;
                default:
                    sm30.I("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                    i = Level.ALL_INT;
                    break;
            }
            z130Var.g = i;
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            z130Var.e = c230.b(str);
            z130Var.f = false;
        } else {
            z130Var.e = Integer.parseInt(str);
            z130Var.f = true;
        }
    }
}
