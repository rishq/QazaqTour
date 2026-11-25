package defpackage;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jsoup.helper.ValidationException;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class c3g {
    public static final c3g AfterAfterBody;
    public static final c3g AfterAfterFrameset;
    public static final c3g AfterBody;
    public static final c3g AfterFrameset;
    public static final c3g AfterHead;
    public static final c3g BeforeHead;
    public static final c3g BeforeHtml;
    public static final c3g ForeignContent;
    public static final c3g InBody;
    public static final c3g InCaption;
    public static final c3g InCell;
    public static final c3g InColumnGroup;
    public static final c3g InFrameset;
    public static final c3g InHead;
    public static final c3g InHeadNoscript;
    public static final c3g InRow;
    public static final c3g InSelect;
    public static final c3g InSelectInTable;
    public static final c3g InTable;
    public static final c3g InTableBody;
    public static final c3g InTableText;
    public static final c3g InTemplate;
    public static final c3g Initial;
    public static final c3g Text;
    public static final String b;
    public static final /* synthetic */ c3g[] c;

    static {
        c3g c3gVar = new c3g() { // from class: n2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (c3g.b(x0Var)) {
                    return true;
                }
                if (x0Var.r1()) {
                    c2gVar.t((exy) x0Var);
                    return true;
                }
                if (!x0Var.s1()) {
                    c2gVar.l = c3g.BeforeHtml;
                    return c2gVar.D(x0Var);
                }
                fxy fxyVar = (fxy) x0Var;
                qop qopVar = c2gVar.h;
                String string = fxyVar.d.toString();
                qopVar.getClass();
                String strTrim = string.trim();
                if (!qopVar.b) {
                    strTrim = syi.K(strTrim);
                }
                String string2 = fxyVar.f.toString();
                String string3 = fxyVar.g.toString();
                wk9 wk9Var = new wk9();
                tb20.K(strTrim);
                wk9Var.x("name", strTrim);
                wk9Var.x("publicId", string2);
                wk9Var.x("systemId", string3);
                if (wk9Var.A("publicId")) {
                    wk9Var.x("pubSysKey", "PUBLIC");
                } else if (wk9Var.A("systemId")) {
                    wk9Var.x("pubSysKey", "SYSTEM");
                }
                String str = fxyVar.e;
                if (str != null) {
                    wk9Var.x("pubSysKey", str);
                }
                c2gVar.d.x(wk9Var);
                if (fxyVar.h) {
                    c2gVar.d.m = rk9.quirks;
                }
                c2gVar.l = c3g.BeforeHtml;
                return true;
            }
        };
        Initial = c3gVar;
        c3g c3gVar2 = new c3g() { // from class: u2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (x0Var.s1()) {
                    c2gVar.h(this);
                    return false;
                }
                if (x0Var.r1()) {
                    c2gVar.t((exy) x0Var);
                    return true;
                }
                if (c3g.b(x0Var)) {
                    c2gVar.s((dxy) x0Var);
                    return true;
                }
                if (x0Var.v1()) {
                    ixy ixyVar = (ixy) x0Var;
                    if (ixyVar.e.equals("html")) {
                        c2gVar.r(ixyVar);
                        c2gVar.l = c3g.BeforeHead;
                        return true;
                    }
                }
                if (x0Var.u1() && hdx.c(((hxy) x0Var).e, p9q.j)) {
                    d0a d0aVar = new d0a(c2gVar.M("html", c2gVar.h), null, null);
                    c2gVar.x(d0aVar);
                    c2gVar.e.add(d0aVar);
                    c2gVar.l = c3g.BeforeHead;
                    return c2gVar.D(x0Var);
                }
                if (x0Var.u1()) {
                    c2gVar.h(this);
                    return false;
                }
                d0a d0aVar2 = new d0a(c2gVar.M("html", c2gVar.h), null, null);
                c2gVar.x(d0aVar2);
                c2gVar.e.add(d0aVar2);
                c2gVar.l = c3g.BeforeHead;
                return c2gVar.D(x0Var);
            }
        };
        BeforeHtml = c3gVar2;
        c3g c3gVar3 = new c3g() { // from class: v2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (c3g.b(x0Var)) {
                    c2gVar.s((dxy) x0Var);
                    return true;
                }
                if (x0Var.r1()) {
                    c2gVar.t((exy) x0Var);
                    return true;
                }
                if (x0Var.s1()) {
                    c2gVar.h(this);
                    return false;
                }
                if (x0Var.v1() && ((ixy) x0Var).e.equals("html")) {
                    return c3g.InBody.c(x0Var, c2gVar);
                }
                if (x0Var.v1()) {
                    ixy ixyVar = (ixy) x0Var;
                    if (ixyVar.e.equals("head")) {
                        c2gVar.o = c2gVar.r(ixyVar);
                        c2gVar.l = c3g.InHead;
                        return true;
                    }
                }
                if (x0Var.u1() && hdx.c(((hxy) x0Var).e, p9q.j)) {
                    c2gVar.G("head");
                    return c2gVar.D(x0Var);
                }
                if (x0Var.u1()) {
                    c2gVar.h(this);
                    return false;
                }
                c2gVar.G("head");
                return c2gVar.D(x0Var);
            }
        };
        BeforeHead = c3gVar3;
        c3g c3gVar4 = new c3g() { // from class: w2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (c3g.b(x0Var)) {
                    c2gVar.s((dxy) x0Var);
                    return true;
                }
                int i = t2g.a[((kxy) x0Var.c).ordinal()];
                if (i == 1) {
                    c2gVar.t((exy) x0Var);
                    return true;
                }
                if (i == 2) {
                    c2gVar.h(this);
                    return false;
                }
                if (i != 3) {
                    if (i != 4) {
                        c2gVar.F("head");
                        return c2gVar.D(x0Var);
                    }
                    String str = ((hxy) x0Var).e;
                    if (str.equals("head")) {
                        c2gVar.A();
                        c2gVar.l = c3g.AfterHead;
                        return true;
                    }
                    if (hdx.c(str, p9q.h)) {
                        c2gVar.F("head");
                        return c2gVar.D(x0Var);
                    }
                    if (!str.equals("template")) {
                        c2gVar.h(this);
                        return false;
                    }
                    if (!c2gVar.y(str)) {
                        c2gVar.h(this);
                        return true;
                    }
                    c2gVar.j(true);
                    if (!str.equals(c2gVar.f().e.c)) {
                        c2gVar.h(this);
                    }
                    c2gVar.B(str);
                    c2gVar.c();
                    c2gVar.C();
                    c2gVar.L();
                    return true;
                }
                ixy ixyVar = (ixy) x0Var;
                String str2 = ixyVar.e;
                if (str2.equals("html")) {
                    return c3g.InBody.c(x0Var, c2gVar);
                }
                if (hdx.c(str2, p9q.f)) {
                    d0a d0aVarU = c2gVar.u(ixyVar);
                    if (str2.equals("base") && d0aVarU.k("href") && !c2gVar.n) {
                        String strA = d0aVarU.a("href");
                        if (strA.length() != 0) {
                            c2gVar.f = strA;
                            c2gVar.n = true;
                            sk9 sk9Var = c2gVar.d;
                            sk9Var.getClass();
                            sk9Var.D(strA);
                        }
                    }
                    return true;
                }
                if (str2.equals("meta")) {
                    c2gVar.u(ixyVar);
                    return true;
                }
                if (str2.equals(LinkHeader.Parameters.Title)) {
                    c2gVar.c.p(g0z.Rcdata);
                    c2gVar.m = c2gVar.l;
                    c2gVar.l = c3g.Text;
                    c2gVar.r(ixyVar);
                    return true;
                }
                if (hdx.c(str2, p9q.g)) {
                    c3g.a(ixyVar, c2gVar);
                    return true;
                }
                if (str2.equals("noscript")) {
                    c2gVar.r(ixyVar);
                    c2gVar.l = c3g.InHeadNoscript;
                    return true;
                }
                if (str2.equals("script")) {
                    c2gVar.c.p(g0z.ScriptData);
                    c2gVar.m = c2gVar.l;
                    c2gVar.l = c3g.Text;
                    c2gVar.r(ixyVar);
                    return true;
                }
                if (str2.equals("head")) {
                    c2gVar.h(this);
                    return false;
                }
                if (!str2.equals("template")) {
                    c2gVar.F("head");
                    return c2gVar.D(x0Var);
                }
                c2gVar.r(ixyVar);
                c2gVar.q.add(null);
                c2gVar.u = false;
                c3g c3gVar5 = c3g.InTemplate;
                c2gVar.l = c3gVar5;
                c2gVar.H(c3gVar5);
                return true;
            }
        };
        InHead = c3gVar4;
        c3g c3gVar5 = new c3g() { // from class: x2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (x0Var.s1()) {
                    c2gVar.h(this);
                    return true;
                }
                if (x0Var.v1() && ((ixy) x0Var).e.equals("html")) {
                    c3g c3gVar6 = c3g.InBody;
                    c2gVar.g = x0Var;
                    return c3gVar6.c(x0Var, c2gVar);
                }
                if (x0Var.u1() && ((hxy) x0Var).e.equals("noscript")) {
                    c2gVar.A();
                    c2gVar.l = c3g.InHead;
                    return true;
                }
                if (c3g.b(x0Var) || x0Var.r1() || (x0Var.v1() && hdx.c(((ixy) x0Var).e, p9q.k))) {
                    c3g c3gVar7 = c3g.InHead;
                    c2gVar.g = x0Var;
                    return c3gVar7.c(x0Var, c2gVar);
                }
                if (x0Var.u1() && ((hxy) x0Var).e.equals("br")) {
                    c2gVar.h(this);
                    dxy dxyVar = new dxy();
                    dxyVar.d = x0Var.toString();
                    c2gVar.s(dxyVar);
                    return true;
                }
                if ((x0Var.v1() && hdx.c(((ixy) x0Var).e, p9q.N)) || x0Var.u1()) {
                    c2gVar.h(this);
                    return false;
                }
                c2gVar.h(this);
                dxy dxyVar2 = new dxy();
                dxyVar2.d = x0Var.toString();
                c2gVar.s(dxyVar2);
                return true;
            }
        };
        InHeadNoscript = c3gVar5;
        c3g c3gVar6 = new c3g() { // from class: y2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (c3g.b(x0Var)) {
                    c2gVar.s((dxy) x0Var);
                } else if (x0Var.r1()) {
                    c2gVar.t((exy) x0Var);
                } else if (x0Var.s1()) {
                    c2gVar.h(this);
                } else if (x0Var.v1()) {
                    ixy ixyVar = (ixy) x0Var;
                    String str = ixyVar.e;
                    if (str.equals("html")) {
                        c3g c3gVar7 = c3g.InBody;
                        c2gVar.g = x0Var;
                        return c3gVar7.c(x0Var, c2gVar);
                    }
                    if (str.equals("body")) {
                        c2gVar.r(ixyVar);
                        c2gVar.u = false;
                        c2gVar.l = c3g.InBody;
                    } else if (str.equals("frameset")) {
                        c2gVar.r(ixyVar);
                        c2gVar.l = c3g.InFrameset;
                    } else if (hdx.c(str, p9q.l)) {
                        c2gVar.h(this);
                        d0a d0aVar = c2gVar.o;
                        c2gVar.e.add(d0aVar);
                        c2gVar.E(x0Var, c3g.InHead);
                        c2gVar.K(d0aVar);
                    } else {
                        if (str.equals("head")) {
                            c2gVar.h(this);
                            return false;
                        }
                        c2gVar.G("body");
                        c2gVar.u = true;
                        c2gVar.D(x0Var);
                    }
                } else if (x0Var.u1()) {
                    String str2 = ((hxy) x0Var).e;
                    if (hdx.c(str2, p9q.i)) {
                        c2gVar.G("body");
                        c2gVar.u = true;
                        c2gVar.D(x0Var);
                    } else {
                        if (!str2.equals("template")) {
                            c2gVar.h(this);
                            return false;
                        }
                        c2gVar.E(x0Var, c3g.InHead);
                    }
                } else {
                    c2gVar.G("body");
                    c2gVar.u = true;
                    c2gVar.D(x0Var);
                }
                return true;
            }
        };
        AfterHead = c3gVar6;
        c3g c3gVar7 = new c3g() { // from class: z2g
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:171:0x0288  */
            /* JADX WARN: Code duplicated, block: B:173:0x0296  */
            /* JADX WARN: Code duplicated, block: B:175:0x029a  */
            /* JADX WARN: Code duplicated, block: B:177:0x02a1  */
            /* JADX WARN: Code duplicated, block: B:179:0x02a5  */
            /* JADX WARN: Code duplicated, block: B:184:0x02c3  */
            /* JADX WARN: Code duplicated, block: B:186:0x02cd  */
            /* JADX WARN: Code duplicated, block: B:187:0x02d0  */
            /* JADX WARN: Code duplicated, block: B:196:0x02e7  */
            /* JADX WARN: Code duplicated, block: B:202:0x0310  */
            /* JADX WARN: Code duplicated, block: B:203:0x0313  */
            /* JADX WARN: Code duplicated, block: B:205:0x0329  */
            /* JADX WARN: Code duplicated, block: B:207:0x0331  */
            /* JADX WARN: Code duplicated, block: B:208:0x0334  */
            /* JADX WARN: Code duplicated, block: B:210:0x0337  */
            /* JADX WARN: Code duplicated, block: B:216:0x0368  */
            /* JADX WARN: Code duplicated, block: B:217:0x036b  */
            /* JADX WARN: Code duplicated, block: B:23:0x008c  */
            /* JADX WARN: Code duplicated, block: B:331:0x0524  */
            /* JADX WARN: Code duplicated, block: B:746:0x0ba4  */
            /* JADX WARN: Code duplicated, block: B:778:0x0c2b  */
            /* JADX WARN: Code duplicated, block: B:857:0x0386 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:858:0x037e A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:878:0x030a A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:879:0x02fe A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:880:0x02fa A[SYNTHETIC] */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                byte b2;
                String[] strArr;
                d0a d0aVarL;
                lud ludVar;
                ob2 ob2Var;
                byte b3;
                d0a d0aVar;
                String str;
                ArrayList arrayList;
                d0a d0aVar2;
                ob2 ob2VarD;
                ob2 ob2VarD2;
                int i;
                List listUnmodifiableList;
                int size;
                boolean z;
                int iLastIndexOf;
                boolean z2;
                boolean z3;
                int i2;
                ja2 ja2Var;
                boolean zC;
                m4n m4nVar;
                String[] strArr2 = p9q.n;
                String[] strArr3 = p9q.q;
                int i3 = t2g.a[((kxy) x0Var.c).ordinal()];
                String[] strArr4 = c2g.E;
                switch (i3) {
                    case 1:
                        c2gVar.t((exy) x0Var);
                        return true;
                    case 2:
                        c2gVar.h(this);
                        return false;
                    case 3:
                        String[] strArr5 = strArr4;
                        String[] strArr6 = p9q.o;
                        ixy ixyVar = (ixy) x0Var;
                        String str2 = ixyVar.e;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -1644953643:
                                if (str2.equals("frameset")) {
                                    b2 = 0;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -1377687758:
                                if (str2.equals("button")) {
                                    b2 = 1;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -1191214428:
                                if (str2.equals("iframe")) {
                                    b2 = 2;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -1134665583:
                                if (str2.equals("keygen")) {
                                    b2 = 3;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -1010136971:
                                if (str2.equals("option")) {
                                    b2 = 4;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -1003243718:
                                if (str2.equals("textarea")) {
                                    b2 = 5;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -906021636:
                                if (str2.equals("select")) {
                                    b2 = 6;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -891985998:
                                if (str2.equals("strike")) {
                                    b2 = 7;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -891980137:
                                if (str2.equals("strong")) {
                                    b2 = 8;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -80773204:
                                if (str2.equals("optgroup")) {
                                    b2 = 9;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 97:
                                if (str2.equals("a")) {
                                    b2 = 10;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 98:
                                if (str2.equals("b")) {
                                    b2 = 11;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 105:
                                if (str2.equals(IntegerTokenConverter.CONVERTER_KEY)) {
                                    b2 = 12;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 115:
                                if (str2.equals("s")) {
                                    b2 = HttpConstants.CR;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 117:
                                if (str2.equals("u")) {
                                    b2 = 14;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3152:
                                if (str2.equals("br")) {
                                    b2 = 15;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3200:
                                if (str2.equals("dd")) {
                                    b2 = 16;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3216:
                                if (str2.equals("dt")) {
                                    b2 = 17;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3240:
                                if (str2.equals("em")) {
                                    b2 = 18;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3273:
                                if (str2.equals("h1")) {
                                    b2 = 19;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3274:
                                if (str2.equals(ApplicationProtocolNames.HTTP_2)) {
                                    b2 = 20;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3275:
                                if (str2.equals("h3")) {
                                    b2 = 21;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3276:
                                if (str2.equals("h4")) {
                                    b2 = 22;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3277:
                                if (str2.equals("h5")) {
                                    b2 = 23;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3278:
                                if (str2.equals("h6")) {
                                    b2 = 24;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3338:
                                if (str2.equals("hr")) {
                                    b2 = 25;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3453:
                                if (str2.equals("li")) {
                                    b2 = 26;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3646:
                                if (str2.equals("rp")) {
                                    b2 = 27;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3650:
                                if (str2.equals("rt")) {
                                    b2 = 28;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3712:
                                if (str2.equals("tt")) {
                                    b2 = 29;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 97536:
                                if (str2.equals("big")) {
                                    b2 = 30;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 104387:
                                if (str2.equals("img")) {
                                    b2 = 31;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 111267:
                                if (str2.equals("pre")) {
                                    b2 = HttpConstants.SP;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 114276:
                                if (str2.equals("svg")) {
                                    b2 = 33;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 117511:
                                if (str2.equals("wbr")) {
                                    b2 = HttpConstants.DOUBLE_QUOTE;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 118811:
                                if (str2.equals("xmp")) {
                                    b2 = 35;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3002509:
                                if (str2.equals("area")) {
                                    b2 = 36;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3029410:
                                if (str2.equals("body")) {
                                    b2 = 37;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3059181:
                                if (str2.equals("code")) {
                                    b2 = 38;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3148879:
                                if (str2.equals(ContentType.Font.TYPE)) {
                                    b2 = 39;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3148996:
                                if (str2.equals("form")) {
                                    b2 = 40;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3213227:
                                if (str2.equals("html")) {
                                    b2 = 41;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3344136:
                                if (str2.equals("math")) {
                                    b2 = 42;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3386833:
                                if (str2.equals("nobr")) {
                                    b2 = 43;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 3536714:
                                if (str2.equals("span")) {
                                    b2 = HttpConstants.COMMA;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 96620249:
                                if (str2.equals("embed")) {
                                    b2 = 45;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 100313435:
                                if (str2.equals(ContentType.Image.TYPE)) {
                                    b2 = 46;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 100358090:
                                if (str2.equals("input")) {
                                    b2 = 47;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 109548807:
                                if (str2.equals("small")) {
                                    b2 = 48;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 110115790:
                                if (str2.equals("table")) {
                                    b2 = 49;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 181975684:
                                if (str2.equals("listing")) {
                                    b2 = 50;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 1973234167:
                                if (str2.equals("plaintext")) {
                                    b2 = 51;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 2091304424:
                                if (str2.equals("isindex")) {
                                    b2 = 52;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 2115613112:
                                if (str2.equals("noembed")) {
                                    b2 = 53;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            default:
                                b2 = -1;
                                break;
                        }
                        switch (b2) {
                            case 0:
                                c2gVar.h(this);
                                ArrayList arrayList2 = c2gVar.e;
                                if (arrayList2.size() == 1) {
                                    return false;
                                }
                                if ((arrayList2.size() > 2 && !((d0a) arrayList2.get(1)).e.c.equals("body")) || !c2gVar.u) {
                                    return false;
                                }
                                d0a d0aVar3 = (d0a) arrayList2.get(1);
                                if (((d0a) d0aVar3.b) != null) {
                                    d0aVar3.u();
                                }
                                while (arrayList2.size() > 1) {
                                    arrayList2.remove(arrayList2.size() - 1);
                                }
                                c2gVar.r(ixyVar);
                                c2gVar.l = c3g.InFrameset;
                                return true;
                            case 1:
                                if (c2gVar.m("button")) {
                                    c2gVar.h(this);
                                    c2gVar.F("button");
                                    c2gVar.D(ixyVar);
                                    return true;
                                }
                                c2gVar.I();
                                c2gVar.r(ixyVar);
                                c2gVar.u = false;
                                return true;
                            case 2:
                                c2gVar.u = false;
                                c3g.a(ixyVar, c2gVar);
                                return true;
                            case 3:
                            case 15:
                            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                            case 45:
                                c2gVar.I();
                                c2gVar.u(ixyVar);
                                c2gVar.u = false;
                                return true;
                            case 4:
                            case 9:
                                if (c2gVar.g("option")) {
                                    c2gVar.F("option");
                                }
                                c2gVar.I();
                                c2gVar.r(ixyVar);
                                return true;
                            case 5:
                                c2gVar.r(ixyVar);
                                if (!ixyVar.m) {
                                    c2gVar.c.p(g0z.Rcdata);
                                    c2gVar.m = c2gVar.l;
                                    c2gVar.u = false;
                                    c2gVar.l = c3g.Text;
                                    return true;
                                }
                                return true;
                            case 6:
                                c2gVar.I();
                                c2gVar.r(ixyVar);
                                c2gVar.u = false;
                                if (!ixyVar.m) {
                                    c3g c3gVar8 = c2gVar.l;
                                    if (c3gVar8.equals(c3g.InTable) || c3gVar8.equals(c3g.InCaption) || c3gVar8.equals(c3g.InTableBody) || c3gVar8.equals(c3g.InRow) || c3gVar8.equals(c3g.InCell)) {
                                        c2gVar.l = c3g.InSelectInTable;
                                        return true;
                                    }
                                    c2gVar.l = c3g.InSelect;
                                    return true;
                                }
                                return true;
                            case 7:
                            case 8:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 18:
                            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                            case 30:
                            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                            case 48:
                                c2gVar.I();
                                d0a d0aVarR = c2gVar.r(ixyVar);
                                c2gVar.b(d0aVarR);
                                c2gVar.q.add(d0aVarR);
                                return true;
                            case 10:
                                if (c2gVar.k("a") != null) {
                                    c2gVar.h(this);
                                    c2gVar.F("a");
                                    d0a d0aVarL2 = c2gVar.l("a");
                                    if (d0aVarL2 != null) {
                                        c2gVar.J(d0aVarL2);
                                        c2gVar.K(d0aVarL2);
                                    }
                                }
                                c2gVar.I();
                                d0a d0aVarR2 = c2gVar.r(ixyVar);
                                c2gVar.b(d0aVarR2);
                                c2gVar.q.add(d0aVarR2);
                                return true;
                            case 16:
                            case 17:
                                c2gVar.u = false;
                                ArrayList arrayList3 = c2gVar.e;
                                int size2 = arrayList3.size();
                                int i4 = size2 - 1;
                                int i5 = i4 >= 24 ? size2 - 25 : 0;
                                while (i4 >= i5) {
                                    c6y c6yVar = ((d0a) arrayList3.get(i4)).e;
                                    String str3 = c6yVar.c;
                                    String str4 = c6yVar.c;
                                    if (hdx.c(str3, p9q.p)) {
                                        c2gVar.F(str4);
                                    } else if (!hdx.c(str4, strArr5) || hdx.c(str4, strArr6)) {
                                        i4--;
                                    }
                                    if (c2gVar.m("p")) {
                                        c2gVar.F("p");
                                    }
                                    c2gVar.r(ixyVar);
                                    return true;
                                }
                                if (c2gVar.m("p")) {
                                    c2gVar.F("p");
                                }
                                c2gVar.r(ixyVar);
                                return true;
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                                if (c2gVar.m("p")) {
                                    c2gVar.F("p");
                                }
                                if (hdx.c(c2gVar.f().e.c, strArr2)) {
                                    c2gVar.h(this);
                                    c2gVar.A();
                                }
                                c2gVar.r(ixyVar);
                                return true;
                            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                                if (c2gVar.m("p")) {
                                    c2gVar.F("p");
                                }
                                c2gVar.u(ixyVar);
                                c2gVar.u = false;
                                return true;
                            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                                c2gVar.u = false;
                                ArrayList arrayList4 = c2gVar.e;
                                int size3 = arrayList4.size() - 1;
                                while (size3 > 0) {
                                    c6y c6yVar2 = ((d0a) arrayList4.get(size3)).e;
                                    String str5 = c6yVar2.c;
                                    String str6 = c6yVar2.c;
                                    if (str5.equals("li")) {
                                        c2gVar.F("li");
                                    } else {
                                        String[] strArr7 = strArr5;
                                        if (hdx.c(str6, strArr7)) {
                                            strArr = strArr6;
                                            if (!hdx.c(str6, strArr)) {
                                            }
                                        } else {
                                            strArr = strArr6;
                                        }
                                        size3--;
                                        strArr5 = strArr7;
                                        strArr6 = strArr;
                                    }
                                    if (c2gVar.m("p")) {
                                        c2gVar.F("p");
                                    }
                                    c2gVar.r(ixyVar);
                                    return true;
                                }
                                if (c2gVar.m("p")) {
                                    c2gVar.F("p");
                                }
                                c2gVar.r(ixyVar);
                                return true;
                            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                                if (c2gVar.n("ruby")) {
                                    c2gVar.j(false);
                                    if (!c2gVar.g("ruby")) {
                                        c2gVar.h(this);
                                        for (int size4 = c2gVar.e.size() - 1; size4 >= 0 && !((d0a) c2gVar.e.get(size4)).e.c.equals("ruby"); size4--) {
                                            c2gVar.e.remove(size4);
                                        }
                                    }
                                    c2gVar.r(ixyVar);
                                    return true;
                                }
                                break;
                            case 32:
                            case 50:
                                if (c2gVar.m("p")) {
                                    c2gVar.F("p");
                                }
                                c2gVar.r(ixyVar);
                                c2gVar.b.p("\n");
                                c2gVar.u = false;
                                return true;
                            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                                c2gVar.I();
                                c2gVar.r(ixyVar);
                                return true;
                            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                                if (c2gVar.m("p")) {
                                    c2gVar.F("p");
                                }
                                c2gVar.I();
                                c2gVar.u = false;
                                c3g.a(ixyVar, c2gVar);
                                return true;
                            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                c2gVar.h(this);
                                ArrayList arrayList5 = c2gVar.e;
                                if (arrayList5.size() == 1) {
                                    return false;
                                }
                                if ((arrayList5.size() > 2 && !((d0a) arrayList5.get(1)).e.c.equals("body")) || c2gVar.y("template")) {
                                    return false;
                                }
                                c2gVar.u = false;
                                if (ixyVar.Z1() && (d0aVarL = c2gVar.l("body")) != null) {
                                    ob2 ob2Var2 = ixyVar.n;
                                    ob2Var2.getClass();
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 < ob2Var2.b && ob2.t(ob2Var2.c[i6])) {
                                            i6++;
                                        } else if (i6 < ob2Var2.b) {
                                            ja2 ja2Var2 = new ja2(ob2Var2.c[i6], (String) ob2Var2.d[i6], ob2Var2);
                                            i6++;
                                            if (!d0aVarL.k(ja2Var2.b)) {
                                                d0aVarL.d().u(ja2Var2);
                                            }
                                        }
                                    }
                                }
                                return true;
                            case 40:
                                if (c2gVar.p != null && !c2gVar.y("template")) {
                                    c2gVar.h(this);
                                    return false;
                                }
                                if (c2gVar.m("p")) {
                                    c2gVar.i("p");
                                    if (!"p".equals(c2gVar.f().e.c)) {
                                        c2gVar.h(c2gVar.l);
                                    }
                                    c2gVar.B("p");
                                }
                                c2gVar.v(ixyVar, true, true);
                                return true;
                            case 41:
                                c2gVar.h(this);
                                if (c2gVar.y("template")) {
                                    return false;
                                }
                                if (c2gVar.e.size() > 0) {
                                    d0a d0aVar4 = (d0a) c2gVar.e.get(0);
                                    if (ixyVar.Z1()) {
                                        ob2 ob2Var3 = ixyVar.n;
                                        ob2Var3.getClass();
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 < ob2Var3.b && ob2.t(ob2Var3.c[i7])) {
                                                i7++;
                                            } else if (i7 >= ob2Var3.b) {
                                                break;
                                            } else {
                                                ja2 ja2Var3 = new ja2(ob2Var3.c[i7], (String) ob2Var3.d[i7], ob2Var3);
                                                i7++;
                                                if (!d0aVar4.k(ja2Var3.b)) {
                                                    d0aVar4.d().u(ja2Var3);
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                                c2gVar.I();
                                c2gVar.r(ixyVar);
                                return true;
                            case ct10.UUID_FIELD_NUMBER /* 43 */:
                                c2gVar.I();
                                if (c2gVar.n("nobr")) {
                                    c2gVar.h(this);
                                    c2gVar.F("nobr");
                                    c2gVar.I();
                                }
                                d0a d0aVarR3 = c2gVar.r(ixyVar);
                                c2gVar.b(d0aVarR3);
                                c2gVar.q.add(d0aVarR3);
                                return true;
                            case 44:
                                c2gVar.I();
                                c2gVar.r(ixyVar);
                                return true;
                            case 46:
                                if (c2gVar.l("svg") == null) {
                                    ixyVar.b2("img");
                                    return c2gVar.D(ixyVar);
                                }
                                c2gVar.r(ixyVar);
                                return true;
                            case 47:
                                c2gVar.I();
                                if (!c2gVar.u(ixyVar).c(LinkHeader.Parameters.Type).equalsIgnoreCase("hidden")) {
                                    c2gVar.u = false;
                                    return true;
                                }
                                break;
                            case 49:
                                if (c2gVar.d.m != rk9.quirks && c2gVar.m("p")) {
                                    c2gVar.F("p");
                                }
                                c2gVar.r(ixyVar);
                                c2gVar.u = false;
                                c2gVar.l = c3g.InTable;
                                return true;
                            case 51:
                                if (c2gVar.m("p")) {
                                    c2gVar.F("p");
                                }
                                c2gVar.r(ixyVar);
                                c2gVar.c.p(g0z.PLAINTEXT);
                                return true;
                            case 52:
                                c2gVar.h(this);
                                if (c2gVar.p != null) {
                                    return false;
                                }
                                c2gVar.G("form");
                                ob2 ob2Var4 = ixyVar.n;
                                if (ob2Var4 != null && ob2Var4.r("action") != -1 && (ludVar = c2gVar.p) != null && (ob2Var = ixyVar.n) != null && ob2Var.r("action") != -1) {
                                    ludVar.d().v("action", ixyVar.n.n("action"));
                                }
                                c2gVar.G("hr");
                                c2gVar.G(onh.MAP_MARKER_TYPE);
                                ob2 ob2Var5 = ixyVar.n;
                                String strN = (ob2Var5 == null || ob2Var5.r("prompt") == -1) ? "This is a searchable index. Enter search keywords: " : ixyVar.n.n("prompt");
                                dxy dxyVar = new dxy();
                                dxyVar.d = strN;
                                c2gVar.D(dxyVar);
                                ob2 ob2Var6 = new ob2();
                                if (ixyVar.Z1()) {
                                    ob2 ob2Var7 = ixyVar.n;
                                    ob2Var7.getClass();
                                    int i8 = 0;
                                    while (true) {
                                        int i9 = i8;
                                        while (i9 < ob2Var7.b && ob2.t(ob2Var7.c[i9])) {
                                            i9++;
                                        }
                                        if (i9 < ob2Var7.b) {
                                            ja2 ja2Var4 = new ja2(ob2Var7.c[i9], (String) ob2Var7.d[i9], ob2Var7);
                                            i8 = i9 + 1;
                                            if (!hdx.c(ja2Var4.b, p9q.s)) {
                                                ob2Var6.u(ja2Var4);
                                            }
                                        }
                                    }
                                }
                                ob2Var6.v("name", "isindex");
                                ixy ixyVar2 = c2gVar.j;
                                if (c2gVar.g == ixyVar2) {
                                    ixy ixyVar3 = new ixy();
                                    ixyVar3.d = "input";
                                    ixyVar3.n = ob2Var6;
                                    ixyVar3.e = syi.K("input");
                                    c2gVar.D(ixyVar3);
                                } else {
                                    ixyVar2.x1();
                                    ixyVar2.d = "input";
                                    ixyVar2.n = ob2Var6;
                                    ixyVar2.e = syi.K("input");
                                    c2gVar.D(ixyVar2);
                                }
                                c2gVar.F(onh.MAP_MARKER_TYPE);
                                c2gVar.G("hr");
                                c2gVar.F("form");
                                return true;
                            case 53:
                                c3g.a(ixyVar, c2gVar);
                                return true;
                            default:
                                if (!c6y.k.containsKey(str2)) {
                                    c2gVar.r(ixyVar);
                                    return true;
                                }
                                if (hdx.c(str2, p9q.m)) {
                                    if (c2gVar.m("p")) {
                                        c2gVar.F("p");
                                    }
                                    c2gVar.r(ixyVar);
                                    return true;
                                }
                                if (hdx.c(str2, p9q.l)) {
                                    c3g c3gVar9 = c3g.InHead;
                                    c2gVar.g = x0Var;
                                    return c3gVar9.c(x0Var, c2gVar);
                                }
                                if (hdx.c(str2, strArr3)) {
                                    c2gVar.I();
                                    c2gVar.r(ixyVar);
                                    c2gVar.q.add(null);
                                    c2gVar.u = false;
                                    return true;
                                }
                                if (hdx.c(str2, p9q.r)) {
                                    c2gVar.u(ixyVar);
                                    return true;
                                }
                                if (hdx.c(str2, p9q.t)) {
                                    c2gVar.h(this);
                                    return false;
                                }
                                c2gVar.I();
                                c2gVar.r(ixyVar);
                                return true;
                        }
                        break;
                    case 4:
                        hxy hxyVar = (hxy) x0Var;
                        String str7 = hxyVar.e;
                        str7.getClass();
                        switch (str7) {
                            case "template":
                                b3 = 0;
                                break;
                            case "p":
                                b3 = 1;
                                break;
                            case "br":
                                b3 = 2;
                                break;
                            case "dd":
                                b3 = 3;
                                break;
                            case "dt":
                                b3 = 4;
                                break;
                            case "h1":
                                b3 = 5;
                                break;
                            case "h2":
                                b3 = 6;
                                break;
                            case "h3":
                                b3 = 7;
                                break;
                            case "h4":
                                b3 = 8;
                                break;
                            case "h5":
                                b3 = 9;
                                break;
                            case "h6":
                                b3 = 10;
                                break;
                            case "li":
                                b3 = 11;
                                break;
                            case "body":
                                b3 = 12;
                                break;
                            case "form":
                                b3 = HttpConstants.CR;
                                break;
                            case "html":
                                b3 = 14;
                                break;
                            case "span":
                                b3 = 15;
                                break;
                            case "sarcasm":
                                b3 = 16;
                                break;
                            default:
                                b3 = -1;
                                break;
                        }
                        String[] strArr8 = c2g.x;
                        switch (b3) {
                            case 0:
                                c2gVar.E(x0Var, c3g.InHead);
                                return true;
                            case 1:
                                if (!c2gVar.m(str7)) {
                                    c2gVar.h(this);
                                    c2gVar.G(str7);
                                    return c2gVar.D(hxyVar);
                                }
                                c2gVar.i(str7);
                                if (!c2gVar.g(str7)) {
                                    c2gVar.h(this);
                                }
                                c2gVar.B(str7);
                                return true;
                            case 2:
                                c2gVar.h(this);
                                c2gVar.G("br");
                                return false;
                            case 3:
                            case 4:
                                if (!c2gVar.n(str7)) {
                                    c2gVar.h(this);
                                    return false;
                                }
                                c2gVar.i(str7);
                                if (!c2gVar.g(str7)) {
                                    c2gVar.h(this);
                                }
                                c2gVar.B(str7);
                                return true;
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                if (!c2gVar.p(strArr2, strArr8, null)) {
                                    c2gVar.h(this);
                                    return false;
                                }
                                c2gVar.i(str7);
                                if (!c2gVar.g(str7)) {
                                    c2gVar.h(this);
                                }
                                for (int size5 = c2gVar.e.size() - 1; size5 >= 0; size5--) {
                                    d0a d0aVar5 = (d0a) c2gVar.e.get(size5);
                                    c2gVar.e.remove(size5);
                                    if (hdx.c(d0aVar5.e.c, strArr2)) {
                                    }
                                    break;
                                }
                                break;
                                break;
                            case 11:
                                String[] strArr9 = c2gVar.w;
                                strArr9[0] = str7;
                                if (!c2gVar.p(strArr9, strArr8, c2g.y)) {
                                    c2gVar.h(this);
                                    return false;
                                }
                                c2gVar.i(str7);
                                if (!c2gVar.g(str7)) {
                                    c2gVar.h(this);
                                }
                                c2gVar.B(str7);
                                return true;
                            case 12:
                                if (!c2gVar.n("body")) {
                                    c2gVar.h(this);
                                    return false;
                                }
                                d(x0Var, c2gVar);
                                c2gVar.l = c3g.AfterBody;
                                return true;
                            case 13:
                                if (c2gVar.y("template")) {
                                    if (!c2gVar.n(str7)) {
                                        c2gVar.h(this);
                                        return false;
                                    }
                                    c2gVar.j(false);
                                    if (!c2gVar.g(str7)) {
                                        c2gVar.h(this);
                                    }
                                    c2gVar.B(str7);
                                    return true;
                                }
                                d0a d0aVar6 = c2gVar.p;
                                c2gVar.p = null;
                                if (d0aVar6 == null || !c2gVar.n(str7)) {
                                    c2gVar.h(this);
                                    return false;
                                }
                                c2gVar.j(false);
                                if (!c2gVar.g(str7)) {
                                    c2gVar.h(this);
                                }
                                c2gVar.K(d0aVar6);
                                return true;
                            case 14:
                                if (c2gVar.F("body")) {
                                    return c2gVar.D(hxyVar);
                                }
                                break;
                            case 15:
                            case 16:
                                return d(x0Var, c2gVar);
                            default:
                                if (hdx.c(str7, p9q.v)) {
                                    String str8 = hxyVar.e;
                                    ArrayList arrayList6 = c2gVar.e;
                                    int i10 = 0;
                                    while (i10 < 8) {
                                        d0a d0aVarK = c2gVar.k(str8);
                                        if (d0aVarK == null) {
                                            return d(x0Var, c2gVar);
                                        }
                                        c6y c6yVar3 = d0aVarK.e;
                                        if (!c2g.z(c2gVar.e, d0aVarK)) {
                                            c2gVar.h(this);
                                            c2gVar.J(d0aVarK);
                                        } else {
                                            if (!c2gVar.n(c6yVar3.c)) {
                                                c2gVar.h(this);
                                                return false;
                                            }
                                            if (c2gVar.f() != d0aVarK) {
                                                c2gVar.h(this);
                                            }
                                            int size6 = arrayList6.size();
                                            int i11 = 1;
                                            d0a d0aVar7 = null;
                                            int i12 = -1;
                                            boolean z4 = false;
                                            while (true) {
                                                if (i11 >= size6 || i11 >= 64) {
                                                    d0aVar = null;
                                                } else {
                                                    d0aVar = (d0a) arrayList6.get(i11);
                                                    if (d0aVar == d0aVarK) {
                                                        d0aVar7 = (d0a) arrayList6.get(i11 - 1);
                                                        i12 = 0;
                                                        while (true) {
                                                            if (i12 >= c2gVar.q.size()) {
                                                                i12 = -1;
                                                            } else if (d0aVar != c2gVar.q.get(i12)) {
                                                                i12++;
                                                            }
                                                        }
                                                        z4 = true;
                                                    } else if (!z4 || !hdx.c(d0aVar.e.c, strArr4)) {
                                                    }
                                                    i11++;
                                                }
                                            }
                                            if (d0aVar == null) {
                                                c2gVar.B(c6yVar3.c);
                                                c2gVar.J(d0aVarK);
                                            } else {
                                                d0a d0aVarA = d0aVar;
                                                d0a d0aVar8 = d0aVarA;
                                                int i13 = 0;
                                                while (i13 < 3) {
                                                    if (c2g.z(c2gVar.e, d0aVarA)) {
                                                        d0aVarA = c2gVar.a(d0aVarA);
                                                    }
                                                    if (!c2g.z(c2gVar.q, d0aVarA)) {
                                                        c2gVar.K(d0aVarA);
                                                    } else if (d0aVarA == d0aVarK) {
                                                        str = str8;
                                                        arrayList = arrayList6;
                                                        if (d0aVar7 != null) {
                                                            zC = hdx.c(d0aVar7.e.c, p9q.w);
                                                            m4nVar = d0aVar8.b;
                                                            if (zC) {
                                                                if (((d0a) m4nVar) != null) {
                                                                    d0aVar8.u();
                                                                }
                                                                c2gVar.w(d0aVar8);
                                                            } else {
                                                                if (((d0a) m4nVar) != null) {
                                                                    d0aVar8.u();
                                                                }
                                                                d0aVar7.x(d0aVar8);
                                                            }
                                                        }
                                                        d0aVar2 = new d0a(c6yVar3, c2gVar.f, null);
                                                        ob2VarD = d0aVar2.d();
                                                        ob2VarD2 = d0aVarK.d();
                                                        ob2VarD.getClass();
                                                        i = ob2VarD2.b;
                                                        if (i != 0) {
                                                            ob2VarD.f(ob2VarD.b + i);
                                                            if (ob2VarD.b != 0) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            i2 = 0;
                                                            while (true) {
                                                                if (i2 >= ob2VarD2.b && ob2.t(ob2VarD2.c[i2])) {
                                                                    i2++;
                                                                } else if (i2 < ob2VarD2.b) {
                                                                    ja2Var = new ja2(ob2VarD2.c[i2], (String) ob2VarD2.d[i2], ob2VarD2);
                                                                    i2++;
                                                                    if (z3) {
                                                                        ob2VarD.u(ja2Var);
                                                                    } else {
                                                                        ob2VarD.d(ja2Var.b, ob2.k(ja2Var.c));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (d0aVar.f() == 0) {
                                                            listUnmodifiableList = m4n.d;
                                                        } else {
                                                            List listJ = d0aVar.j();
                                                            ArrayList arrayList7 = new ArrayList(listJ.size());
                                                            arrayList7.addAll(listJ);
                                                            listUnmodifiableList = Collections.unmodifiableList(arrayList7);
                                                        }
                                                        if (listUnmodifiableList != null) {
                                                            throw new ValidationException("Children collection to be inserted must not be null.");
                                                        }
                                                        size = d0aVar2.g.size();
                                                        if (size >= 0) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        if (z) {
                                                            throw new ValidationException("Insert position out of bounds.");
                                                        }
                                                        d0aVar2.b(size, (m4n[]) new ArrayList(listUnmodifiableList).toArray(new m4n[0]));
                                                        d0aVar.x(d0aVar2);
                                                        c2gVar.J(d0aVarK);
                                                        c2gVar.b(d0aVar2);
                                                        try {
                                                            c2gVar.q.add(i12, d0aVar2);
                                                        } catch (IndexOutOfBoundsException unused) {
                                                            c2gVar.q.add(d0aVar2);
                                                        }
                                                        c2gVar.K(d0aVarK);
                                                        iLastIndexOf = c2gVar.e.lastIndexOf(d0aVar);
                                                        if (iLastIndexOf != -1) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        tb20.H(z2);
                                                        c2gVar.e.add(iLastIndexOf + 1, d0aVar2);
                                                        i10++;
                                                        str8 = str;
                                                        arrayList6 = arrayList;
                                                    } else {
                                                        d0a d0aVar9 = new d0a(c2gVar.M(d0aVarA.o(), qop.e), c2gVar.f, null);
                                                        ArrayList arrayList8 = c2gVar.q;
                                                        int iLastIndexOf2 = arrayList8.lastIndexOf(d0aVarA);
                                                        tb20.H(iLastIndexOf2 != -1);
                                                        arrayList8.set(iLastIndexOf2, d0aVar9);
                                                        ArrayList arrayList9 = c2gVar.e;
                                                        int iLastIndexOf3 = arrayList9.lastIndexOf(d0aVarA);
                                                        tb20.H(iLastIndexOf3 != -1);
                                                        arrayList9.set(iLastIndexOf3, d0aVar9);
                                                        if (d0aVar8 == d0aVar) {
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= c2gVar.q.size()) {
                                                                    i14 = -1;
                                                                } else if (d0aVar9 != c2gVar.q.get(i14)) {
                                                                    i14++;
                                                                }
                                                            }
                                                            i12 = i14 + 1;
                                                        }
                                                        if (((d0a) d0aVar8.b) != null) {
                                                            d0aVar8.u();
                                                        }
                                                        d0aVar9.x(d0aVar8);
                                                        d0aVarA = d0aVar9;
                                                        d0aVar8 = d0aVarA;
                                                    }
                                                    i13++;
                                                    str8 = str8;
                                                    arrayList6 = arrayList6;
                                                    break;
                                                }
                                                str = str8;
                                                arrayList = arrayList6;
                                                if (d0aVar7 != null) {
                                                    zC = hdx.c(d0aVar7.e.c, p9q.w);
                                                    m4nVar = d0aVar8.b;
                                                    if (zC) {
                                                        if (((d0a) m4nVar) != null) {
                                                            d0aVar8.u();
                                                        }
                                                        c2gVar.w(d0aVar8);
                                                    } else {
                                                        if (((d0a) m4nVar) != null) {
                                                            d0aVar8.u();
                                                        }
                                                        d0aVar7.x(d0aVar8);
                                                    }
                                                }
                                                d0aVar2 = new d0a(c6yVar3, c2gVar.f, null);
                                                ob2VarD = d0aVar2.d();
                                                ob2VarD2 = d0aVarK.d();
                                                ob2VarD.getClass();
                                                i = ob2VarD2.b;
                                                if (i != 0) {
                                                    ob2VarD.f(ob2VarD.b + i);
                                                    if (ob2VarD.b != 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    i2 = 0;
                                                    while (true) {
                                                        if (i2 >= ob2VarD2.b) {
                                                        }
                                                        if (i2 < ob2VarD2.b) {
                                                            ja2Var = new ja2(ob2VarD2.c[i2], (String) ob2VarD2.d[i2], ob2VarD2);
                                                            i2++;
                                                            if (z3) {
                                                                ob2VarD.u(ja2Var);
                                                            } else {
                                                                ob2VarD.d(ja2Var.b, ob2.k(ja2Var.c));
                                                            }
                                                        }
                                                    }
                                                }
                                                if (d0aVar.f() == 0) {
                                                    listUnmodifiableList = m4n.d;
                                                } else {
                                                    List listJ2 = d0aVar.j();
                                                    ArrayList arrayList10 = new ArrayList(listJ2.size());
                                                    arrayList10.addAll(listJ2);
                                                    listUnmodifiableList = Collections.unmodifiableList(arrayList10);
                                                }
                                                if (listUnmodifiableList != null) {
                                                    throw new ValidationException("Children collection to be inserted must not be null.");
                                                }
                                                size = d0aVar2.g.size();
                                                if (size >= 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (z) {
                                                    throw new ValidationException("Insert position out of bounds.");
                                                }
                                                d0aVar2.b(size, (m4n[]) new ArrayList(listUnmodifiableList).toArray(new m4n[0]));
                                                d0aVar.x(d0aVar2);
                                                c2gVar.J(d0aVarK);
                                                c2gVar.b(d0aVar2);
                                                c2gVar.q.add(i12, d0aVar2);
                                                c2gVar.K(d0aVarK);
                                                iLastIndexOf = c2gVar.e.lastIndexOf(d0aVar);
                                                if (iLastIndexOf != -1) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                tb20.H(z2);
                                                c2gVar.e.add(iLastIndexOf + 1, d0aVar2);
                                                i10++;
                                                str8 = str;
                                                arrayList6 = arrayList;
                                            }
                                        }
                                        return true;
                                    }
                                    return true;
                                }
                                if (hdx.c(str7, p9q.u)) {
                                    if (!c2gVar.n(str7)) {
                                        c2gVar.h(this);
                                        return false;
                                    }
                                    c2gVar.j(false);
                                    if (!c2gVar.g(str7)) {
                                        c2gVar.h(this);
                                    }
                                    c2gVar.B(str7);
                                    return true;
                                }
                                if (!hdx.c(str7, strArr3)) {
                                    return d(x0Var, c2gVar);
                                }
                                if (!c2gVar.n("name")) {
                                    if (!c2gVar.n(str7)) {
                                        c2gVar.h(this);
                                        return false;
                                    }
                                    c2gVar.j(false);
                                    if (!c2gVar.g(str7)) {
                                        c2gVar.h(this);
                                    }
                                    c2gVar.B(str7);
                                    c2gVar.c();
                                    return true;
                                }
                                break;
                        }
                        break;
                    case 5:
                        dxy dxyVar2 = (dxy) x0Var;
                        if (dxyVar2.d.equals(c3g.b)) {
                            c2gVar.h(this);
                            return false;
                        }
                        if (c2gVar.u && c3g.b(dxyVar2)) {
                            c2gVar.I();
                            c2gVar.s(dxyVar2);
                            return true;
                        }
                        c2gVar.I();
                        c2gVar.s(dxyVar2);
                        c2gVar.u = false;
                        return true;
                    case 6:
                        if (c2gVar.r.size() > 0) {
                            c3g c3gVar10 = c3g.InTemplate;
                            c2gVar.g = x0Var;
                            return c3gVar10.c(x0Var, c2gVar);
                        }
                        break;
                }
                return true;
            }

            public final boolean d(x0 x0Var, c2g c2gVar) {
                x0Var.getClass();
                String str = ((hxy) x0Var).e;
                ArrayList arrayList = c2gVar.e;
                if (c2gVar.l(str) == null) {
                    c2gVar.h(this);
                    return false;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    d0a d0aVar = (d0a) arrayList.get(size);
                    if (d0aVar.e.c.equals(str)) {
                        c2gVar.i(str);
                        if (!c2gVar.g(str)) {
                            c2gVar.h(this);
                        }
                        c2gVar.B(str);
                        return true;
                    }
                    if (hdx.c(d0aVar.e.c, c2g.E)) {
                        c2gVar.h(this);
                        return false;
                    }
                }
                return true;
            }
        };
        InBody = c3gVar7;
        c3g c3gVar8 = new c3g() { // from class: a3g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (((kxy) x0Var.c) == kxy.Character) {
                    c2gVar.s((dxy) x0Var);
                    return true;
                }
                if (x0Var.t1()) {
                    c2gVar.h(this);
                    c2gVar.A();
                    c2gVar.l = c2gVar.m;
                    return c2gVar.D(x0Var);
                }
                if (!x0Var.u1()) {
                    return true;
                }
                c2gVar.A();
                c2gVar.l = c2gVar.m;
                return true;
            }
        };
        Text = c3gVar8;
        c3g c3gVar9 = new c3g() { // from class: b3g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (((kxy) x0Var.c) == kxy.Character && hdx.c(c2gVar.f().e.c, p9q.F)) {
                    c2gVar.s = new ArrayList();
                    c2gVar.m = c2gVar.l;
                    c2gVar.l = c3g.InTableText;
                    return c2gVar.D(x0Var);
                }
                if (x0Var.r1()) {
                    c2gVar.t((exy) x0Var);
                    return true;
                }
                if (x0Var.s1()) {
                    c2gVar.h(this);
                    return false;
                }
                if (!x0Var.v1()) {
                    if (!x0Var.u1()) {
                        if (!x0Var.t1()) {
                            d(x0Var, c2gVar);
                            return true;
                        }
                        if (c2gVar.g("html")) {
                            c2gVar.h(this);
                        }
                        return true;
                    }
                    String str = ((hxy) x0Var).e;
                    if (str.equals("table")) {
                        if (!c2gVar.q(str)) {
                            c2gVar.h(this);
                            return false;
                        }
                        c2gVar.B("table");
                        c2gVar.L();
                        return true;
                    }
                    if (hdx.c(str, p9q.E)) {
                        c2gVar.h(this);
                        return false;
                    }
                    if (str.equals("template")) {
                        c2gVar.E(x0Var, c3g.InHead);
                        return true;
                    }
                    d(x0Var, c2gVar);
                    return true;
                }
                ixy ixyVar = (ixy) x0Var;
                String str2 = ixyVar.e;
                if (str2.equals("caption")) {
                    c2gVar.e();
                    c2gVar.q.add(null);
                    c2gVar.r(ixyVar);
                    c2gVar.l = c3g.InCaption;
                    return true;
                }
                if (str2.equals("colgroup")) {
                    c2gVar.e();
                    c2gVar.r(ixyVar);
                    c2gVar.l = c3g.InColumnGroup;
                    return true;
                }
                if (str2.equals("col")) {
                    c2gVar.e();
                    c2gVar.G("colgroup");
                    return c2gVar.D(x0Var);
                }
                if (hdx.c(str2, p9q.x)) {
                    c2gVar.e();
                    c2gVar.r(ixyVar);
                    c2gVar.l = c3g.InTableBody;
                    return true;
                }
                if (hdx.c(str2, p9q.y)) {
                    c2gVar.e();
                    c2gVar.G("tbody");
                    return c2gVar.D(x0Var);
                }
                if (str2.equals("table")) {
                    c2gVar.h(this);
                    if (c2gVar.q(str2)) {
                        c2gVar.B(str2);
                        if (c2gVar.L()) {
                            return c2gVar.D(x0Var);
                        }
                        c2gVar.r(ixyVar);
                        return true;
                    }
                } else {
                    if (hdx.c(str2, p9q.z)) {
                        c3g c3gVar10 = c3g.InHead;
                        c2gVar.g = x0Var;
                        return c3gVar10.c(x0Var, c2gVar);
                    }
                    if (str2.equals("input")) {
                        if (ixyVar.Z1() && ixyVar.n.n(LinkHeader.Parameters.Type).equalsIgnoreCase("hidden")) {
                            c2gVar.u(ixyVar);
                            return true;
                        }
                        d(x0Var, c2gVar);
                        return true;
                    }
                    if (!str2.equals("form")) {
                        d(x0Var, c2gVar);
                        return true;
                    }
                    c2gVar.h(this);
                    if (c2gVar.p == null && !c2gVar.y("template")) {
                        c2gVar.v(ixyVar, false, false);
                        return true;
                    }
                }
                return false;
            }

            public final void d(x0 x0Var, c2g c2gVar) {
                c2gVar.h(this);
                c2gVar.v = true;
                c2gVar.E(x0Var, c3g.InBody);
                c2gVar.v = false;
            }
        };
        InTable = c3gVar9;
        c3g c3gVar10 = new c3g() { // from class: d2g
        };
        InTableText = c3gVar10;
        c3g c3gVar11 = new c3g() { // from class: e2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (x0Var.u1()) {
                    hxy hxyVar = (hxy) x0Var;
                    if (hxyVar.e.equals("caption")) {
                        if (!c2gVar.q(hxyVar.e)) {
                            c2gVar.h(this);
                            return false;
                        }
                        c2gVar.j(false);
                        if (!c2gVar.g("caption")) {
                            c2gVar.h(this);
                        }
                        c2gVar.B("caption");
                        c2gVar.c();
                        c2gVar.l = c3g.InTable;
                        return true;
                    }
                }
                if ((x0Var.v1() && hdx.c(((ixy) x0Var).e, p9q.D)) || (x0Var.u1() && ((hxy) x0Var).e.equals("table"))) {
                    c2gVar.h(this);
                    if (c2gVar.F("caption")) {
                        return c2gVar.D(x0Var);
                    }
                    return true;
                }
                if (x0Var.u1() && hdx.c(((hxy) x0Var).e, p9q.O)) {
                    c2gVar.h(this);
                    return false;
                }
                c3g c3gVar12 = c3g.InBody;
                c2gVar.g = x0Var;
                return c3gVar12.c(x0Var, c2gVar);
            }
        };
        InCaption = c3gVar11;
        c3g c3gVar12 = new c3g() { // from class: f2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (c3g.b(x0Var)) {
                    c2gVar.s((dxy) x0Var);
                    return true;
                }
                int i = t2g.a[((kxy) x0Var.c).ordinal()];
                if (i == 1) {
                    c2gVar.t((exy) x0Var);
                    return true;
                }
                if (i == 2) {
                    c2gVar.h(this);
                    return true;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 6) {
                            return d(x0Var, c2gVar);
                        }
                        if (c2gVar.g("html")) {
                            return true;
                        }
                        return d(x0Var, c2gVar);
                    }
                    String str = ((hxy) x0Var).e;
                    str.getClass();
                    if (str.equals("template")) {
                        c2gVar.E(x0Var, c3g.InHead);
                        return true;
                    }
                    if (!str.equals("colgroup")) {
                        return d(x0Var, c2gVar);
                    }
                    if (!c2gVar.g(str)) {
                        c2gVar.h(this);
                        return false;
                    }
                    c2gVar.A();
                    c2gVar.l = c3g.InTable;
                    return true;
                }
                ixy ixyVar = (ixy) x0Var;
                String str2 = ixyVar.e;
                str2.getClass();
                switch (str2) {
                    case "template":
                        c2gVar.E(x0Var, c3g.InHead);
                        return true;
                    case "col":
                        c2gVar.u(ixyVar);
                        return true;
                    case "html":
                        c3g c3gVar13 = c3g.InBody;
                        c2gVar.g = x0Var;
                        return c3gVar13.c(x0Var, c2gVar);
                    default:
                        return d(x0Var, c2gVar);
                }
            }

            public final boolean d(x0 x0Var, c2g c2gVar) {
                if (!c2gVar.g("colgroup")) {
                    c2gVar.h(this);
                    return false;
                }
                c2gVar.A();
                c2gVar.l = c3g.InTable;
                c2gVar.D(x0Var);
                return true;
            }
        };
        InColumnGroup = c3gVar12;
        c3g c3gVar13 = new c3g() { // from class: g2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                int i = t2g.a[((kxy) x0Var.c).ordinal()];
                if (i == 3) {
                    ixy ixyVar = (ixy) x0Var;
                    String str = ixyVar.e;
                    if (str.equals("tr")) {
                        c2gVar.d("tbody", "tfoot", "thead", "template");
                        c2gVar.r(ixyVar);
                        c2gVar.l = c3g.InRow;
                        return true;
                    }
                    if (hdx.c(str, p9q.A)) {
                        c2gVar.h(this);
                        c2gVar.G("tr");
                        return c2gVar.D(ixyVar);
                    }
                    if (hdx.c(str, p9q.G)) {
                        return d(x0Var, c2gVar);
                    }
                    c3g c3gVar14 = c3g.InTable;
                    c2gVar.g = x0Var;
                    return c3gVar14.c(x0Var, c2gVar);
                }
                if (i != 4) {
                    c3g c3gVar15 = c3g.InTable;
                    c2gVar.g = x0Var;
                    return c3gVar15.c(x0Var, c2gVar);
                }
                String str2 = ((hxy) x0Var).e;
                if (hdx.c(str2, p9q.M)) {
                    if (!c2gVar.q(str2)) {
                        c2gVar.h(this);
                        return false;
                    }
                    c2gVar.d("tbody", "tfoot", "thead", "template");
                    c2gVar.A();
                    c2gVar.l = c3g.InTable;
                    return true;
                }
                if (str2.equals("table")) {
                    return d(x0Var, c2gVar);
                }
                if (hdx.c(str2, p9q.H)) {
                    c2gVar.h(this);
                    return false;
                }
                c3g c3gVar16 = c3g.InTable;
                c2gVar.g = x0Var;
                return c3gVar16.c(x0Var, c2gVar);
            }

            public final boolean d(x0 x0Var, c2g c2gVar) {
                if (!c2gVar.q("tbody") && !c2gVar.q("thead") && !c2gVar.n("tfoot")) {
                    c2gVar.h(this);
                    return false;
                }
                c2gVar.d("tbody", "tfoot", "thead", "template");
                c2gVar.F(c2gVar.f().e.c);
                return c2gVar.D(x0Var);
            }
        };
        InTableBody = c3gVar13;
        c3g c3gVar14 = new c3g() { // from class: h2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (x0Var.v1()) {
                    ixy ixyVar = (ixy) x0Var;
                    String str = ixyVar.e;
                    if (hdx.c(str, p9q.A)) {
                        c2gVar.d("tr", "template");
                        c2gVar.r(ixyVar);
                        c2gVar.l = c3g.InCell;
                        c2gVar.q.add(null);
                        return true;
                    }
                    if (hdx.c(str, p9q.I)) {
                        if (c2gVar.F("tr")) {
                            return c2gVar.D(x0Var);
                        }
                        return false;
                    }
                    c3g c3gVar15 = c3g.InTable;
                    c2gVar.g = x0Var;
                    return c3gVar15.c(x0Var, c2gVar);
                }
                if (!x0Var.u1()) {
                    c3g c3gVar16 = c3g.InTable;
                    c2gVar.g = x0Var;
                    return c3gVar16.c(x0Var, c2gVar);
                }
                String str2 = ((hxy) x0Var).e;
                if (str2.equals("tr")) {
                    if (!c2gVar.q(str2)) {
                        c2gVar.h(this);
                        return false;
                    }
                    c2gVar.d("tr", "template");
                    c2gVar.A();
                    c2gVar.l = c3g.InTableBody;
                    return true;
                }
                if (str2.equals("table")) {
                    if (c2gVar.F("tr")) {
                        return c2gVar.D(x0Var);
                    }
                    return false;
                }
                if (!hdx.c(str2, p9q.x)) {
                    if (hdx.c(str2, p9q.J)) {
                        c2gVar.h(this);
                        return false;
                    }
                    c3g c3gVar17 = c3g.InTable;
                    c2gVar.g = x0Var;
                    return c3gVar17.c(x0Var, c2gVar);
                }
                if (!c2gVar.q(str2) || !c2gVar.q("tr")) {
                    c2gVar.h(this);
                    return false;
                }
                c2gVar.d("tr", "template");
                c2gVar.A();
                c2gVar.l = c3g.InTableBody;
                return true;
            }
        };
        InRow = c3gVar14;
        c3g c3gVar15 = new c3g() { // from class: i2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (!x0Var.u1()) {
                    if (!x0Var.v1() || !hdx.c(((ixy) x0Var).e, p9q.D)) {
                        c3g c3gVar16 = c3g.InBody;
                        c2gVar.g = x0Var;
                        return c3gVar16.c(x0Var, c2gVar);
                    }
                    if (!c2gVar.q("td") && !c2gVar.q("th")) {
                        c2gVar.h(this);
                        return false;
                    }
                    if (c2gVar.q("td")) {
                        c2gVar.F("td");
                    } else {
                        c2gVar.F("th");
                    }
                    return c2gVar.D(x0Var);
                }
                String str = ((hxy) x0Var).e;
                if (hdx.c(str, p9q.A)) {
                    if (!c2gVar.q(str)) {
                        c2gVar.h(this);
                        c2gVar.l = c3g.InRow;
                        return false;
                    }
                    c2gVar.j(false);
                    if (!c2gVar.g(str)) {
                        c2gVar.h(this);
                    }
                    c2gVar.B(str);
                    c2gVar.c();
                    c2gVar.l = c3g.InRow;
                    return true;
                }
                if (hdx.c(str, p9q.B)) {
                    c2gVar.h(this);
                    return false;
                }
                if (!hdx.c(str, p9q.C)) {
                    c3g c3gVar17 = c3g.InBody;
                    c2gVar.g = x0Var;
                    return c3gVar17.c(x0Var, c2gVar);
                }
                if (!c2gVar.q(str)) {
                    c2gVar.h(this);
                    return false;
                }
                if (c2gVar.q("td")) {
                    c2gVar.F("td");
                } else {
                    c2gVar.F("th");
                }
                return c2gVar.D(x0Var);
            }
        };
        InCell = c3gVar15;
        c3g c3gVar16 = new c3g() { // from class: j2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                switch (t2g.a[((kxy) x0Var.c).ordinal()]) {
                    case 1:
                        c2gVar.t((exy) x0Var);
                        return true;
                    case 2:
                        c2gVar.h(this);
                        return false;
                    case 3:
                        ixy ixyVar = (ixy) x0Var;
                        String str = ixyVar.e;
                        if (str.equals("html")) {
                            c3g c3gVar17 = c3g.InBody;
                            c2gVar.g = ixyVar;
                            return c3gVar17.c(ixyVar, c2gVar);
                        }
                        if (str.equals("option")) {
                            if (c2gVar.g("option")) {
                                c2gVar.F("option");
                            }
                            c2gVar.r(ixyVar);
                        } else {
                            if (!str.equals("optgroup")) {
                                if (str.equals("select")) {
                                    c2gVar.h(this);
                                    return c2gVar.F("select");
                                }
                                if (hdx.c(str, p9q.K)) {
                                    c2gVar.h(this);
                                    if (!c2gVar.o("select")) {
                                        return false;
                                    }
                                    c2gVar.F("select");
                                    return c2gVar.D(ixyVar);
                                }
                                if (!str.equals("script") && !str.equals("template")) {
                                    c2gVar.h(this);
                                    return false;
                                }
                                c3g c3gVar18 = c3g.InHead;
                                c2gVar.g = x0Var;
                                return c3gVar18.c(x0Var, c2gVar);
                            }
                            if (c2gVar.g("option")) {
                                c2gVar.F("option");
                            }
                            if (c2gVar.g("optgroup")) {
                                c2gVar.F("optgroup");
                            }
                            c2gVar.r(ixyVar);
                        }
                        return true;
                    case 4:
                        String str2 = ((hxy) x0Var).e;
                        str2.getClass();
                        switch (str2) {
                            case "template":
                                c3g c3gVar19 = c3g.InHead;
                                c2gVar.g = x0Var;
                                return c3gVar19.c(x0Var, c2gVar);
                            case "option":
                                if (c2gVar.g("option")) {
                                    c2gVar.A();
                                } else {
                                    c2gVar.h(this);
                                }
                                return true;
                            case "select":
                                if (!c2gVar.o(str2)) {
                                    c2gVar.h(this);
                                    return false;
                                }
                                c2gVar.B(str2);
                                c2gVar.L();
                                return true;
                            case "optgroup":
                                if (c2gVar.g("option") && c2gVar.a(c2gVar.f()) != null && c2gVar.a(c2gVar.f()).e.c.equals("optgroup")) {
                                    c2gVar.F("option");
                                }
                                if (c2gVar.g("optgroup")) {
                                    c2gVar.A();
                                } else {
                                    c2gVar.h(this);
                                }
                                return true;
                            default:
                                c2gVar.h(this);
                                return false;
                        }
                    case 5:
                        dxy dxyVar = (dxy) x0Var;
                        if (dxyVar.d.equals(c3g.b)) {
                            c2gVar.h(this);
                            return false;
                        }
                        c2gVar.s(dxyVar);
                        return true;
                    case 6:
                        if (!c2gVar.g("html")) {
                            c2gVar.h(this);
                        }
                        return true;
                    default:
                        c2gVar.h(this);
                        return false;
                }
            }
        };
        InSelect = c3gVar16;
        c3g c3gVar17 = new c3g() { // from class: k2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                String[] strArr = p9q.L;
                if (x0Var.v1() && hdx.c(((ixy) x0Var).e, strArr)) {
                    c2gVar.h(this);
                    c2gVar.B("select");
                    c2gVar.L();
                    return c2gVar.D(x0Var);
                }
                if (x0Var.u1()) {
                    hxy hxyVar = (hxy) x0Var;
                    if (hdx.c(hxyVar.e, strArr)) {
                        c2gVar.h(this);
                        if (!c2gVar.q(hxyVar.e)) {
                            return false;
                        }
                        c2gVar.B("select");
                        c2gVar.L();
                        return c2gVar.D(x0Var);
                    }
                }
                c3g c3gVar18 = c3g.InSelect;
                c2gVar.g = x0Var;
                return c3gVar18.c(x0Var, c2gVar);
            }
        };
        InSelectInTable = c3gVar17;
        c3g c3gVar18 = new c3g() { // from class: l2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                switch (t2g.a[((kxy) x0Var.c).ordinal()]) {
                    case 1:
                    case 2:
                    case 5:
                        c2gVar.E(x0Var, c3g.InBody);
                        return true;
                    case 3:
                        String str = ((ixy) x0Var).e;
                        if (hdx.c(str, p9q.P)) {
                            c2gVar.E(x0Var, c3g.InHead);
                            return true;
                        }
                        if (hdx.c(str, p9q.Q)) {
                            c2gVar.C();
                            c3g c3gVar19 = c3g.InTable;
                            c2gVar.H(c3gVar19);
                            c2gVar.l = c3gVar19;
                            return c2gVar.D(x0Var);
                        }
                        if (str.equals("col")) {
                            c2gVar.C();
                            c3g c3gVar20 = c3g.InColumnGroup;
                            c2gVar.H(c3gVar20);
                            c2gVar.l = c3gVar20;
                            return c2gVar.D(x0Var);
                        }
                        if (str.equals("tr")) {
                            c2gVar.C();
                            c3g c3gVar21 = c3g.InTableBody;
                            c2gVar.H(c3gVar21);
                            c2gVar.l = c3gVar21;
                            return c2gVar.D(x0Var);
                        }
                        if (str.equals("td") || str.equals("th")) {
                            c2gVar.C();
                            c3g c3gVar22 = c3g.InRow;
                            c2gVar.H(c3gVar22);
                            c2gVar.l = c3gVar22;
                            return c2gVar.D(x0Var);
                        }
                        c2gVar.C();
                        c3g c3gVar23 = c3g.InBody;
                        c2gVar.H(c3gVar23);
                        c2gVar.l = c3gVar23;
                        return c2gVar.D(x0Var);
                    case 4:
                        if (((hxy) x0Var).e.equals("template")) {
                            c2gVar.E(x0Var, c3g.InHead);
                            return true;
                        }
                        c2gVar.h(this);
                        return false;
                    case 6:
                        if (c2gVar.y("template")) {
                            c2gVar.h(this);
                            c2gVar.B("template");
                            c2gVar.c();
                            c2gVar.C();
                            c2gVar.L();
                            if (c2gVar.l != c3g.InTemplate && c2gVar.r.size() < 12) {
                                return c2gVar.D(x0Var);
                            }
                        }
                    default:
                        return true;
                }
            }
        };
        InTemplate = c3gVar18;
        c3g c3gVar19 = new c3g() { // from class: m2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (c3g.b(x0Var)) {
                    c2gVar.s((dxy) x0Var);
                    return true;
                }
                if (x0Var.r1()) {
                    c2gVar.t((exy) x0Var);
                    return true;
                }
                if (x0Var.s1()) {
                    c2gVar.h(this);
                    return false;
                }
                if (x0Var.v1() && ((ixy) x0Var).e.equals("html")) {
                    c3g c3gVar20 = c3g.InBody;
                    c2gVar.g = x0Var;
                    return c3gVar20.c(x0Var, c2gVar);
                }
                if (x0Var.u1() && ((hxy) x0Var).e.equals("html")) {
                    if (c2gVar.y("html")) {
                        c2gVar.B("html");
                    }
                    c2gVar.l = c3g.AfterAfterBody;
                    return true;
                }
                if (x0Var.t1()) {
                    return true;
                }
                c2gVar.h(this);
                if (!c2gVar.y("body")) {
                    c2gVar.e.add(c2gVar.d.L());
                }
                c2gVar.l = c3g.InBody;
                return c2gVar.D(x0Var);
            }
        };
        AfterBody = c3gVar19;
        c3g c3gVar20 = new c3g() { // from class: o2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (c3g.b(x0Var)) {
                    c2gVar.s((dxy) x0Var);
                    return true;
                }
                if (x0Var.r1()) {
                    c2gVar.t((exy) x0Var);
                    return true;
                }
                if (x0Var.s1()) {
                    c2gVar.h(this);
                    return false;
                }
                if (!x0Var.v1()) {
                    if (x0Var.u1() && ((hxy) x0Var).e.equals("frameset")) {
                        if (c2gVar.g("html")) {
                            c2gVar.h(this);
                            return false;
                        }
                        c2gVar.A();
                        if (!c2gVar.g("frameset")) {
                            c2gVar.l = c3g.AfterFrameset;
                            return true;
                        }
                    } else {
                        if (!x0Var.t1()) {
                            c2gVar.h(this);
                            return false;
                        }
                        if (!c2gVar.g("html")) {
                            c2gVar.h(this);
                        }
                    }
                    return true;
                }
                ixy ixyVar = (ixy) x0Var;
                String str = ixyVar.e;
                str.getClass();
                switch (str) {
                    case "frameset":
                        c2gVar.r(ixyVar);
                        return true;
                    case "html":
                        c3g c3gVar21 = c3g.InBody;
                        c2gVar.g = ixyVar;
                        return c3gVar21.c(ixyVar, c2gVar);
                    case "frame":
                        c2gVar.u(ixyVar);
                        return true;
                    case "noframes":
                        c3g c3gVar22 = c3g.InHead;
                        c2gVar.g = ixyVar;
                        return c3gVar22.c(ixyVar, c2gVar);
                    default:
                        c2gVar.h(this);
                        return false;
                }
            }
        };
        InFrameset = c3gVar20;
        c3g c3gVar21 = new c3g() { // from class: p2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (c3g.b(x0Var)) {
                    c2gVar.s((dxy) x0Var);
                    return true;
                }
                if (x0Var.r1()) {
                    c2gVar.t((exy) x0Var);
                    return true;
                }
                if (x0Var.s1()) {
                    c2gVar.h(this);
                    return false;
                }
                if (x0Var.v1() && ((ixy) x0Var).e.equals("html")) {
                    c3g c3gVar22 = c3g.InBody;
                    c2gVar.g = x0Var;
                    return c3gVar22.c(x0Var, c2gVar);
                }
                if (x0Var.u1() && ((hxy) x0Var).e.equals("html")) {
                    c2gVar.l = c3g.AfterAfterFrameset;
                    return true;
                }
                if (x0Var.v1() && ((ixy) x0Var).e.equals("noframes")) {
                    c3g c3gVar23 = c3g.InHead;
                    c2gVar.g = x0Var;
                    return c3gVar23.c(x0Var, c2gVar);
                }
                if (x0Var.t1()) {
                    return true;
                }
                c2gVar.h(this);
                return false;
            }
        };
        AfterFrameset = c3gVar21;
        c3g c3gVar22 = new c3g() { // from class: q2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (x0Var.r1()) {
                    c2gVar.t((exy) x0Var);
                    return true;
                }
                if (x0Var.s1() || (x0Var.v1() && ((ixy) x0Var).e.equals("html"))) {
                    c3g c3gVar23 = c3g.InBody;
                    c2gVar.g = x0Var;
                    return c3gVar23.c(x0Var, c2gVar);
                }
                if (c3g.b(x0Var)) {
                    c2gVar.s((dxy) x0Var);
                    return true;
                }
                if (x0Var.t1()) {
                    return true;
                }
                c2gVar.h(this);
                if (!c2gVar.y("body")) {
                    c2gVar.e.add(c2gVar.d.L());
                }
                c2gVar.l = c3g.InBody;
                return c2gVar.D(x0Var);
            }
        };
        AfterAfterBody = c3gVar22;
        c3g c3gVar23 = new c3g() { // from class: r2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                if (x0Var.r1()) {
                    c2gVar.t((exy) x0Var);
                    return true;
                }
                if (x0Var.s1() || c3g.b(x0Var) || (x0Var.v1() && ((ixy) x0Var).e.equals("html"))) {
                    c3g c3gVar24 = c3g.InBody;
                    c2gVar.g = x0Var;
                    return c3gVar24.c(x0Var, c2gVar);
                }
                if (x0Var.t1()) {
                    return true;
                }
                if (!x0Var.v1() || !((ixy) x0Var).e.equals("noframes")) {
                    c2gVar.h(this);
                    return false;
                }
                c3g c3gVar25 = c3g.InHead;
                c2gVar.g = x0Var;
                return c3gVar25.c(x0Var, c2gVar);
            }
        };
        AfterAfterFrameset = c3gVar23;
        c3g c3gVar24 = new c3g() { // from class: s2g
            @Override // defpackage.c3g
            public final boolean c(x0 x0Var, c2g c2gVar) {
                return true;
            }
        };
        ForeignContent = c3gVar24;
        c = new c3g[]{c3gVar, c3gVar2, c3gVar3, c3gVar4, c3gVar5, c3gVar6, c3gVar7, c3gVar8, c3gVar9, c3gVar10, c3gVar11, c3gVar12, c3gVar13, c3gVar14, c3gVar15, c3gVar16, c3gVar17, c3gVar18, c3gVar19, c3gVar20, c3gVar21, c3gVar22, c3gVar23, c3gVar24};
        b = String.valueOf((char) 0);
    }

    public static void a(ixy ixyVar, c2g c2gVar) {
        c2gVar.c.p(g0z.Rawtext);
        c2gVar.m = c2gVar.l;
        c2gVar.l = Text;
        c2gVar.r(ixyVar);
    }

    public static boolean b(x0 x0Var) {
        if (((kxy) x0Var.c) == kxy.Character) {
            return hdx.d(((dxy) x0Var).d);
        }
        return false;
    }

    public static c3g valueOf(String str) {
        return (c3g) Enum.valueOf(c3g.class, str);
    }

    public static c3g[] values() {
        return (c3g[]) c.clone();
    }

    public boolean c(x0 x0Var, c2g c2gVar) {
        if (((kxy) x0Var.c) == kxy.Character) {
            dxy dxyVar = (dxy) x0Var;
            if (dxyVar.d.equals(b)) {
                c2gVar.h(this);
                return false;
            }
            c2gVar.s.add(dxyVar.d);
            return true;
        }
        if (c2gVar.s.size() > 0) {
            for (String str : c2gVar.s) {
                if (hdx.d(str)) {
                    dxy dxyVar2 = new dxy();
                    dxyVar2.d = str;
                    c2gVar.s(dxyVar2);
                } else {
                    c2gVar.h(this);
                    if (hdx.c(c2gVar.f().e.c, p9q.F)) {
                        c2gVar.v = true;
                        dxy dxyVar3 = new dxy();
                        dxyVar3.d = str;
                        c2gVar.E(dxyVar3, InBody);
                        c2gVar.v = false;
                    } else {
                        dxy dxyVar4 = new dxy();
                        dxyVar4.d = str;
                        c2gVar.E(dxyVar4, InBody);
                    }
                }
            }
            c2gVar.s = new ArrayList();
        }
        c2gVar.l = c2gVar.m;
        return c2gVar.D(x0Var);
    }
}
