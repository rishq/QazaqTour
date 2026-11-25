package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.helper.ValidationException;
import org.jsoup.select.Selector$SelectorParseException;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ntr {
    public static final String[] d = {",", ">", Marker.ANY_NON_NULL_MARKER, "~", ServerSentEventKt.SPACE};
    public static final String[] e = {"=", "!=", "^=", "$=", "*=", "~="};
    public static final Pattern f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
    public static final Pattern g = Pattern.compile("([+-])?(\\d+)");
    public final d5g a;
    public final String b;
    public final ArrayList c = new ArrayList();

    public ntr(String str) {
        tb20.I(str);
        String strTrim = str.trim();
        this.b = strTrim;
        this.a = new d5g(strTrim);
    }

    public static jwa j(String str) {
        try {
            return new ntr(str).i();
        } catch (IllegalArgumentException e2) {
            throw new Selector$SelectorParseException(e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114  */
    /* JADX WARN: Code duplicated, block: B:50:0x0127  */
    /* JADX WARN: Code duplicated, block: B:52:0x013d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0149  */
    public final void a(char c) {
        jwa l15Var;
        Object obj;
        boolean z;
        l15 l15Var2;
        n15 n15Var;
        d5g d5gVar = this.a;
        d5gVar.h();
        StringBuilder sbB = hdx.b();
        while (!d5gVar.i()) {
            if (d5gVar.k("(")) {
                sbB.append("(");
                sbB.append(d5gVar.b(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR));
                sbB.append(")");
            } else if (d5gVar.k("[")) {
                sbB.append("[");
                sbB.append(d5gVar.b('[', ']'));
                sbB.append("]");
            } else if (!d5gVar.l(d)) {
                sbB.append(d5gVar.e());
            } else if (sbB.length() > 0) {
                break;
            } else {
                d5gVar.e();
            }
        }
        jwa jwaVarJ = j(hdx.g(sbB));
        ArrayList arrayList = this.c;
        if (arrayList.size() == 1) {
            l15Var = (jwa) arrayList.get(0);
            if ((l15Var instanceof m15) && c != ',') {
                m15 m15Var = (m15) l15Var;
                int i = m15Var.b;
                jwa jwaVar = i > 0 ? (jwa) m15Var.a.get(i - 1) : null;
                obj = l15Var;
                l15Var = jwaVar;
                z = true;
            }
            arrayList.clear();
            if (c != ' ') {
                ydx ydxVar = new ydx((byte) 3);
                ydxVar.a = l15Var;
                l15Var2 = new l15(ydxVar, jwaVarJ);
            } else if (c != '>') {
                ydx ydxVar2 = new ydx((byte) 0);
                ydxVar2.a = l15Var;
                l15Var2 = new l15(ydxVar2, jwaVarJ);
            } else {
                if (c != '~') {
                    if (c != '+') {
                        ydx ydxVar3 = new ydx((byte) 1);
                        ydxVar3.a = l15Var;
                        l15Var2 = new l15(ydxVar3, jwaVarJ);
                    } else {
                        if (c == ',') {
                            throw new Selector$SelectorParseException("Unknown combinator '%s'", Character.valueOf(c));
                        }
                        if (l15Var instanceof m15) {
                            n15Var = (m15) l15Var;
                        } else {
                            m15 m15Var2 = new m15();
                            ArrayList arrayList2 = m15Var2.a;
                            arrayList2.add(l15Var);
                            m15Var2.b = arrayList2.size();
                            n15Var = m15Var2;
                        }
                        ArrayList arrayList3 = n15Var.a;
                        arrayList3.add(jwaVarJ);
                        n15Var.b = arrayList3.size();
                    }
                    if (z) {
                        m15 m15Var3 = (m15) obj;
                        m15Var3.a.set(m15Var3.b - 1, n15Var);
                    } else {
                        obj = n15Var;
                    }
                    arrayList.add(obj);
                }
                ydx ydxVar4 = new ydx((byte) 4);
                ydxVar4.a = l15Var;
                l15Var2 = new l15(ydxVar4, jwaVarJ);
            }
            n15Var = l15Var2;
            if (z) {
                m15 m15Var4 = (m15) obj;
                m15Var4.a.set(m15Var4.b - 1, n15Var);
            } else {
                obj = n15Var;
            }
            arrayList.add(obj);
        }
        l15Var = new l15(arrayList);
        obj = l15Var;
        z = false;
        arrayList.clear();
        if (c != ' ') {
            ydx ydxVar5 = new ydx((byte) 3);
            ydxVar5.a = l15Var;
            l15Var2 = new l15(ydxVar5, jwaVarJ);
        } else if (c != '>') {
            ydx ydxVar6 = new ydx((byte) 0);
            ydxVar6.a = l15Var;
            l15Var2 = new l15(ydxVar6, jwaVarJ);
        } else {
            if (c != '~') {
                if (c != '+') {
                    ydx ydxVar7 = new ydx((byte) 1);
                    ydxVar7.a = l15Var;
                    l15Var2 = new l15(ydxVar7, jwaVarJ);
                } else {
                    if (c == ',') {
                        throw new Selector$SelectorParseException("Unknown combinator '%s'", Character.valueOf(c));
                    }
                    if (l15Var instanceof m15) {
                        n15Var = (m15) l15Var;
                    } else {
                        m15 m15Var5 = new m15();
                        ArrayList arrayList4 = m15Var5.a;
                        arrayList4.add(l15Var);
                        m15Var5.b = arrayList4.size();
                        n15Var = m15Var5;
                    }
                    ArrayList arrayList5 = n15Var.a;
                    arrayList5.add(jwaVarJ);
                    n15Var.b = arrayList5.size();
                }
                if (z) {
                    m15 m15Var6 = (m15) obj;
                    m15Var6.a.set(m15Var6.b - 1, n15Var);
                } else {
                    obj = n15Var;
                }
                arrayList.add(obj);
            }
            ydx ydxVar8 = new ydx((byte) 4);
            ydxVar8.a = l15Var;
            l15Var2 = new l15(ydxVar8, jwaVarJ);
        }
        n15Var = l15Var2;
        if (z) {
            m15 m15Var7 = (m15) obj;
            m15Var7.a.set(m15Var7.b - 1, n15Var);
        } else {
            obj = n15Var;
        }
        arrayList.add(obj);
    }

    public final int b() {
        String strTrim = this.a.c().trim();
        String[] strArr = hdx.a;
        boolean z = false;
        if (strTrim != null && strTrim.length() != 0) {
            int length = strTrim.length();
            for (int i = 0; i < length; i++) {
                if (Character.isDigit(strTrim.codePointAt(i))) {
                }
            }
            z = true;
        }
        if (z) {
            return Integer.parseInt(strTrim);
        }
        throw new ValidationException("Index must be numeric");
    }

    public final void c(boolean z) {
        String str = z ? ":containsOwn" : ":contains";
        d5g d5gVar = this.a;
        d5gVar.f(str);
        String strO = d5g.o(d5gVar.b(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR));
        tb20.J(strO, str.concat("(text) query must not be empty"));
        this.c.add(z ? new bwa(strO, (byte) 4) : new bwa(strO, (byte) 5));
    }

    public final void d(boolean z) {
        String str = z ? ":containsWholeOwnText" : ":containsWholeText";
        d5g d5gVar = this.a;
        d5gVar.f(str);
        String strO = d5g.o(d5gVar.b(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR));
        tb20.J(strO, str.concat("(text) query must not be empty"));
        boolean z2 = false;
        this.c.add(z ? new bwa((byte) 6, strO, z2) : new bwa((byte) 7, strO, z2));
    }

    public final void e(boolean z, boolean z2) {
        int i;
        int i2;
        String strN = syi.N(this.a.c());
        Matcher matcher = f.matcher(strN);
        Matcher matcher2 = g.matcher(strN);
        if ("odd".equals(strN)) {
            i2 = 2;
            i = 1;
        } else {
            if ("even".equals(strN)) {
                i2 = 2;
            } else if (matcher.matches()) {
                i2 = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                if (matcher.group(4) != null) {
                    i = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
                }
            } else {
                if (!matcher2.matches()) {
                    throw new Selector$SelectorParseException("Could not parse nth-index '%s': unexpected format", strN);
                }
                i = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i2 = 0;
            }
            i = 0;
        }
        ArrayList arrayList = this.c;
        if (z2) {
            if (z) {
                arrayList.add(new hwa(i2, i, (byte) 2));
                return;
            } else {
                arrayList.add(new hwa(i2, i, (byte) 3));
                return;
            }
        }
        if (z) {
            arrayList.add(new hwa(i2, i, (byte) 1));
        } else {
            arrayList.add(new hwa(i2, i, (byte) 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        d5g d5gVar = this.a;
        boolean zJ = d5gVar.j("#");
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        ArrayList arrayList = this.c;
        if (zJ) {
            String strG = d5gVar.g();
            tb20.I(strG);
            arrayList.add(new bwa((byte) 8, strG, z));
            return;
        }
        byte b = 2;
        if (d5gVar.j(".")) {
            String strG2 = d5gVar.g();
            tb20.I(strG2);
            arrayList.add(new bwa(b, strG2.trim(), objArr7 == true ? 1 : 0));
            return;
        }
        byte b2 = 1;
        if (d5gVar.m() || d5gVar.k("*|")) {
            int i = d5gVar.c;
            while (!d5gVar.i() && (d5gVar.m() || d5gVar.l("*|", "|", "_", "-"))) {
                d5gVar.c++;
            }
            String strN = syi.N(d5gVar.b.substring(i, d5gVar.c));
            tb20.I(strN);
            byte b3 = 9;
            if (!strN.startsWith("*|")) {
                if (strN.contains("|")) {
                    strN = strN.replace("|", ServerSentEventKt.COLON);
                }
                arrayList.add(new bwa(b3, strN, objArr == true ? 1 : 0));
                return;
            }
            List listAsList = Arrays.asList(new bwa(b3, strN.substring(2), objArr3 == true ? 1 : 0), new bwa((byte) 10, strN.replace("*|", ServerSentEventKt.COLON), objArr2 == true ? 1 : 0));
            m15 m15Var = new m15();
            int i2 = m15Var.b;
            ArrayList arrayList2 = m15Var.a;
            if (i2 > 1) {
                arrayList2.add(new l15(listAsList));
            } else {
                arrayList2.addAll(listAsList);
            }
            m15Var.b = arrayList2.size();
            arrayList.add(m15Var);
            return;
        }
        boolean zK = d5gVar.k("[");
        byte b4 = 4;
        byte b5 = 3;
        String str = this.b;
        if (zK) {
            d5g d5gVar2 = new d5g(d5gVar.b('[', ']'));
            int i3 = d5gVar2.c;
            while (!d5gVar2.i() && !d5gVar2.l(e)) {
                d5gVar2.c++;
            }
            String strSubstring = d5gVar2.b.substring(i3, d5gVar2.c);
            tb20.I(strSubstring);
            d5gVar2.h();
            if (d5gVar2.i()) {
                if (strSubstring.startsWith("^")) {
                    arrayList.add(new bwa(strSubstring.substring(1), (byte) 1));
                    return;
                } else {
                    arrayList.add(new bwa(objArr6 == true ? 1 : 0, strSubstring, objArr5 == true ? 1 : 0));
                    return;
                }
            }
            if (d5gVar2.j("=")) {
                arrayList.add(new cwa(strSubstring, d5gVar2.n(), true, (byte) 0));
                return;
            }
            if (d5gVar2.j("!=")) {
                arrayList.add(new cwa(strSubstring, d5gVar2.n(), true, (byte) 3));
                return;
            }
            if (d5gVar2.j("^=")) {
                arrayList.add(new cwa(strSubstring, d5gVar2.n(), false, (byte) 4));
                return;
            }
            if (d5gVar2.j("$=")) {
                arrayList.add(new cwa(strSubstring, d5gVar2.n(), false, (byte) 2));
                return;
            }
            if (d5gVar2.j("*=")) {
                arrayList.add(new cwa(strSubstring, d5gVar2.n(), true, (byte) 1));
                return;
            }
            if (!d5gVar2.j("~=")) {
                throw new Selector$SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", str, d5gVar2.n());
            }
            Pattern patternCompile = Pattern.compile(d5gVar2.n());
            dwa dwaVar = new dwa();
            dwaVar.a = syi.N(strSubstring);
            dwaVar.b = patternCompile;
            arrayList.add(dwaVar);
            return;
        }
        if (d5gVar.j("*")) {
            arrayList.add(new awa(objArr4 == true ? 1 : 0));
            return;
        }
        if (d5gVar.j(":lt(")) {
            arrayList.add(new ewa(b(), (byte) 2));
            return;
        }
        if (d5gVar.j(":gt(")) {
            arrayList.add(new ewa(b(), (byte) 1));
            return;
        }
        if (d5gVar.j(":eq(")) {
            arrayList.add(new ewa(b(), (byte) 0));
            return;
        }
        if (d5gVar.k(":has(")) {
            d5gVar.f(":has");
            String strB = d5gVar.b(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR);
            tb20.J(strB, ":has(selector) sub-select must not be empty");
            arrayList.add(new xdx(j(strB)));
            return;
        }
        if (d5gVar.k(":contains(")) {
            c(false);
            return;
        }
        if (d5gVar.k(":containsOwn(")) {
            c(true);
            return;
        }
        if (d5gVar.k(":containsWholeText(")) {
            d(false);
            return;
        }
        if (d5gVar.k(":containsWholeOwnText(")) {
            d(true);
            return;
        }
        if (d5gVar.k(":containsData(")) {
            d5gVar.f(":containsData");
            String strO = d5g.o(d5gVar.b(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR));
            tb20.J(strO, ":containsData(text) query must not be empty");
            arrayList.add(new bwa(strO, (byte) 3));
            return;
        }
        if (d5gVar.k(":matches(")) {
            g(false);
            return;
        }
        if (d5gVar.k(":matchesOwn(")) {
            g(true);
            return;
        }
        if (d5gVar.k(":matchesWholeText(")) {
            h(false);
            return;
        }
        if (d5gVar.k(":matchesWholeOwnText(")) {
            h(true);
            return;
        }
        if (d5gVar.k(":not(")) {
            d5gVar.f(":not");
            String strB2 = d5gVar.b(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR);
            tb20.J(strB2, ":not(selector) subselect must not be empty");
            jwa jwaVarJ = j(strB2);
            ydx ydxVar = new ydx((byte) 2);
            ydxVar.a = jwaVarJ;
            arrayList.add(ydxVar);
            return;
        }
        if (d5gVar.j(":nth-child(")) {
            e(false, false);
            return;
        }
        if (d5gVar.j(":nth-last-child(")) {
            e(true, false);
            return;
        }
        if (d5gVar.j(":nth-of-type(")) {
            e(false, true);
            return;
        }
        if (d5gVar.j(":nth-last-of-type(")) {
            e(true, true);
            return;
        }
        if (d5gVar.j(":first-child")) {
            arrayList.add(new awa(b));
            return;
        }
        if (d5gVar.j(":last-child")) {
            arrayList.add(new awa(b5));
            return;
        }
        if (d5gVar.j(":first-of-type")) {
            arrayList.add(new fwa(0, 1, (byte) 3));
            return;
        }
        if (d5gVar.j(":last-of-type")) {
            arrayList.add(new gwa(0, 1, (byte) 2));
            return;
        }
        if (d5gVar.j(":only-child")) {
            arrayList.add(new awa(b4));
            return;
        }
        if (d5gVar.j(":only-of-type")) {
            arrayList.add(new awa((byte) 5));
            return;
        }
        if (d5gVar.j(":empty")) {
            arrayList.add(new awa(b2));
        } else if (d5gVar.j(":root")) {
            arrayList.add(new awa((byte) 6));
        } else {
            if (!d5gVar.j(":matchText")) {
                throw new Selector$SelectorParseException("Could not parse query '%s': unexpected token at '%s'", str, d5gVar.n());
            }
            arrayList.add(new awa((byte) 7));
        }
    }

    public final void g(boolean z) {
        String str = z ? ":matchesOwn" : ":matches";
        d5g d5gVar = this.a;
        d5gVar.f(str);
        String strB = d5gVar.b(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR);
        tb20.J(strB, str.concat("(regex) query must not be empty"));
        this.c.add(z ? new iwa(Pattern.compile(strB), (byte) 1) : new iwa(Pattern.compile(strB), (byte) 0));
    }

    public final void h(boolean z) {
        String str = z ? ":matchesWholeOwnText" : ":matchesWholeText";
        d5g d5gVar = this.a;
        d5gVar.f(str);
        String strB = d5gVar.b(CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR);
        tb20.J(strB, str.concat("(regex) query must not be empty"));
        this.c.add(z ? new iwa(Pattern.compile(strB), (byte) 2) : new iwa(Pattern.compile(strB), (byte) 3));
    }

    public final jwa i() {
        d5g d5gVar = this.a;
        d5gVar.h();
        String[] strArr = d;
        boolean zL = d5gVar.l(strArr);
        ArrayList arrayList = this.c;
        if (zL) {
            arrayList.add(new awa((byte) 8));
            a(d5gVar.e());
        } else {
            f();
        }
        while (!d5gVar.i()) {
            boolean zH = d5gVar.h();
            if (d5gVar.l(strArr)) {
                a(d5gVar.e());
            } else if (zH) {
                a(' ');
            } else {
                f();
            }
        }
        return arrayList.size() == 1 ? (jwa) arrayList.get(0) : new l15(arrayList);
    }

    public final String toString() {
        return this.b;
    }
}
