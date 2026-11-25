package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.ArrayList;
import java.util.HashMap;
import org.jsoup.helper.ValidationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class c2g {
    public hpk a;
    public vi4 b;
    public qxy c;
    public sk9 d;
    public ArrayList e;
    public String f;
    public x0 g;
    public qop h;
    public HashMap i;
    public c3g l;
    public c3g m;
    public boolean n;
    public d0a o;
    public lud p;
    public ArrayList q;
    public ArrayList r;
    public ArrayList s;
    public hxy t;
    public boolean u;
    public boolean v;
    public static final String[] x = {"applet", "caption", "html", "marquee", "object", "table", "td", "th"};
    public static final String[] y = {"ol", "ul"};
    public static final String[] z = {"button"};
    public static final String[] A = {"html", "table"};
    public static final String[] B = {"optgroup", "option"};
    public static final String[] C = {"dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc"};
    public static final String[] D = {"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};
    public static final String[] E = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "command", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", "style", "summary", "table", "tbody", "td", "textarea", "tfoot", "th", "thead", LinkHeader.Parameters.Title, "tr", "ul", "wbr", "xmp"};
    public final ixy j = new ixy();
    public final hxy k = new hxy();
    public final String[] w = {null};

    public static boolean z(ArrayList arrayList, d0a d0aVar) {
        int size = arrayList.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        while (i >= i2) {
            if (((d0a) arrayList.get(i)) == d0aVar) {
                return true;
            }
            i--;
        }
        return false;
    }

    public final void A() {
    }

    public final void B(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            d0a d0aVar = (d0a) this.e.get(size);
            this.e.remove(size);
            if (d0aVar.e.c.equals(str)) {
                return;
            }
        }
    }

    public final void C() {
        if (this.r.size() > 0) {
            ArrayList arrayList = this.r;
        }
    }

    public final boolean D(x0 x0Var) {
        this.g = x0Var;
        return this.l.c(x0Var, this);
    }

    public final boolean E(x0 x0Var, c3g c3gVar) {
        this.g = x0Var;
        return c3gVar.c(x0Var, this);
    }

    public final boolean F(String str) {
        x0 x0Var = this.g;
        hxy hxyVar = this.k;
        if (x0Var == hxyVar) {
            hxy hxyVar2 = new hxy();
            hxyVar2.b2(str);
            return D(hxyVar2);
        }
        hxyVar.x1();
        hxyVar.b2(str);
        return D(hxyVar);
    }

    public final void G(String str) {
        x0 x0Var = this.g;
        ixy ixyVar = this.j;
        if (x0Var == ixyVar) {
            ixy ixyVar2 = new ixy();
            ixyVar2.b2(str);
            D(ixyVar2);
        } else {
            ixyVar.x1();
            ixyVar.b2(str);
            D(ixyVar);
        }
    }

    public final void H(c3g c3gVar) {
        this.r.add(c3gVar);
    }

    public final void I() {
        if (this.e.size() > 256) {
            return;
        }
        boolean z2 = true;
        d0a d0aVar = this.q.size() > 0 ? (d0a) u.f(1, this.q) : null;
        if (d0aVar == null || z(this.e, d0aVar)) {
            return;
        }
        int size = this.q.size();
        int i = size - 12;
        if (i < 0) {
            i = 0;
        }
        int i2 = size - 1;
        int i3 = i2;
        while (i3 != i) {
            i3--;
            d0aVar = (d0a) this.q.get(i3);
            if (d0aVar == null || z(this.e, d0aVar)) {
                z2 = false;
                break;
            }
        }
        while (true) {
            if (!z2) {
                i3++;
                d0aVar = (d0a) this.q.get(i3);
            }
            tb20.K(d0aVar);
            d0a d0aVar2 = new d0a(M(d0aVar.e.c, this.h), null, d0aVar.d().clone());
            x(d0aVar2);
            this.e.add(d0aVar2);
            this.q.set(i3, d0aVar2);
            if (i3 == i2) {
                return;
            } else {
                z2 = false;
            }
        }
    }

    public final void J(d0a d0aVar) {
        for (int size = this.q.size() - 1; size >= 0; size--) {
            if (((d0a) this.q.get(size)) == d0aVar) {
                this.q.remove(size);
                return;
            }
        }
    }

    public final void K(d0a d0aVar) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (((d0a) this.e.get(size)) == d0aVar) {
                this.e.remove(size);
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x0153  */
    /* JADX WARN: Code duplicated, block: B:105:0x015c  */
    /* JADX WARN: Code duplicated, block: B:107:0x015f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0162  */
    /* JADX WARN: Code duplicated, block: B:113:0x0172 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x0173 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:89:0x0119  */
    /* JADX WARN: Code duplicated, block: B:91:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x013d A[LOOP:0: B:10:0x0020->B:99:0x013d, LOOP_END] */
    public final boolean L() {
        c3g c3gVar;
        c3g c3gVar2;
        int size = this.e.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        c3g c3gVar3 = this.l;
        if (this.e.size() == 0) {
            this.l = c3g.InBody;
        }
        boolean z2 = false;
        while (i >= i2) {
            d0a d0aVar = (d0a) this.e.get(i);
            if (i == i2) {
                z2 = true;
            }
            String str = d0aVar != null ? d0aVar.e.c : "";
            str.getClass();
            byte b = -1;
            switch (str) {
                case "frameset":
                    b = 0;
                case "template":
                    b = 1;
                case "select":
                    b = 2;
                case "colgroup":
                    b = 3;
                case "td":
                    b = 4;
                case "th":
                    b = 5;
                case "tr":
                    b = 6;
                case "body":
                    b = 7;
                case "head":
                    b = 8;
                case "html":
                    b = 9;
                case "table":
                    b = 10;
                case "tbody":
                    b = 11;
                case "tfoot":
                    b = 12;
                case "thead":
                    b = HttpConstants.CR;
                case "caption":
                    b = 14;
                default:
                    switch (b) {
                        case 0:
                            this.l = c3g.InFrameset;
                            break;
                        case 1:
                            if (this.r.size() > 0) {
                                c3gVar = (c3g) u.f(1, this.r);
                            } else {
                                c3gVar = null;
                            }
                            if (c3gVar != null) {
                                throw new ValidationException("Bug: no template insertion mode on stack!");
                            }
                            this.l = c3gVar;
                            break;
                            break;
                        case 2:
                            this.l = c3g.InSelect;
                            break;
                        case 3:
                            this.l = c3g.InColumnGroup;
                            break;
                        case 4:
                        case 5:
                            if (z2) {
                                this.l = c3g.InCell;
                            } else if (z2) {
                                i--;
                            } else {
                                this.l = c3g.InBody;
                            }
                            break;
                        case 6:
                            this.l = c3g.InRow;
                            break;
                        case 7:
                            this.l = c3g.InBody;
                            break;
                        case 8:
                            if (z2) {
                                this.l = c3g.InHead;
                            } else if (z2) {
                                i--;
                            } else {
                                this.l = c3g.InBody;
                            }
                            break;
                        case 9:
                            if (this.o == null) {
                                c3gVar2 = c3g.BeforeHead;
                            } else {
                                c3gVar2 = c3g.AfterHead;
                            }
                            this.l = c3gVar2;
                            break;
                        case 10:
                            this.l = c3g.InTable;
                            break;
                        case 11:
                        case 12:
                        case 13:
                            this.l = c3g.InTableBody;
                            break;
                        case 14:
                            this.l = c3g.InCaption;
                            break;
                        default:
                            if (z2) {
                                i--;
                            } else {
                                this.l = c3g.InBody;
                            }
                            break;
                    }
            }
            if (this.l != c3gVar3) {
                return true;
            }
            return false;
        }
        if (this.l != c3gVar3) {
            return true;
        }
        return false;
    }

    public final c6y M(String str, qop qopVar) {
        c6y c6yVarClone;
        c6y c6yVar = (c6y) this.i.get(str);
        if (c6yVar != null) {
            return c6yVar;
        }
        HashMap map = c6y.k;
        tb20.K(str);
        HashMap map2 = c6y.k;
        c6y c6yVar2 = (c6y) map2.get(str);
        if (c6yVar2 == null) {
            qopVar.getClass();
            boolean z2 = qopVar.b;
            String strTrim = str.trim();
            if (!z2) {
                strTrim = syi.K(strTrim);
            }
            tb20.I(strTrim);
            String strK = syi.K(strTrim);
            c6y c6yVar3 = (c6y) map2.get(strK);
            if (c6yVar3 == null) {
                c6yVarClone = new c6y(strTrim);
                c6yVarClone.d = false;
            } else if (!z2 || strTrim.equals(strK)) {
                c6yVar2 = c6yVar3;
            } else {
                c6yVarClone = c6yVar3.clone();
                c6yVarClone.b = strTrim;
            }
            c6yVar2 = c6yVarClone;
        }
        this.i.put(str, c6yVar2);
        return c6yVar2;
    }

    public final d0a a(d0a d0aVar) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (((d0a) this.e.get(size)) == d0aVar) {
                return (d0a) this.e.get(size - 1);
            }
        }
        return null;
    }

    public final void b(d0a d0aVar) {
        int size = this.q.size();
        int i = size - 13;
        int i2 = 0;
        if (i < 0) {
            i = 0;
        }
        for (int i3 = size - 1; i3 >= i; i3--) {
            d0a d0aVar2 = (d0a) this.q.get(i3);
            if (d0aVar2 == null) {
                return;
            }
            if (d0aVar.e.c.equals(d0aVar2.e.c) && d0aVar.d().equals(d0aVar2.d())) {
                i2++;
            }
            if (i2 == 3) {
                this.q.remove(i3);
                return;
            }
        }
    }

    public final void c() {
        while (!this.q.isEmpty()) {
            int size = this.q.size();
            if ((size > 0 ? (d0a) this.q.remove(size - 1) : null) == null) {
                return;
            }
        }
    }

    public final void d(String... strArr) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            d0a d0aVar = (d0a) this.e.get(size);
            String str = d0aVar.e.c;
            String[] strArr2 = hdx.a;
            for (String str2 : strArr) {
                if (str2.equals(str)) {
                    return;
                }
            }
            if (d0aVar.e.c.equals("html")) {
                return;
            }
            this.e.remove(size);
        }
    }

    public final void e() {
        d("table", "template");
    }

    public final d0a f() {
        int size = this.e.size();
        return size > 0 ? (d0a) this.e.get(size - 1) : this.d;
    }

    public final boolean g(String str) {
        d0a d0aVarF;
        return (this.e.size() == 0 || (d0aVarF = f()) == null || !d0aVarF.e.c.equals(str)) ? false : true;
    }

    public final void h(c3g c3gVar) {
        if (((g0a) this.a.c).d()) {
            ((g0a) this.a.c).add(new ssg(this.b, "Unexpected %s token [%s] when in state [%s]", new Object[]{this.g.getClass().getSimpleName(), this.g, c3gVar}));
        }
    }

    public final void i(String str) {
        while (hdx.c(f().e.c, C)) {
            if (str != null && g(str)) {
                return;
            } else {
                A();
            }
        }
    }

    public final void j(boolean z2) {
        String[] strArr = z2 ? D : C;
        while (hdx.c(f().e.c, strArr)) {
            A();
        }
    }

    public final d0a k(String str) {
        for (int size = this.q.size() - 1; size >= 0; size--) {
            d0a d0aVar = (d0a) this.q.get(size);
            if (d0aVar == null) {
                return null;
            }
            if (d0aVar.e.c.equals(str)) {
                return d0aVar;
            }
        }
        return null;
    }

    public final d0a l(String str) {
        int size = this.e.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        while (i >= i2) {
            d0a d0aVar = (d0a) this.e.get(i);
            if (d0aVar.e.c.equals(str)) {
                return d0aVar;
            }
            i--;
        }
        return null;
    }

    public final boolean m(String str) {
        String[] strArr = this.w;
        strArr[0] = str;
        return p(strArr, x, z);
    }

    public final boolean n(String str) {
        String[] strArr = this.w;
        strArr[0] = str;
        return p(strArr, x, null);
    }

    public final boolean o(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            String str2 = ((d0a) this.e.get(size)).e.c;
            if (str2.equals(str)) {
                return true;
            }
            if (!hdx.c(str2, B)) {
                return false;
            }
        }
        throw new ValidationException("Should not be reachable");
    }

    public final boolean p(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.e.size();
        int i = size - 1;
        int i2 = i > 100 ? size - 101 : 0;
        while (i >= i2) {
            String str = ((d0a) this.e.get(i)).e.c;
            if (!hdx.c(str, strArr)) {
                if (hdx.c(str, strArr2) || (strArr3 != null && hdx.c(str, strArr3))) {
                    break;
                }
                i--;
            } else {
                return true;
            }
        }
        return false;
    }

    public final boolean q(String str) {
        String[] strArr = this.w;
        strArr[0] = str;
        return p(strArr, A, null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final d0a r(ixy ixyVar) {
        ob2 ob2Var;
        int i;
        String str;
        if (ixyVar.Z1() && (i = (ob2Var = ixyVar.n).b) != 0) {
            qop qopVar = this.h;
            int i2 = 0;
            if (i != 0) {
                boolean z2 = qopVar.c;
                int i3 = 0;
                while (i2 < ob2Var.c.length) {
                    int i4 = i2 + 1;
                    int i5 = i4;
                    while (true) {
                        String[] strArr = ob2Var.c;
                        if (i5 >= strArr.length || (str = strArr[i5]) == null) {
                            break;
                        }
                        if (z2 && strArr[i2].equals(str)) {
                            i3++;
                            ob2Var.x(i5);
                            i5--;
                        } else if (!z2) {
                            String[] strArr2 = ob2Var.c;
                            if (strArr2[i2].equalsIgnoreCase(strArr2[i5])) {
                                i3++;
                                ob2Var.x(i5);
                                i5--;
                            }
                        }
                        i5++;
                    }
                    i2 = i4;
                }
                i2 = i3;
            }
            if (i2 > 0) {
                Object[] objArr = {ixyVar.e};
                g0a g0aVar = (g0a) this.a.c;
                if (g0aVar.d()) {
                    g0aVar.add(new ssg(this.b, "Dropped duplicate attribute(s) in tag [%s]", objArr));
                }
            }
        }
        if (!ixyVar.m) {
            c6y c6yVarM = M(ixyVar.a2(), this.h);
            qop qopVar2 = this.h;
            ob2 ob2Var2 = ixyVar.n;
            qopVar2.a(ob2Var2);
            d0a d0aVar = new d0a(c6yVarM, null, ob2Var2);
            x(d0aVar);
            this.e.add(d0aVar);
            return d0aVar;
        }
        d0a d0aVarU = u(ixyVar);
        this.e.add(d0aVarU);
        this.c.p(g0z.Data);
        qxy qxyVar = this.c;
        hxy hxyVar = this.t;
        hxyVar.x1();
        hxyVar.b2(d0aVarU.e.b);
        qxyVar.g(hxyVar);
        return d0aVarU;
    }

    public final void s(dxy dxyVar) {
        k2i d88Var;
        d0a d0aVarF = f();
        String str = d0aVarF.e.c;
        String str2 = dxyVar.d;
        if (dxyVar instanceof cxy) {
            d88Var = new is3(str2);
        } else if (str.equals("script") || str.equals("style")) {
            d88Var = new d88();
            d88Var.e = str2;
        } else {
            d88Var = new ony(str2);
        }
        d0aVarF.x(d88Var);
    }

    public final void t(exy exyVar) {
        String string = exyVar.e;
        if (string == null) {
            string = exyVar.d.toString();
        }
        s15 s15Var = new s15();
        s15Var.e = string;
        x(s15Var);
    }

    public final String toString() {
        return "TreeBuilder{currentToken=" + this.g + ", state=" + this.l + ", currentElement=" + f() + CoreConstants.CURLY_RIGHT;
    }

    public final d0a u(ixy ixyVar) {
        c6y c6yVarM = M(ixyVar.a2(), this.h);
        qop qopVar = this.h;
        ob2 ob2Var = ixyVar.n;
        qopVar.a(ob2Var);
        d0a d0aVar = new d0a(c6yVarM, null, ob2Var);
        x(d0aVar);
        if (ixyVar.m) {
            if (!c6y.k.containsKey(c6yVarM.b)) {
                c6yVarM.g = true;
            } else if (!c6yVarM.f) {
                qxy qxyVar = this.c;
                Object[] objArr = {c6yVarM.c};
                g0a g0aVar = qxyVar.b;
                if (g0aVar.d()) {
                    g0aVar.add(new ssg(qxyVar.a, "Tag [%s] cannot be self closing; not a void tag", objArr));
                    return d0aVar;
                }
            }
        }
        return d0aVar;
    }

    public final void v(ixy ixyVar, boolean z2, boolean z3) {
        c6y c6yVarM = M(ixyVar.a2(), this.h);
        qop qopVar = this.h;
        ob2 ob2Var = ixyVar.n;
        qopVar.a(ob2Var);
        lud ludVar = new lud(c6yVarM, ob2Var);
        if (!z3 || !y("template")) {
            this.p = ludVar;
        }
        x(ludVar);
        if (z2) {
            this.e.add(ludVar);
        }
    }

    public final void w(m4n m4nVar) {
        d0a d0aVarA;
        d0a d0aVarL = l("table");
        boolean z2 = false;
        if (d0aVarL != null) {
            d0aVarA = (d0a) d0aVarL.b;
            if (d0aVarA != null) {
                z2 = true;
            } else {
                d0aVarA = a(d0aVarL);
            }
        } else {
            d0aVarA = (d0a) this.e.get(0);
        }
        if (!z2) {
            d0aVarA.x(m4nVar);
            return;
        }
        tb20.K(d0aVarL);
        tb20.K(d0aVarL.b);
        d0aVarL.b.b(d0aVarL.c, m4nVar);
    }

    public final void x(m4n m4nVar) {
        lud ludVar;
        if (this.e.isEmpty()) {
            this.d.x(m4nVar);
        } else if (this.v && hdx.c(f().e.c, p9q.F)) {
            w(m4nVar);
        } else {
            f().x(m4nVar);
        }
        if (m4nVar instanceof d0a) {
            d0a d0aVar = (d0a) m4nVar;
            if (!d0aVar.e.i || (ludVar = this.p) == null) {
                return;
            }
            ludVar.k.add(d0aVar);
        }
    }

    public final boolean y(String str) {
        return l(str) != null;
    }
}
