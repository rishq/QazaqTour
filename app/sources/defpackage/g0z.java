package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.MapView;
import io.netty.util.internal.StringUtil;
import java.util.Locale;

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
public abstract class g0z {
    public static final g0z AfterAttributeName;
    public static final g0z AfterAttributeValue_quoted;
    public static final g0z AfterDoctypeName;
    public static final g0z AfterDoctypePublicIdentifier;
    public static final g0z AfterDoctypePublicKeyword;
    public static final g0z AfterDoctypeSystemIdentifier;
    public static final g0z AfterDoctypeSystemKeyword;
    public static final g0z AttributeName;
    public static final g0z AttributeValue_doubleQuoted;
    public static final g0z AttributeValue_singleQuoted;
    public static final g0z AttributeValue_unquoted;
    public static final g0z BeforeAttributeName;
    public static final g0z BeforeAttributeValue;
    public static final g0z BeforeDoctypeName;
    public static final g0z BeforeDoctypePublicIdentifier;
    public static final g0z BeforeDoctypeSystemIdentifier;
    public static final g0z BetweenDoctypePublicAndSystemIdentifiers;
    public static final g0z BogusComment;
    public static final g0z BogusDoctype;
    public static final g0z CdataSection;
    public static final g0z CharacterReferenceInData;
    public static final g0z CharacterReferenceInRcdata;
    public static final g0z Comment;
    public static final g0z CommentEnd;
    public static final g0z CommentEndBang;
    public static final g0z CommentEndDash;
    public static final g0z CommentStart;
    public static final g0z CommentStartDash;
    public static final g0z Data;
    public static final g0z Doctype;
    public static final g0z DoctypeName;
    public static final g0z DoctypePublicIdentifier_doubleQuoted;
    public static final g0z DoctypePublicIdentifier_singleQuoted;
    public static final g0z DoctypeSystemIdentifier_doubleQuoted;
    public static final g0z DoctypeSystemIdentifier_singleQuoted;
    public static final g0z EndTagOpen;
    public static final g0z MarkupDeclarationOpen;
    public static final g0z PLAINTEXT;
    public static final g0z RCDATAEndTagName;
    public static final g0z RCDATAEndTagOpen;
    public static final g0z Rawtext;
    public static final g0z RawtextEndTagName;
    public static final g0z RawtextEndTagOpen;
    public static final g0z RawtextLessthanSign;
    public static final g0z Rcdata;
    public static final g0z RcdataLessthanSign;
    public static final g0z ScriptData;
    public static final g0z ScriptDataDoubleEscapeEnd;
    public static final g0z ScriptDataDoubleEscapeStart;
    public static final g0z ScriptDataDoubleEscaped;
    public static final g0z ScriptDataDoubleEscapedDash;
    public static final g0z ScriptDataDoubleEscapedDashDash;
    public static final g0z ScriptDataDoubleEscapedLessthanSign;
    public static final g0z ScriptDataEndTagName;
    public static final g0z ScriptDataEndTagOpen;
    public static final g0z ScriptDataEscapeStart;
    public static final g0z ScriptDataEscapeStartDash;
    public static final g0z ScriptDataEscaped;
    public static final g0z ScriptDataEscapedDash;
    public static final g0z ScriptDataEscapedDashDash;
    public static final g0z ScriptDataEscapedEndTagName;
    public static final g0z ScriptDataEscapedEndTagOpen;
    public static final g0z ScriptDataEscapedLessthanSign;
    public static final g0z ScriptDataLessthanSign;
    public static final g0z SelfClosingStartTag;
    public static final g0z TagName;
    public static final g0z TagOpen;
    public static final char[] b;
    public static final char[] c;
    public static final String d;
    public static final /* synthetic */ g0z[] e;

    static {
        g0z g0zVar = new g0z() { // from class: byy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cL = vi4Var.l();
                if (cL == 0) {
                    qxyVar.n(this);
                    qxyVar.f(vi4Var.e());
                } else {
                    if (cL == '&') {
                        qxyVar.a(g0z.CharacterReferenceInData);
                        return;
                    }
                    if (cL == '<') {
                        qxyVar.a(g0z.TagOpen);
                    } else if (cL != 65535) {
                        qxyVar.h(vi4Var.g());
                    } else {
                        qxyVar.g(new gxy());
                    }
                }
            }
        };
        Data = g0zVar;
        g0z g0zVar2 = new g0z() { // from class: myy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                g0z g0zVar3 = g0z.Data;
                int[] iArrC = qxyVar.c(null, false);
                if (iArrC == null) {
                    qxyVar.f('&');
                } else {
                    qxyVar.h(new String(iArrC, 0, iArrC.length));
                }
                qxyVar.p(g0zVar3);
            }
        };
        CharacterReferenceInData = g0zVar2;
        g0z g0zVar3 = new g0z() { // from class: xyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cL = vi4Var.l();
                if (cL == 0) {
                    qxyVar.n(this);
                    vi4Var.a();
                    qxyVar.f((char) 65533);
                } else {
                    if (cL == '&') {
                        qxyVar.a(g0z.CharacterReferenceInRcdata);
                        return;
                    }
                    if (cL == '<') {
                        qxyVar.a(g0z.RcdataLessthanSign);
                    } else if (cL != 65535) {
                        qxyVar.h(vi4Var.g());
                    } else {
                        qxyVar.g(new gxy());
                    }
                }
            }
        };
        Rcdata = g0zVar3;
        g0z g0zVar4 = new g0z() { // from class: izy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                g0z g0zVar5 = g0z.Rcdata;
                int[] iArrC = qxyVar.c(null, false);
                if (iArrC == null) {
                    qxyVar.f('&');
                } else {
                    qxyVar.h(new String(iArrC, 0, iArrC.length));
                }
                qxyVar.p(g0zVar5);
            }
        };
        CharacterReferenceInRcdata = g0zVar4;
        g0z g0zVar5 = new g0z() { // from class: tzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                g0z.d(qxyVar, vi4Var, this, g0z.RawtextLessthanSign);
            }
        };
        Rawtext = g0zVar5;
        g0z g0zVar6 = new g0z() { // from class: c0z
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                g0z.d(qxyVar, vi4Var, this, g0z.ScriptDataLessthanSign);
            }
        };
        ScriptData = g0zVar6;
        g0z g0zVar7 = new g0z() { // from class: d0z
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cL = vi4Var.l();
                if (cL == 0) {
                    qxyVar.n(this);
                    vi4Var.a();
                    qxyVar.f((char) 65533);
                } else if (cL != 65535) {
                    qxyVar.h(vi4Var.i((char) 0));
                } else {
                    qxyVar.g(new gxy());
                }
            }
        };
        PLAINTEXT = g0zVar7;
        g0z g0zVar8 = new g0z() { // from class: e0z
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cL = vi4Var.l();
                if (cL == '!') {
                    qxyVar.a(g0z.MarkupDeclarationOpen);
                    return;
                }
                if (cL == '/') {
                    qxyVar.a(g0z.EndTagOpen);
                    return;
                }
                if (cL == '?') {
                    qxyVar.n.x1();
                    qxyVar.p(g0z.BogusComment);
                } else if (vi4Var.t()) {
                    qxyVar.d(true);
                    qxyVar.p(g0z.TagName);
                } else {
                    qxyVar.n(this);
                    qxyVar.f('<');
                    qxyVar.p(g0z.Data);
                }
            }
        };
        TagOpen = g0zVar8;
        g0z g0zVar9 = new g0z() { // from class: f0z
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (vi4Var.n()) {
                    qxyVar.m(this);
                    qxyVar.h("</");
                    qxyVar.p(g0z.Data);
                } else if (vi4Var.t()) {
                    qxyVar.d(false);
                    qxyVar.p(g0z.TagName);
                } else {
                    if (vi4Var.r('>')) {
                        qxyVar.n(this);
                        qxyVar.a(g0z.Data);
                        return;
                    }
                    qxyVar.n(this);
                    exy exyVar = qxyVar.n;
                    exyVar.x1();
                    exyVar.V1('/');
                    qxyVar.p(g0z.BogusComment);
                }
            }
        };
        EndTagOpen = g0zVar9;
        g0z g0zVar10 = new g0z() { // from class: rxy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char c2;
                vi4Var.b();
                int i = vi4Var.e;
                int i2 = vi4Var.c;
                char[] cArr = vi4Var.a;
                int i3 = i;
                while (i3 < i2 && (c2 = cArr[i3]) != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ' && c2 != '/' && c2 != '<' && c2 != '>') {
                    i3++;
                }
                vi4Var.e = i3;
                qxyVar.k.Y1(i3 > i ? vi4.c(vi4Var.a, vi4Var.h, i, i3 - i) : "");
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.k.Y1(g0z.d);
                    return;
                }
                if (cE != ' ') {
                    if (cE == '/') {
                        qxyVar.p(g0z.SelfClosingStartTag);
                        return;
                    }
                    if (cE == '<') {
                        vi4Var.y();
                        qxyVar.n(this);
                    } else if (cE != '>') {
                        if (cE == 65535) {
                            qxyVar.m(this);
                            qxyVar.p(g0z.Data);
                            return;
                        } else if (cE != '\t' && cE != '\n' && cE != '\f' && cE != '\r') {
                            qxyVar.k.Y1(String.valueOf(cE));
                            return;
                        }
                    }
                    qxyVar.l();
                    qxyVar.p(g0z.Data);
                    return;
                }
                qxyVar.p(g0z.BeforeAttributeName);
            }
        };
        TagName = g0zVar10;
        g0z g0zVar11 = new g0z() { // from class: sxy
            /* JADX WARN: Code duplicated, block: B:21:0x0047  */
            /* JADX WARN: Code duplicated, block: B:23:0x0055  */
            /* JADX WARN: Code duplicated, block: B:24:0x005b  */
            /* JADX WARN: Code duplicated, block: B:27:0x0066  */
            /* JADX WARN: Code duplicated, block: B:29:0x0069  */
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                Locale locale;
                int iV;
                if (vi4Var.r('/')) {
                    qxyVar.e();
                    qxyVar.a(g0z.RCDATAEndTagOpen);
                    return;
                }
                if (vi4Var.t() && qxyVar.o != null) {
                    String str = qxyVar.p;
                    if (str == null) {
                        str = "</" + qxyVar.o;
                        qxyVar.p = str;
                    }
                    boolean z = true;
                    if (str.equals(vi4Var.l)) {
                        int i = vi4Var.m;
                        if (i == -1) {
                            z = false;
                        } else if (i < vi4Var.e) {
                            vi4Var.l = str;
                            locale = Locale.ENGLISH;
                            iV = vi4Var.v(str.toLowerCase(locale));
                            if (iV > -1) {
                                vi4Var.m = vi4Var.e + iV;
                            } else {
                                int iV2 = vi4Var.v(str.toUpperCase(locale));
                                if (iV2 > -1) {
                                }
                                vi4Var.m = z ? vi4Var.e + iV2 : -1;
                            }
                        }
                    } else {
                        vi4Var.l = str;
                        locale = Locale.ENGLISH;
                        iV = vi4Var.v(str.toLowerCase(locale));
                        if (iV > -1) {
                            vi4Var.m = vi4Var.e + iV;
                        } else {
                            int iV3 = vi4Var.v(str.toUpperCase(locale));
                            z = iV3 > -1;
                            vi4Var.m = z ? vi4Var.e + iV3 : -1;
                        }
                    }
                    if (!z) {
                        jxy jxyVarD = qxyVar.d(false);
                        jxyVarD.b2(qxyVar.o);
                        qxyVar.k = jxyVarD;
                        qxyVar.l();
                        qxyVar.p(g0z.TagOpen);
                        return;
                    }
                }
                qxyVar.h("<");
                qxyVar.p(g0z.Rcdata);
            }
        };
        RcdataLessthanSign = g0zVar11;
        g0z g0zVar12 = new g0z() { // from class: txy
        };
        RCDATAEndTagOpen = g0zVar12;
        g0z g0zVar13 = new g0z() { // from class: uxy
            public static void e(qxy qxyVar, vi4 vi4Var) {
                qxyVar.h("</");
                qxyVar.i(qxyVar.h);
                vi4Var.y();
                qxyVar.p(g0z.Rcdata);
            }

            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (vi4Var.t()) {
                    String strH = vi4Var.h();
                    qxyVar.k.Y1(strH);
                    qxyVar.h.append(strH);
                    return;
                }
                char cE = vi4Var.e();
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                    if (qxyVar.o()) {
                        qxyVar.p(g0z.BeforeAttributeName);
                        return;
                    } else {
                        e(qxyVar, vi4Var);
                        return;
                    }
                }
                if (cE == '/') {
                    if (qxyVar.o()) {
                        qxyVar.p(g0z.SelfClosingStartTag);
                        return;
                    } else {
                        e(qxyVar, vi4Var);
                        return;
                    }
                }
                if (cE != '>') {
                    e(qxyVar, vi4Var);
                } else if (!qxyVar.o()) {
                    e(qxyVar, vi4Var);
                } else {
                    qxyVar.l();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        RCDATAEndTagName = g0zVar13;
        g0z g0zVar14 = new g0z() { // from class: vxy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (vi4Var.r('/')) {
                    qxyVar.e();
                    qxyVar.a(g0z.RawtextEndTagOpen);
                } else {
                    qxyVar.f('<');
                    qxyVar.p(g0z.Rawtext);
                }
            }
        };
        RawtextLessthanSign = g0zVar14;
        g0z g0zVar15 = new g0z() { // from class: wxy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                g0z g0zVar16 = g0z.RawtextEndTagName;
                g0z g0zVar17 = g0z.Rawtext;
                if (vi4Var.t()) {
                    qxyVar.d(false);
                    qxyVar.p(g0zVar16);
                } else {
                    qxyVar.h("</");
                    qxyVar.p(g0zVar17);
                }
            }
        };
        RawtextEndTagOpen = g0zVar15;
        g0z g0zVar16 = new g0z() { // from class: xxy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                g0z.b(qxyVar, vi4Var, g0z.Rawtext);
            }
        };
        RawtextEndTagName = g0zVar16;
        g0z g0zVar17 = new g0z() { // from class: yxy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '!') {
                    qxyVar.h("<!");
                    qxyVar.p(g0z.ScriptDataEscapeStart);
                    return;
                }
                if (cE == '/') {
                    qxyVar.e();
                    qxyVar.p(g0z.ScriptDataEndTagOpen);
                } else if (cE != 65535) {
                    qxyVar.h("<");
                    vi4Var.y();
                    qxyVar.p(g0z.ScriptData);
                } else {
                    qxyVar.h("<");
                    qxyVar.m(this);
                    qxyVar.p(g0z.Data);
                }
            }
        };
        ScriptDataLessthanSign = g0zVar17;
        g0z g0zVar18 = new g0z() { // from class: zxy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                g0z g0zVar19 = g0z.ScriptDataEndTagName;
                g0z g0zVar20 = g0z.ScriptData;
                if (vi4Var.t()) {
                    qxyVar.d(false);
                    qxyVar.p(g0zVar19);
                } else {
                    qxyVar.h("</");
                    qxyVar.p(g0zVar20);
                }
            }
        };
        ScriptDataEndTagOpen = g0zVar18;
        g0z g0zVar19 = new g0z() { // from class: ayy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                g0z.b(qxyVar, vi4Var, g0z.ScriptData);
            }
        };
        ScriptDataEndTagName = g0zVar19;
        g0z g0zVar20 = new g0z() { // from class: cyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (!vi4Var.r(CoreConstants.DASH_CHAR)) {
                    qxyVar.p(g0z.ScriptData);
                } else {
                    qxyVar.f(CoreConstants.DASH_CHAR);
                    qxyVar.a(g0z.ScriptDataEscapeStartDash);
                }
            }
        };
        ScriptDataEscapeStart = g0zVar20;
        g0z g0zVar21 = new g0z() { // from class: dyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (!vi4Var.r(CoreConstants.DASH_CHAR)) {
                    qxyVar.p(g0z.ScriptData);
                } else {
                    qxyVar.f(CoreConstants.DASH_CHAR);
                    qxyVar.a(g0z.ScriptDataEscapedDashDash);
                }
            }
        };
        ScriptDataEscapeStartDash = g0zVar21;
        g0z g0zVar22 = new g0z() { // from class: eyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (vi4Var.n()) {
                    qxyVar.m(this);
                    qxyVar.p(g0z.Data);
                    return;
                }
                char cL = vi4Var.l();
                if (cL == 0) {
                    qxyVar.n(this);
                    vi4Var.a();
                    qxyVar.f((char) 65533);
                } else if (cL == '-') {
                    qxyVar.f(CoreConstants.DASH_CHAR);
                    qxyVar.a(g0z.ScriptDataEscapedDash);
                } else if (cL != '<') {
                    qxyVar.h(vi4Var.j(CoreConstants.DASH_CHAR, '<', 0));
                } else {
                    qxyVar.a(g0z.ScriptDataEscapedLessthanSign);
                }
            }
        };
        ScriptDataEscaped = g0zVar22;
        g0z g0zVar23 = new g0z() { // from class: fyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (vi4Var.n()) {
                    qxyVar.m(this);
                    qxyVar.p(g0z.Data);
                    return;
                }
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.f((char) 65533);
                    qxyVar.p(g0z.ScriptDataEscaped);
                } else if (cE == '-') {
                    qxyVar.f(cE);
                    qxyVar.p(g0z.ScriptDataEscapedDashDash);
                } else if (cE == '<') {
                    qxyVar.p(g0z.ScriptDataEscapedLessthanSign);
                } else {
                    qxyVar.f(cE);
                    qxyVar.p(g0z.ScriptDataEscaped);
                }
            }
        };
        ScriptDataEscapedDash = g0zVar23;
        g0z g0zVar24 = new g0z() { // from class: gyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (vi4Var.n()) {
                    qxyVar.m(this);
                    qxyVar.p(g0z.Data);
                    return;
                }
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.f((char) 65533);
                    qxyVar.p(g0z.ScriptDataEscaped);
                } else {
                    if (cE == '-') {
                        qxyVar.f(cE);
                        return;
                    }
                    if (cE == '<') {
                        qxyVar.p(g0z.ScriptDataEscapedLessthanSign);
                    } else if (cE != '>') {
                        qxyVar.f(cE);
                        qxyVar.p(g0z.ScriptDataEscaped);
                    } else {
                        qxyVar.f(cE);
                        qxyVar.p(g0z.ScriptData);
                    }
                }
            }
        };
        ScriptDataEscapedDashDash = g0zVar24;
        g0z g0zVar25 = new g0z() { // from class: hyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (vi4Var.t()) {
                    qxyVar.e();
                    qxyVar.h.append(vi4Var.l());
                    qxyVar.h("<");
                    qxyVar.f(vi4Var.l());
                    qxyVar.a(g0z.ScriptDataDoubleEscapeStart);
                    return;
                }
                if (vi4Var.r('/')) {
                    qxyVar.e();
                    qxyVar.a(g0z.ScriptDataEscapedEndTagOpen);
                } else {
                    qxyVar.f('<');
                    qxyVar.p(g0z.ScriptDataEscaped);
                }
            }
        };
        ScriptDataEscapedLessthanSign = g0zVar25;
        g0z g0zVar26 = new g0z() { // from class: iyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (!vi4Var.t()) {
                    qxyVar.h("</");
                    qxyVar.p(g0z.ScriptDataEscaped);
                } else {
                    qxyVar.d(false);
                    qxyVar.k.Y1(String.valueOf(vi4Var.l()));
                    qxyVar.h.append(vi4Var.l());
                    qxyVar.a(g0z.ScriptDataEscapedEndTagName);
                }
            }
        };
        ScriptDataEscapedEndTagOpen = g0zVar26;
        g0z g0zVar27 = new g0z() { // from class: jyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                g0z.b(qxyVar, vi4Var, g0z.ScriptDataEscaped);
            }
        };
        ScriptDataEscapedEndTagName = g0zVar27;
        g0z g0zVar28 = new g0z() { // from class: kyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                g0z.a(qxyVar, vi4Var, g0z.ScriptDataDoubleEscaped, g0z.ScriptDataEscaped);
            }
        };
        ScriptDataDoubleEscapeStart = g0zVar28;
        g0z g0zVar29 = new g0z() { // from class: lyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cL = vi4Var.l();
                if (cL == 0) {
                    qxyVar.n(this);
                    vi4Var.a();
                    qxyVar.f((char) 65533);
                } else if (cL == '-') {
                    qxyVar.f(cL);
                    qxyVar.a(g0z.ScriptDataDoubleEscapedDash);
                } else if (cL == '<') {
                    qxyVar.f(cL);
                    qxyVar.a(g0z.ScriptDataDoubleEscapedLessthanSign);
                } else if (cL != 65535) {
                    qxyVar.h(vi4Var.j(CoreConstants.DASH_CHAR, '<', 0));
                } else {
                    qxyVar.m(this);
                    qxyVar.p(g0z.Data);
                }
            }
        };
        ScriptDataDoubleEscaped = g0zVar29;
        g0z g0zVar30 = new g0z() { // from class: nyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.f((char) 65533);
                    qxyVar.p(g0z.ScriptDataDoubleEscaped);
                } else if (cE == '-') {
                    qxyVar.f(cE);
                    qxyVar.p(g0z.ScriptDataDoubleEscapedDashDash);
                } else if (cE == '<') {
                    qxyVar.f(cE);
                    qxyVar.p(g0z.ScriptDataDoubleEscapedLessthanSign);
                } else if (cE != 65535) {
                    qxyVar.f(cE);
                    qxyVar.p(g0z.ScriptDataDoubleEscaped);
                } else {
                    qxyVar.m(this);
                    qxyVar.p(g0z.Data);
                }
            }
        };
        ScriptDataDoubleEscapedDash = g0zVar30;
        g0z g0zVar31 = new g0z() { // from class: oyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.f((char) 65533);
                    qxyVar.p(g0z.ScriptDataDoubleEscaped);
                    return;
                }
                if (cE == '-') {
                    qxyVar.f(cE);
                    return;
                }
                if (cE == '<') {
                    qxyVar.f(cE);
                    qxyVar.p(g0z.ScriptDataDoubleEscapedLessthanSign);
                } else if (cE == '>') {
                    qxyVar.f(cE);
                    qxyVar.p(g0z.ScriptData);
                } else if (cE != 65535) {
                    qxyVar.f(cE);
                    qxyVar.p(g0z.ScriptDataDoubleEscaped);
                } else {
                    qxyVar.m(this);
                    qxyVar.p(g0z.Data);
                }
            }
        };
        ScriptDataDoubleEscapedDashDash = g0zVar31;
        g0z g0zVar32 = new g0z() { // from class: pyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (!vi4Var.r('/')) {
                    qxyVar.p(g0z.ScriptDataDoubleEscaped);
                    return;
                }
                qxyVar.f('/');
                qxyVar.e();
                qxyVar.a(g0z.ScriptDataDoubleEscapeEnd);
            }
        };
        ScriptDataDoubleEscapedLessthanSign = g0zVar32;
        g0z g0zVar33 = new g0z() { // from class: qyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                g0z.a(qxyVar, vi4Var, g0z.ScriptDataEscaped, g0z.ScriptDataDoubleEscaped);
            }
        };
        ScriptDataDoubleEscapeEnd = g0zVar33;
        g0z g0zVar34 = new g0z() { // from class: ryy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    vi4Var.y();
                    qxyVar.n(this);
                    qxyVar.k.c2();
                    qxyVar.p(g0z.AttributeName);
                    return;
                }
                if (cE != ' ') {
                    if (cE != '\"' && cE != '\'') {
                        if (cE == '/') {
                            qxyVar.p(g0z.SelfClosingStartTag);
                            return;
                        }
                        if (cE == 65535) {
                            qxyVar.m(this);
                            qxyVar.p(g0z.Data);
                            return;
                        }
                        if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r') {
                            return;
                        }
                        switch (cE) {
                            case MapView.DEFAULT_FPS /* 60 */:
                                vi4Var.y();
                                qxyVar.n(this);
                                break;
                            case '=':
                                break;
                            case '>':
                                break;
                            default:
                                qxyVar.k.c2();
                                vi4Var.y();
                                qxyVar.p(g0z.AttributeName);
                                return;
                        }
                        qxyVar.l();
                        qxyVar.p(g0z.Data);
                        return;
                    }
                    qxyVar.n(this);
                    qxyVar.k.c2();
                    jxy jxyVar = qxyVar.k;
                    StringBuilder sb = jxyVar.f;
                    jxyVar.h = true;
                    String str = jxyVar.g;
                    if (str != null) {
                        sb.append(str);
                        jxyVar.g = null;
                    }
                    sb.append(cE);
                    qxyVar.p(g0z.AttributeName);
                }
            }
        };
        BeforeAttributeName = g0zVar34;
        g0z g0zVar35 = new g0z() { // from class: syy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                String strK = vi4Var.k(g0z.b);
                jxy jxyVar = qxyVar.k;
                StringBuilder sb = jxyVar.f;
                String strReplace = strK.replace((char) 0, (char) 65533);
                jxyVar.h = true;
                String str = jxyVar.g;
                if (str != null) {
                    sb.append(str);
                    jxyVar.g = null;
                }
                if (sb.length() == 0) {
                    jxyVar.g = strReplace;
                } else {
                    sb.append(strReplace);
                }
                char cE = vi4Var.e();
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                    qxyVar.p(g0z.AfterAttributeName);
                    return;
                }
                if (cE != '\"' && cE != '\'') {
                    if (cE == '/') {
                        qxyVar.p(g0z.SelfClosingStartTag);
                        return;
                    }
                    if (cE == 65535) {
                        qxyVar.m(this);
                        qxyVar.p(g0z.Data);
                        return;
                    }
                    switch (cE) {
                        case MapView.DEFAULT_FPS /* 60 */:
                            break;
                        case '=':
                            qxyVar.p(g0z.BeforeAttributeValue);
                            break;
                        case '>':
                            qxyVar.l();
                            qxyVar.p(g0z.Data);
                            break;
                        default:
                            jxy jxyVar2 = qxyVar.k;
                            StringBuilder sb2 = jxyVar2.f;
                            jxyVar2.h = true;
                            String str2 = jxyVar2.g;
                            if (str2 != null) {
                                sb2.append(str2);
                                jxyVar2.g = null;
                            }
                            sb2.append(cE);
                            break;
                    }
                    return;
                }
                qxyVar.n(this);
                jxy jxyVar3 = qxyVar.k;
                StringBuilder sb3 = jxyVar3.f;
                jxyVar3.h = true;
                String str3 = jxyVar3.g;
                if (str3 != null) {
                    sb3.append(str3);
                    jxyVar3.g = null;
                }
                sb3.append(cE);
            }
        };
        AttributeName = g0zVar35;
        g0z g0zVar36 = new g0z() { // from class: tyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    jxy jxyVar = qxyVar.k;
                    StringBuilder sb = jxyVar.f;
                    jxyVar.h = true;
                    String str = jxyVar.g;
                    if (str != null) {
                        sb.append(str);
                        jxyVar.g = null;
                    }
                    sb.append((char) 65533);
                    qxyVar.p(g0z.AttributeName);
                    return;
                }
                if (cE != ' ') {
                    if (cE != '\"' && cE != '\'') {
                        if (cE == '/') {
                            qxyVar.p(g0z.SelfClosingStartTag);
                            return;
                        }
                        if (cE == 65535) {
                            qxyVar.m(this);
                            qxyVar.p(g0z.Data);
                            return;
                        }
                        if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r') {
                            return;
                        }
                        switch (cE) {
                            case MapView.DEFAULT_FPS /* 60 */:
                                break;
                            case '=':
                                qxyVar.p(g0z.BeforeAttributeValue);
                                break;
                            case '>':
                                qxyVar.l();
                                qxyVar.p(g0z.Data);
                                break;
                            default:
                                qxyVar.k.c2();
                                vi4Var.y();
                                qxyVar.p(g0z.AttributeName);
                                break;
                        }
                        return;
                    }
                    qxyVar.n(this);
                    qxyVar.k.c2();
                    jxy jxyVar2 = qxyVar.k;
                    StringBuilder sb2 = jxyVar2.f;
                    jxyVar2.h = true;
                    String str2 = jxyVar2.g;
                    if (str2 != null) {
                        sb2.append(str2);
                        jxyVar2.g = null;
                    }
                    sb2.append(cE);
                    qxyVar.p(g0z.AttributeName);
                }
            }
        };
        AfterAttributeName = g0zVar36;
        g0z g0zVar37 = new g0z() { // from class: uyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.k.V1((char) 65533);
                    qxyVar.p(g0z.AttributeValue_unquoted);
                    return;
                }
                if (cE != ' ') {
                    if (cE == '\"') {
                        qxyVar.p(g0z.AttributeValue_doubleQuoted);
                        return;
                    }
                    if (cE != '`') {
                        if (cE == 65535) {
                            qxyVar.m(this);
                            qxyVar.l();
                            qxyVar.p(g0z.Data);
                            return;
                        }
                        if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r') {
                            return;
                        }
                        if (cE == '&') {
                            vi4Var.y();
                            qxyVar.p(g0z.AttributeValue_unquoted);
                            return;
                        }
                        if (cE == '\'') {
                            qxyVar.p(g0z.AttributeValue_singleQuoted);
                            return;
                        }
                        switch (cE) {
                            case MapView.DEFAULT_FPS /* 60 */:
                            case '=':
                                break;
                            case '>':
                                qxyVar.n(this);
                                qxyVar.l();
                                qxyVar.p(g0z.Data);
                                break;
                            default:
                                vi4Var.y();
                                qxyVar.p(g0z.AttributeValue_unquoted);
                                break;
                        }
                        return;
                    }
                    qxyVar.n(this);
                    qxyVar.k.V1(cE);
                    qxyVar.p(g0z.AttributeValue_unquoted);
                }
            }
        };
        BeforeAttributeValue = g0zVar37;
        g0z g0zVar38 = new g0z() { // from class: vyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                String strF = vi4Var.f(false);
                if (strF.length() > 0) {
                    qxyVar.k.W1(strF);
                } else {
                    qxyVar.k.l = true;
                }
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.k.V1((char) 65533);
                    return;
                }
                if (cE == '\"') {
                    qxyVar.p(g0z.AfterAttributeValue_quoted);
                    return;
                }
                if (cE != '&') {
                    if (cE != 65535) {
                        qxyVar.k.V1(cE);
                        return;
                    } else {
                        qxyVar.m(this);
                        qxyVar.p(g0z.Data);
                        return;
                    }
                }
                int[] iArrC = qxyVar.c('\"', true);
                jxy jxyVar = qxyVar.k;
                if (iArrC != null) {
                    jxyVar.X1(iArrC);
                } else {
                    jxyVar.V1('&');
                }
            }
        };
        AttributeValue_doubleQuoted = g0zVar38;
        g0z g0zVar39 = new g0z() { // from class: wyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                String strF = vi4Var.f(true);
                if (strF.length() > 0) {
                    qxyVar.k.W1(strF);
                } else {
                    qxyVar.k.l = true;
                }
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.k.V1((char) 65533);
                    return;
                }
                if (cE == 65535) {
                    qxyVar.m(this);
                    qxyVar.p(g0z.Data);
                    return;
                }
                if (cE != '&') {
                    if (cE != '\'') {
                        qxyVar.k.V1(cE);
                        return;
                    } else {
                        qxyVar.p(g0z.AfterAttributeValue_quoted);
                        return;
                    }
                }
                int[] iArrC = qxyVar.c(Character.valueOf(CoreConstants.SINGLE_QUOTE_CHAR), true);
                jxy jxyVar = qxyVar.k;
                if (iArrC != null) {
                    jxyVar.X1(iArrC);
                } else {
                    jxyVar.V1('&');
                }
            }
        };
        AttributeValue_singleQuoted = g0zVar39;
        g0z g0zVar40 = new g0z() { // from class: yyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                String strK = vi4Var.k(g0z.c);
                if (strK.length() > 0) {
                    qxyVar.k.W1(strK);
                }
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.k.V1((char) 65533);
                    return;
                }
                if (cE != ' ') {
                    if (cE != '\"' && cE != '`') {
                        if (cE == 65535) {
                            qxyVar.m(this);
                            qxyVar.p(g0z.Data);
                            return;
                        }
                        if (cE != '\t' && cE != '\n' && cE != '\f' && cE != '\r') {
                            if (cE == '&') {
                                int[] iArrC = qxyVar.c('>', true);
                                jxy jxyVar = qxyVar.k;
                                if (iArrC != null) {
                                    jxyVar.X1(iArrC);
                                    return;
                                } else {
                                    jxyVar.V1('&');
                                    return;
                                }
                            }
                            if (cE != '\'') {
                                switch (cE) {
                                    case MapView.DEFAULT_FPS /* 60 */:
                                    case '=':
                                        break;
                                    case '>':
                                        qxyVar.l();
                                        qxyVar.p(g0z.Data);
                                        break;
                                    default:
                                        qxyVar.k.V1(cE);
                                        break;
                                }
                                return;
                            }
                        }
                    }
                    qxyVar.n(this);
                    qxyVar.k.V1(cE);
                    return;
                }
                qxyVar.p(g0z.BeforeAttributeName);
            }
        };
        AttributeValue_unquoted = g0zVar40;
        g0z g0zVar41 = new g0z() { // from class: zyy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                    qxyVar.p(g0z.BeforeAttributeName);
                    return;
                }
                if (cE == '/') {
                    qxyVar.p(g0z.SelfClosingStartTag);
                    return;
                }
                if (cE == '>') {
                    qxyVar.l();
                    qxyVar.p(g0z.Data);
                } else if (cE == 65535) {
                    qxyVar.m(this);
                    qxyVar.p(g0z.Data);
                } else {
                    vi4Var.y();
                    qxyVar.n(this);
                    qxyVar.p(g0z.BeforeAttributeName);
                }
            }
        };
        AfterAttributeValue_quoted = g0zVar41;
        g0z g0zVar42 = new g0z() { // from class: azy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '>') {
                    qxyVar.k.m = true;
                    qxyVar.l();
                    qxyVar.p(g0z.Data);
                } else if (cE == 65535) {
                    qxyVar.m(this);
                    qxyVar.p(g0z.Data);
                } else {
                    vi4Var.y();
                    qxyVar.n(this);
                    qxyVar.p(g0z.BeforeAttributeName);
                }
            }
        };
        SelfClosingStartTag = g0zVar42;
        g0z g0zVar43 = new g0z() { // from class: bzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                qxyVar.n.W1(vi4Var.i('>'));
                char cL = vi4Var.l();
                if (cL == '>' || cL == 65535) {
                    vi4Var.e();
                    qxyVar.j();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        BogusComment = g0zVar43;
        g0z g0zVar44 = new g0z() { // from class: czy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (vi4Var.p("--")) {
                    qxyVar.n.x1();
                    qxyVar.p(g0z.CommentStart);
                } else {
                    if (vi4Var.q("DOCTYPE")) {
                        qxyVar.p(g0z.Doctype);
                        return;
                    }
                    if (vi4Var.p("[CDATA[")) {
                        qxyVar.e();
                        qxyVar.p(g0z.CdataSection);
                    } else {
                        qxyVar.n(this);
                        qxyVar.n.x1();
                        qxyVar.p(g0z.BogusComment);
                    }
                }
            }
        };
        MarkupDeclarationOpen = g0zVar44;
        g0z g0zVar45 = new g0z() { // from class: dzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.n.V1((char) 65533);
                    qxyVar.p(g0z.Comment);
                    return;
                }
                if (cE == '-') {
                    qxyVar.p(g0z.CommentStartDash);
                    return;
                }
                if (cE == '>') {
                    qxyVar.n(this);
                    qxyVar.j();
                    qxyVar.p(g0z.Data);
                } else if (cE != 65535) {
                    vi4Var.y();
                    qxyVar.p(g0z.Comment);
                } else {
                    qxyVar.m(this);
                    qxyVar.j();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        CommentStart = g0zVar45;
        g0z g0zVar46 = new g0z() { // from class: ezy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.n.V1((char) 65533);
                    qxyVar.p(g0z.Comment);
                    return;
                }
                if (cE == '-') {
                    qxyVar.p(g0z.CommentEnd);
                    return;
                }
                if (cE == '>') {
                    qxyVar.n(this);
                    qxyVar.j();
                    qxyVar.p(g0z.Data);
                } else if (cE != 65535) {
                    qxyVar.n.V1(cE);
                    qxyVar.p(g0z.Comment);
                } else {
                    qxyVar.m(this);
                    qxyVar.j();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        CommentStartDash = g0zVar46;
        g0z g0zVar47 = new g0z() { // from class: fzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cL = vi4Var.l();
                if (cL == 0) {
                    qxyVar.n(this);
                    vi4Var.a();
                    qxyVar.n.V1((char) 65533);
                } else if (cL == '-') {
                    qxyVar.a(g0z.CommentEndDash);
                } else {
                    if (cL != 65535) {
                        qxyVar.n.W1(vi4Var.j(CoreConstants.DASH_CHAR, 0));
                        return;
                    }
                    qxyVar.m(this);
                    qxyVar.j();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        Comment = g0zVar47;
        g0z g0zVar48 = new g0z() { // from class: gzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    exy exyVar = qxyVar.n;
                    exyVar.V1(CoreConstants.DASH_CHAR);
                    exyVar.V1((char) 65533);
                    qxyVar.p(g0z.Comment);
                    return;
                }
                if (cE == '-') {
                    qxyVar.p(g0z.CommentEnd);
                    return;
                }
                if (cE == 65535) {
                    qxyVar.m(this);
                    qxyVar.j();
                    qxyVar.p(g0z.Data);
                } else {
                    exy exyVar2 = qxyVar.n;
                    exyVar2.V1(CoreConstants.DASH_CHAR);
                    exyVar2.V1(cE);
                    qxyVar.p(g0z.Comment);
                }
            }
        };
        CommentEndDash = g0zVar48;
        g0z g0zVar49 = new g0z() { // from class: hzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    exy exyVar = qxyVar.n;
                    exyVar.W1("--");
                    exyVar.V1((char) 65533);
                    qxyVar.p(g0z.Comment);
                    return;
                }
                if (cE == '!') {
                    qxyVar.p(g0z.CommentEndBang);
                    return;
                }
                if (cE == '-') {
                    qxyVar.n.V1(CoreConstants.DASH_CHAR);
                    return;
                }
                if (cE == '>') {
                    qxyVar.j();
                    qxyVar.p(g0z.Data);
                } else if (cE == 65535) {
                    qxyVar.m(this);
                    qxyVar.j();
                    qxyVar.p(g0z.Data);
                } else {
                    exy exyVar2 = qxyVar.n;
                    exyVar2.W1("--");
                    exyVar2.V1(cE);
                    qxyVar.p(g0z.Comment);
                }
            }
        };
        CommentEnd = g0zVar49;
        g0z g0zVar50 = new g0z() { // from class: jzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    exy exyVar = qxyVar.n;
                    exyVar.W1("--!");
                    exyVar.V1((char) 65533);
                    qxyVar.p(g0z.Comment);
                    return;
                }
                if (cE == '-') {
                    qxyVar.n.W1("--!");
                    qxyVar.p(g0z.CommentEndDash);
                    return;
                }
                if (cE == '>') {
                    qxyVar.j();
                    qxyVar.p(g0z.Data);
                } else if (cE == 65535) {
                    qxyVar.m(this);
                    qxyVar.j();
                    qxyVar.p(g0z.Data);
                } else {
                    exy exyVar2 = qxyVar.n;
                    exyVar2.W1("--!");
                    exyVar2.V1(cE);
                    qxyVar.p(g0z.Comment);
                }
            }
        };
        CommentEndBang = g0zVar50;
        g0z g0zVar51 = new g0z() { // from class: kzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                    qxyVar.p(g0z.BeforeDoctypeName);
                    return;
                }
                if (cE != '>') {
                    if (cE != 65535) {
                        qxyVar.n(this);
                        qxyVar.p(g0z.BeforeDoctypeName);
                        return;
                    }
                    qxyVar.m(this);
                }
                qxyVar.n(this);
                fxy fxyVar = qxyVar.m;
                fxyVar.x1();
                fxyVar.h = true;
                qxyVar.k();
                qxyVar.p(g0z.Data);
            }
        };
        Doctype = g0zVar51;
        g0z g0zVar52 = new g0z() { // from class: lzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (vi4Var.t()) {
                    qxyVar.m.x1();
                    qxyVar.p(g0z.DoctypeName);
                    return;
                }
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    fxy fxyVar = qxyVar.m;
                    fxyVar.x1();
                    fxyVar.d.append((char) 65533);
                    qxyVar.p(g0z.DoctypeName);
                    return;
                }
                if (cE != ' ') {
                    if (cE == 65535) {
                        qxyVar.m(this);
                        fxy fxyVar2 = qxyVar.m;
                        fxyVar2.x1();
                        fxyVar2.h = true;
                        qxyVar.k();
                        qxyVar.p(g0z.Data);
                        return;
                    }
                    if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r') {
                        return;
                    }
                    qxyVar.m.x1();
                    qxyVar.m.d.append(cE);
                    qxyVar.p(g0z.DoctypeName);
                }
            }
        };
        BeforeDoctypeName = g0zVar52;
        g0z g0zVar53 = new g0z() { // from class: mzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (vi4Var.u()) {
                    qxyVar.m.d.append(vi4Var.h());
                    return;
                }
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.m.d.append((char) 65533);
                    return;
                }
                if (cE != ' ') {
                    if (cE == '>') {
                        qxyVar.k();
                        qxyVar.p(g0z.Data);
                        return;
                    }
                    if (cE == 65535) {
                        qxyVar.m(this);
                        qxyVar.m.h = true;
                        qxyVar.k();
                        qxyVar.p(g0z.Data);
                        return;
                    }
                    if (cE != '\t' && cE != '\n' && cE != '\f' && cE != '\r') {
                        qxyVar.m.d.append(cE);
                        return;
                    }
                }
                qxyVar.p(g0z.AfterDoctypeName);
            }
        };
        DoctypeName = g0zVar53;
        g0z g0zVar54 = new g0z() { // from class: nzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                if (vi4Var.n()) {
                    qxyVar.m(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                    return;
                }
                if (vi4Var.s('\t', '\n', StringUtil.CARRIAGE_RETURN, '\f', ' ')) {
                    vi4Var.a();
                    return;
                }
                if (vi4Var.r('>')) {
                    qxyVar.k();
                    qxyVar.a(g0z.Data);
                    return;
                }
                if (vi4Var.q("PUBLIC")) {
                    qxyVar.m.e = "PUBLIC";
                    qxyVar.p(g0z.AfterDoctypePublicKeyword);
                } else if (vi4Var.q("SYSTEM")) {
                    qxyVar.m.e = "SYSTEM";
                    qxyVar.p(g0z.AfterDoctypeSystemKeyword);
                } else {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.a(g0z.BogusDoctype);
                }
            }
        };
        AfterDoctypeName = g0zVar54;
        g0z g0zVar55 = new g0z() { // from class: ozy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                    qxyVar.p(g0z.BeforeDoctypePublicIdentifier);
                    return;
                }
                if (cE == '\"') {
                    qxyVar.n(this);
                    qxyVar.p(g0z.DoctypePublicIdentifier_doubleQuoted);
                    return;
                }
                if (cE == '\'') {
                    qxyVar.n(this);
                    qxyVar.p(g0z.DoctypePublicIdentifier_singleQuoted);
                    return;
                }
                if (cE == '>') {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                    return;
                }
                if (cE != 65535) {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.p(g0z.BogusDoctype);
                } else {
                    qxyVar.m(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        AfterDoctypePublicKeyword = g0zVar55;
        g0z g0zVar56 = new g0z() { // from class: pzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                    return;
                }
                if (cE == '\"') {
                    qxyVar.p(g0z.DoctypePublicIdentifier_doubleQuoted);
                    return;
                }
                if (cE == '\'') {
                    qxyVar.p(g0z.DoctypePublicIdentifier_singleQuoted);
                    return;
                }
                if (cE == '>') {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                    return;
                }
                if (cE != 65535) {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.p(g0z.BogusDoctype);
                } else {
                    qxyVar.m(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        BeforeDoctypePublicIdentifier = g0zVar56;
        g0z g0zVar57 = new g0z() { // from class: qzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.m.f.append((char) 65533);
                    return;
                }
                if (cE == '\"') {
                    qxyVar.p(g0z.AfterDoctypePublicIdentifier);
                    return;
                }
                if (cE == '>') {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                    return;
                }
                if (cE != 65535) {
                    qxyVar.m.f.append(cE);
                    return;
                }
                qxyVar.m(this);
                qxyVar.m.h = true;
                qxyVar.k();
                qxyVar.p(g0z.Data);
            }
        };
        DoctypePublicIdentifier_doubleQuoted = g0zVar57;
        g0z g0zVar58 = new g0z() { // from class: rzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.m.f.append((char) 65533);
                    return;
                }
                if (cE == '\'') {
                    qxyVar.p(g0z.AfterDoctypePublicIdentifier);
                    return;
                }
                if (cE == '>') {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                    return;
                }
                if (cE != 65535) {
                    qxyVar.m.f.append(cE);
                    return;
                }
                qxyVar.m(this);
                qxyVar.m.h = true;
                qxyVar.k();
                qxyVar.p(g0z.Data);
            }
        };
        DoctypePublicIdentifier_singleQuoted = g0zVar58;
        g0z g0zVar59 = new g0z() { // from class: szy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                    qxyVar.p(g0z.BetweenDoctypePublicAndSystemIdentifiers);
                    return;
                }
                if (cE == '\"') {
                    qxyVar.n(this);
                    qxyVar.p(g0z.DoctypeSystemIdentifier_doubleQuoted);
                    return;
                }
                if (cE == '\'') {
                    qxyVar.n(this);
                    qxyVar.p(g0z.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                if (cE == '>') {
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                } else if (cE != 65535) {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.p(g0z.BogusDoctype);
                } else {
                    qxyVar.m(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        AfterDoctypePublicIdentifier = g0zVar59;
        g0z g0zVar60 = new g0z() { // from class: uzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                    return;
                }
                if (cE == '\"') {
                    qxyVar.n(this);
                    qxyVar.p(g0z.DoctypeSystemIdentifier_doubleQuoted);
                    return;
                }
                if (cE == '\'') {
                    qxyVar.n(this);
                    qxyVar.p(g0z.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                if (cE == '>') {
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                } else if (cE != 65535) {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.p(g0z.BogusDoctype);
                } else {
                    qxyVar.m(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        BetweenDoctypePublicAndSystemIdentifiers = g0zVar60;
        g0z g0zVar61 = new g0z() { // from class: vzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                    qxyVar.p(g0z.BeforeDoctypeSystemIdentifier);
                    return;
                }
                if (cE == '\"') {
                    qxyVar.n(this);
                    qxyVar.p(g0z.DoctypeSystemIdentifier_doubleQuoted);
                    return;
                }
                if (cE == '\'') {
                    qxyVar.n(this);
                    qxyVar.p(g0z.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                if (cE == '>') {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                    return;
                }
                if (cE != 65535) {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                } else {
                    qxyVar.m(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        AfterDoctypeSystemKeyword = g0zVar61;
        g0z g0zVar62 = new g0z() { // from class: wzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                    return;
                }
                if (cE == '\"') {
                    qxyVar.p(g0z.DoctypeSystemIdentifier_doubleQuoted);
                    return;
                }
                if (cE == '\'') {
                    qxyVar.p(g0z.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                if (cE == '>') {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                    return;
                }
                if (cE != 65535) {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.p(g0z.BogusDoctype);
                } else {
                    qxyVar.m(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        BeforeDoctypeSystemIdentifier = g0zVar62;
        g0z g0zVar63 = new g0z() { // from class: xzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.m.g.append((char) 65533);
                    return;
                }
                if (cE == '\"') {
                    qxyVar.p(g0z.AfterDoctypeSystemIdentifier);
                    return;
                }
                if (cE == '>') {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                    return;
                }
                if (cE != 65535) {
                    qxyVar.m.g.append(cE);
                    return;
                }
                qxyVar.m(this);
                qxyVar.m.h = true;
                qxyVar.k();
                qxyVar.p(g0z.Data);
            }
        };
        DoctypeSystemIdentifier_doubleQuoted = g0zVar63;
        g0z g0zVar64 = new g0z() { // from class: yzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == 0) {
                    qxyVar.n(this);
                    qxyVar.m.g.append((char) 65533);
                    return;
                }
                if (cE == '\'') {
                    qxyVar.p(g0z.AfterDoctypeSystemIdentifier);
                    return;
                }
                if (cE == '>') {
                    qxyVar.n(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                    return;
                }
                if (cE != 65535) {
                    qxyVar.m.g.append(cE);
                    return;
                }
                qxyVar.m(this);
                qxyVar.m.h = true;
                qxyVar.k();
                qxyVar.p(g0z.Data);
            }
        };
        DoctypeSystemIdentifier_singleQuoted = g0zVar64;
        g0z g0zVar65 = new g0z() { // from class: zzy
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                    return;
                }
                if (cE == '>') {
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                } else if (cE != 65535) {
                    qxyVar.n(this);
                    qxyVar.p(g0z.BogusDoctype);
                } else {
                    qxyVar.m(this);
                    qxyVar.m.h = true;
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        AfterDoctypeSystemIdentifier = g0zVar65;
        g0z g0zVar66 = new g0z() { // from class: a0z
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                char cE = vi4Var.e();
                if (cE == '>') {
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                } else {
                    if (cE != 65535) {
                        return;
                    }
                    qxyVar.k();
                    qxyVar.p(g0z.Data);
                }
            }
        };
        BogusDoctype = g0zVar66;
        g0z g0zVar67 = new g0z() { // from class: b0z
            @Override // defpackage.g0z
            public final void c(qxy qxyVar, vi4 vi4Var) {
                String strC;
                int iV = vi4Var.v("]]>");
                if (iV != -1) {
                    strC = vi4.c(vi4Var.a, vi4Var.h, vi4Var.e, iV);
                    vi4Var.e += iV;
                } else {
                    int i = vi4Var.c;
                    int i2 = vi4Var.e;
                    if (i - i2 < 3) {
                        vi4Var.b();
                        char[] cArr = vi4Var.a;
                        String[] strArr = vi4Var.h;
                        int i3 = vi4Var.e;
                        strC = vi4.c(cArr, strArr, i3, vi4Var.c - i3);
                        vi4Var.e = vi4Var.c;
                    } else {
                        int i4 = i - 2;
                        strC = vi4.c(vi4Var.a, vi4Var.h, i2, i4 - i2);
                        vi4Var.e = i4;
                    }
                }
                qxyVar.h.append(strC);
                if (vi4Var.p("]]>") || vi4Var.n()) {
                    String string = qxyVar.h.toString();
                    cxy cxyVar = new cxy();
                    cxyVar.d = string;
                    qxyVar.g(cxyVar);
                    qxyVar.p(g0z.Data);
                }
            }
        };
        CdataSection = g0zVar67;
        e = new g0z[]{g0zVar, g0zVar2, g0zVar3, g0zVar4, g0zVar5, g0zVar6, g0zVar7, g0zVar8, g0zVar9, g0zVar10, g0zVar11, g0zVar12, g0zVar13, g0zVar14, g0zVar15, g0zVar16, g0zVar17, g0zVar18, g0zVar19, g0zVar20, g0zVar21, g0zVar22, g0zVar23, g0zVar24, g0zVar25, g0zVar26, g0zVar27, g0zVar28, g0zVar29, g0zVar30, g0zVar31, g0zVar32, g0zVar33, g0zVar34, g0zVar35, g0zVar36, g0zVar37, g0zVar38, g0zVar39, g0zVar40, g0zVar41, g0zVar42, g0zVar43, g0zVar44, g0zVar45, g0zVar46, g0zVar47, g0zVar48, g0zVar49, g0zVar50, g0zVar51, g0zVar52, g0zVar53, g0zVar54, g0zVar55, g0zVar56, g0zVar57, g0zVar58, g0zVar59, g0zVar60, g0zVar61, g0zVar62, g0zVar63, g0zVar64, g0zVar65, g0zVar66, g0zVar67};
        b = new char[]{'\t', '\n', '\f', StringUtil.CARRIAGE_RETURN, ' ', '\"', CoreConstants.SINGLE_QUOTE_CHAR, '/', '<', '=', '>'};
        c = new char[]{0, '\t', '\n', '\f', StringUtil.CARRIAGE_RETURN, ' ', '\"', '&', CoreConstants.SINGLE_QUOTE_CHAR, '<', '=', '>', '`'};
        d = String.valueOf((char) 65533);
    }

    public static void a(qxy qxyVar, vi4 vi4Var, g0z g0zVar, g0z g0zVar2) {
        if (vi4Var.u()) {
            String strH = vi4Var.h();
            qxyVar.h.append(strH);
            qxyVar.h(strH);
            return;
        }
        char cE = vi4Var.e();
        if (cE != '\t' && cE != '\n' && cE != '\f' && cE != '\r' && cE != ' ' && cE != '/' && cE != '>') {
            vi4Var.y();
            qxyVar.p(g0zVar2);
        } else {
            if (qxyVar.h.toString().equals("script")) {
                qxyVar.p(g0zVar);
            } else {
                qxyVar.p(g0zVar2);
            }
            qxyVar.f(cE);
        }
    }

    public static void b(qxy qxyVar, vi4 vi4Var, g0z g0zVar) {
        if (vi4Var.u()) {
            String strH = vi4Var.h();
            qxyVar.k.Y1(strH);
            qxyVar.h.append(strH);
            return;
        }
        boolean zO = qxyVar.o();
        StringBuilder sb = qxyVar.h;
        if (zO && !vi4Var.n()) {
            char cE = vi4Var.e();
            if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
                qxyVar.p(BeforeAttributeName);
                return;
            }
            if (cE == '/') {
                qxyVar.p(SelfClosingStartTag);
                return;
            } else {
                if (cE == '>') {
                    qxyVar.l();
                    qxyVar.p(Data);
                    return;
                }
                sb.append(cE);
            }
        }
        qxyVar.h("</");
        qxyVar.i(sb);
        qxyVar.p(g0zVar);
    }

    public static void d(qxy qxyVar, vi4 vi4Var, g0z g0zVar, g0z g0zVar2) {
        char cL = vi4Var.l();
        if (cL == 0) {
            qxyVar.n(g0zVar);
            vi4Var.a();
            qxyVar.f((char) 65533);
            return;
        }
        if (cL == '<') {
            qxyVar.a(g0zVar2);
            return;
        }
        if (cL == 65535) {
            qxyVar.g(new gxy());
            return;
        }
        int i = vi4Var.e;
        int i2 = vi4Var.c;
        char[] cArr = vi4Var.a;
        int i3 = i;
        while (i3 < i2) {
            char c2 = cArr[i3];
            if (c2 == 0 || c2 == '<') {
                break;
            } else {
                i3++;
            }
        }
        vi4Var.e = i3;
        qxyVar.h(i3 > i ? vi4.c(vi4Var.a, vi4Var.h, i, i3 - i) : "");
    }

    public static g0z valueOf(String str) {
        return (g0z) Enum.valueOf(g0z.class, str);
    }

    public static g0z[] values() {
        return (g0z[]) e.clone();
    }

    public void c(qxy qxyVar, vi4 vi4Var) {
        if (!vi4Var.t()) {
            qxyVar.h("</");
            qxyVar.p(Rcdata);
        } else {
            qxyVar.d(false);
            qxyVar.k.Y1(String.valueOf(vi4Var.l()));
            qxyVar.h.append(vi4Var.l());
            qxyVar.a(RCDATAEndTagName);
        }
    }
}
