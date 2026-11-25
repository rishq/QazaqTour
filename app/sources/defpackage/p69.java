package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p69 implements s69 {
    public static final p69 c;
    public static final p69 d;
    public static final p69 e;
    public final t69 a;
    public final v2y b = myh.b(new e6(this, 17));

    static {
        t69 t69Var = new t69();
        t69Var.f(jaa.b);
        Unit unit = Unit.a;
        t69Var.a = true;
        new p69(t69Var);
        t69 t69Var2 = new t69();
        t69Var2.b(false);
        Unit unit2 = Unit.a;
        t69Var2.a = true;
        new p69(t69Var2);
        t69 t69Var3 = new t69();
        t69Var3.b(false);
        t69Var3.f(jaa.b);
        Unit unit3 = Unit.a;
        t69Var3.a = true;
        new p69(t69Var3);
        t69 t69Var4 = new t69();
        t69Var4.b(false);
        t69Var4.f(jaa.b);
        t69Var4.c(true);
        Unit unit4 = Unit.a;
        t69Var4.a = true;
        new p69(t69Var4);
        t69 t69Var5 = new t69();
        t69Var5.f(jaa.b);
        fo4 fo4Var = fo4.c;
        t69Var5.k(fo4Var);
        t69Var5.j(h3p.ONLY_NON_SYNTHESIZED);
        Unit unit5 = Unit.a;
        t69Var5.a = true;
        new p69(t69Var5);
        t69 t69Var6 = new t69();
        t69Var6.b(false);
        t69Var6.f(jaa.b);
        t69Var6.k(fo4Var);
        t69Var6.l(true);
        t69Var6.j(h3p.NONE);
        t69Var6.d(true);
        t69Var6.i(true);
        t69Var6.c(true);
        t69Var6.a(true);
        Unit unit6 = Unit.a;
        t69Var6.a = true;
        new p69(t69Var6);
        t69 t69Var7 = new t69();
        t69Var7.f(r69.ALL_EXCEPT_ANNOTATIONS);
        Unit unit7 = Unit.a;
        t69Var7.a = true;
        c = new p69(t69Var7);
        t69 t69Var8 = new t69();
        t69Var8.f(r69.ALL);
        Unit unit8 = Unit.a;
        t69Var8.a = true;
        new p69(t69Var8);
        t69 t69Var9 = new t69();
        t69Var9.k(fo4Var);
        t69Var9.j(h3p.ONLY_NON_SYNTHESIZED);
        Unit unit9 = Unit.a;
        t69Var9.a = true;
        d = new p69(t69Var9);
        t69 t69Var10 = new t69();
        t69Var10.h(true);
        t69Var10.k(fo4.b);
        t69Var10.f(r69.ALL);
        Unit unit10 = Unit.a;
        t69Var10.a = true;
        e = new p69(t69Var10);
        t69 t69Var11 = new t69();
        t69Var11.g(b2t.HTML);
        t69Var11.f(r69.ALL);
        Unit unit11 = Unit.a;
        t69Var11.a = true;
        new p69(t69Var11);
    }

    public p69(t69 t69Var) {
        this.a = t69Var;
    }

    public static void P(StringBuilder sb) {
        int length = sb.length();
        if (length == 0 || sb.charAt(length - 1) != ' ') {
            sb.append(' ');
        }
    }

    public static boolean b0(vmh vmhVar) {
        if (!d0f.n0(vmhVar)) {
            return false;
        }
        List listR = vmhVar.R();
        if ((listR instanceof Collection) && listR.isEmpty()) {
            return true;
        }
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            if (((c410) it.next()).c()) {
                return false;
            }
        }
        return true;
    }

    public static i6l n(xtk xtkVar) {
        if (xtkVar instanceof x9l) {
            return ((x9l) xtkVar).L() == ln4.INTERFACE ? i6l.ABSTRACT : i6l.FINAL;
        }
        eh8 eh8VarH = xtkVar.h();
        x9l x9lVar = eh8VarH instanceof x9l ? (x9l) eh8VarH : null;
        if (x9lVar == null) {
            return i6l.FINAL;
        }
        if (!(xtkVar instanceof fw3)) {
            return i6l.FINAL;
        }
        fw3 fw3Var = (fw3) xtkVar;
        Collection collectionI = fw3Var.i();
        collectionI.getClass();
        if (!collectionI.isEmpty() && x9lVar.k() != i6l.FINAL) {
            return i6l.OPEN;
        }
        if (x9lVar.L() != ln4.INTERFACE || Intrinsics.f(fw3Var.getVisibility(), a79.a)) {
            return i6l.FINAL;
        }
        i6l i6lVarK = fw3Var.k();
        i6l i6lVar = i6l.ABSTRACT;
        return i6lVarK == i6lVar ? i6lVar : i6l.OPEN;
    }

    public final String A(String str) {
        t69 t69Var = this.a;
        int i = o69.a[t69Var.B().ordinal()];
        if (i != 1) {
            if (i != 2) {
                k530.a();
                return null;
            }
            if (!t69Var.n()) {
                return d6e.B("<b>", str, "</b>");
            }
        }
        return str;
    }

    public final void B(fw3 fw3Var, StringBuilder sb) {
        t69 t69Var = this.a;
        if (t69Var.u().contains(r69.MEMBER_KIND) && t69Var.D() && fw3Var.b() != ew3.DECLARATION) {
            sb.append("/*");
            sb.append(c5q.O(fw3Var.b().name()));
            sb.append("*/ ");
        }
    }

    public final void C(xtk xtkVar, StringBuilder sb) {
        F("external", sb, xtkVar.isExternal());
        t69 t69Var = this.a;
        boolean z = false;
        F("expect", sb, t69Var.u().contains(r69.EXPECT) && xtkVar.O());
        if (t69Var.u().contains(r69.ACTUAL) && xtkVar.J()) {
            z = true;
        }
        F("actual", sb, z);
    }

    public final void D(i6l i6lVar, StringBuilder sb, i6l i6lVar2) {
        t69 t69Var = this.a;
        if (((Boolean) t69Var.p.getValue(t69Var, t69.Z[14])).booleanValue() || i6lVar != i6lVar2) {
            F(c5q.O(i6lVar.name()), sb, t69Var.u().contains(r69.MODALITY));
        }
    }

    public final void E(fw3 fw3Var, StringBuilder sb) {
        if (w69.q(fw3Var) && fw3Var.k() == i6l.FINAL) {
            return;
        }
        if (this.a.v() == nqo.RENDER_OVERRIDE && fw3Var.k() == i6l.OPEN && !fw3Var.i().isEmpty()) {
            return;
        }
        i6l i6lVarK = fw3Var.k();
        i6lVarK.getClass();
        D(i6lVarK, sb, n(fw3Var));
    }

    public final void F(String str, StringBuilder sb, boolean z) {
        if (z) {
            sb.append(A(str));
            sb.append(ServerSentEventKt.SPACE);
        }
    }

    public final String G(ckl cklVar, boolean z) {
        cklVar.getClass();
        String strM = m(mcj.g0(cklVar));
        t69 t69Var = this.a;
        return (t69Var.n() && t69Var.B() == b2t.HTML && z) ? d6e.B("<b>", strM, "</b>") : strM;
    }

    public final void H(eh8 eh8Var, StringBuilder sb, boolean z) {
        ckl name = eh8Var.getName();
        name.getClass();
        sb.append(G(name, z));
    }

    public final void I(StringBuilder sb, vmh vmhVar) throws IOException {
        od10 od10VarG0 = vmhVar.g0();
        p0 p0Var = od10VarG0 instanceof p0 ? (p0) od10VarG0 : null;
        if (p0Var == null) {
            J(sb, vmhVar);
            return;
        }
        t69 t69Var = this.a;
        u04 u04Var = t69Var.R;
        dgh[] dghVarArr = t69.Z;
        if (((Boolean) u04Var.getValue(t69Var, dghVarArr[42])).booleanValue()) {
            J(sb, p0Var.q0());
            if (((Boolean) t69Var.S.getValue(t69Var, dghVarArr[43])).booleanValue()) {
                b2t b2tVarB = t69Var.B();
                b2t b2tVar = b2t.HTML;
                if (b2tVarB == b2tVar) {
                    sb.append("<font color=\"808080\"><i>");
                }
                sb.append(" /* ");
                sb.append("from: ");
                J(sb, p0Var.p0());
                sb.append(" */");
                if (t69Var.B() == b2tVar) {
                    sb.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        J(sb, p0Var.p0());
        if (((Boolean) t69Var.Q.getValue(t69Var, dghVarArr[41])).booleanValue()) {
            b2t b2tVarB2 = t69Var.B();
            b2t b2tVar2 = b2t.HTML;
            if (b2tVarB2 == b2tVar2) {
                sb.append("<font color=\"808080\"><i>");
            }
            sb.append(" /* ");
            sb.append("= ");
            J(sb, p0Var.q0());
            sb.append(" */");
            if (t69Var.B() == b2tVar2) {
                sb.append("</i></font>");
            }
        }
    }

    public final void J(StringBuilder sb, vmh vmhVar) throws IOException {
        ckl cklVarQ;
        String strM;
        t69 t69Var = this.a;
        if ((vmhVar instanceof j2i) && t69Var.p()) {
            bcj bcjVar = ((j2i) vmhVar).e;
            if (bcjVar.d == dcj.NOT_COMPUTED || bcjVar.d == dcj.COMPUTING) {
                sb.append("<Not computed yet>");
                return;
            }
        }
        od10 od10VarG0 = vmhVar.g0();
        if (od10VarG0 instanceof zad) {
            sb.append(((zad) od10VarG0).l0(this, this));
            return;
        }
        if (!(od10VarG0 instanceof vcw)) {
            k530.a();
            return;
        }
        vcw vcwVar = (vcw) od10VarG0;
        if (vcwVar.equals(t410.b) || vcwVar.c0() == t410.a.c) {
            sb.append("???");
            return;
        }
        y210 y210VarC0 = vcwVar.c0();
        byte b = 0;
        if ((y210VarC0 instanceof lua) && ((lua) y210VarC0).b == mua.UNINFERRED_TYPE_VARIABLE) {
            if (!((Boolean) t69Var.t.getValue(t69Var, t69.Z[18])).booleanValue()) {
                sb.append("???");
                return;
            }
            y210 y210VarC1 = vcwVar.c0();
            y210VarC1.getClass();
            sb.append(w(((lua) y210VarC1).c[0]));
            return;
        }
        if (hzg.D(vcwVar)) {
            v(sb, vcwVar);
            return;
        }
        if (!b0(vcwVar)) {
            v(sb, vcwVar);
            return;
        }
        int length = sb.length();
        ((p69) this.b.getValue()).q(sb, vcwVar, null);
        boolean z = sb.length() != length;
        vmh vmhVarZ = d0f.Z(vcwVar);
        List listW = d0f.W(vcwVar);
        boolean zI0 = d0f.I0(vcwVar);
        boolean zD0 = vcwVar.d0();
        boolean z2 = zD0 || (z && vmhVarZ != null);
        if (z2) {
            if (zI0) {
                sb.insert(length, CoreConstants.LEFT_PARENTHESIS_CHAR);
            } else {
                if (z) {
                    CharsKt.c(sdx.H(sb));
                    if (sb.charAt(sb.length() - 2) != ')') {
                        sb.insert(sb.length() - 1, "()");
                    }
                }
                sb.append("(");
            }
        }
        F("suspend", sb, zI0);
        if (!listW.isEmpty()) {
            sb.append("context(");
            Iterator it = listW.subList(0, iz4.i(listW)).iterator();
            while (it.hasNext()) {
                I(sb, (vmh) it.next());
                sb.append(", ");
            }
            I(sb, (vmh) CollectionsKt.d0(listW));
            sb.append(") ");
        }
        if (vmhVarZ != null) {
            boolean z3 = (b0(vmhVarZ) && !vmhVarZ.d0()) || d0f.I0(vmhVarZ) || !vmhVarZ.getAnnotations().isEmpty() || (vmhVarZ instanceof kt8);
            if (z3) {
                sb.append("(");
            }
            I(sb, vmhVarZ);
            if (z3) {
                sb.append(")");
            }
            sb.append(".");
        }
        sb.append("(");
        if (!d0f.m0(vcwVar) || vcwVar.R().size() > 1) {
            int i = 0;
            for (c410 c410Var : d0f.f0(vcwVar)) {
                int i2 = i + 1;
                if (i > 0) {
                    sb.append(", ");
                }
                if (((Boolean) t69Var.U.getValue(t69Var, t69.Z[45])).booleanValue()) {
                    vmh vmhVarB = c410Var.b();
                    vmhVarB.getClass();
                    cklVarQ = d0f.Q(vmhVarB);
                } else {
                    cklVarQ = null;
                }
                if (cklVarQ != null) {
                    sb.append(G(cklVarQ, false));
                    sb.append(": ");
                }
                c410Var.getClass();
                StringBuilder sb2 = new StringBuilder();
                CollectionsKt.a0(a.c(c410Var), sb2, ", ", null, null, new m69(this, b), 60);
                sb.append(sb2.toString());
                i = i2;
            }
        } else {
            sb.append("???");
        }
        sb.append(") ");
        int i3 = o69.a[t69Var.B().ordinal()];
        if (i3 == 1) {
            strM = m("->");
        } else {
            if (i3 != 2) {
                k530.a();
                return;
            }
            strM = "&rarr;";
        }
        sb.append(strM);
        sb.append(ServerSentEventKt.SPACE);
        I(sb, d0f.b0(vcwVar));
        if (z2) {
            sb.append(")");
        }
        if (zD0) {
            sb.append(CallerData.NA);
        }
    }

    public final void K(fw3 fw3Var, StringBuilder sb) {
        t69 t69Var = this.a;
        if (!t69Var.u().contains(r69.OVERRIDE) || fw3Var.i().isEmpty() || t69Var.v() == nqo.RENDER_OPEN) {
            return;
        }
        F("override", sb, true);
        if (t69Var.D()) {
            sb.append("/*");
            sb.append(fw3Var.i().size());
            sb.append("*/ ");
        }
    }

    public final void L(StringBuilder sb, vge vgeVar) {
        vge vgeVarX = vgeVar.x();
        if (vgeVarX != null) {
            L(sb, vgeVarX);
            sb.append(CoreConstants.DOT);
            ckl name = vgeVar.k().getName();
            name.getClass();
            sb.append(G(name, false));
        } else {
            y210 y210VarF = vgeVar.k().f();
            y210VarF.getClass();
            sb.append(S(y210VarF));
        }
        sb.append(R(vgeVar.j()));
    }

    public final void M(ekr ekrVar, StringBuilder sb) {
        t69 t69Var = this.a;
        if (!t69Var.A()) {
            if (!t69Var.z()) {
                List listU = ekrVar.U();
                listU.getClass();
                u(sb, listU);
                if (t69Var.u().contains(r69.ANNOTATIONS)) {
                    q(sb, ekrVar, null);
                    fvc fvcVarT = ekrVar.T();
                    if (fvcVarT != null) {
                        q(sb, fvcVarT, vg1.FIELD);
                    }
                    fvc fvcVarF = ekrVar.F();
                    if (fvcVarF != null) {
                        q(sb, fvcVarF, vg1.PROPERTY_DELEGATE_FIELD);
                    }
                    if (t69Var.w() == bkr.NONE) {
                        hkr getter = ekrVar.getGetter();
                        if (getter != null) {
                            q(sb, getter, vg1.PROPERTY_GETTER);
                        }
                        rkr setter = ekrVar.getSetter();
                        if (setter != null) {
                            q(sb, setter, vg1.PROPERTY_SETTER);
                            List listX = setter.x();
                            listX.getClass();
                            lc20 lc20Var = (lc20) CollectionsKt.x0(listX);
                            lc20Var.getClass();
                            q(sb, lc20Var, vg1.SETTER_PARAMETER);
                        }
                    }
                }
                zt8 visibility = ekrVar.getVisibility();
                visibility.getClass();
                Z(visibility, sb);
                F("const", sb, t69Var.u().contains(r69.CONST) && ekrVar.isConst());
                C(ekrVar, sb);
                E(ekrVar, sb);
                K(ekrVar, sb);
                F("lateinit", sb, t69Var.u().contains(r69.LATEINIT) && ekrVar.V());
                B(ekrVar, sb);
            }
            W(ekrVar, sb, false);
            List typeParameters = ekrVar.getTypeParameters();
            typeParameters.getClass();
            V(typeParameters, sb, true);
            N(ekrVar, sb);
        }
        H(ekrVar, sb, true);
        sb.append(": ");
        vmh type = ekrVar.getType();
        type.getClass();
        sb.append(Q(type));
        O(ekrVar, sb);
        z(ekrVar, sb);
        List typeParameters2 = ekrVar.getTypeParameters();
        typeParameters2.getClass();
        a0(sb, typeParameters2);
    }

    public final void N(cw3 cw3Var, StringBuilder sb) {
        e3s e3sVarE = cw3Var.E();
        if (e3sVarE != null) {
            q(sb, e3sVarE, vg1.RECEIVER);
            vmh type = ((awh) e3sVarE).getType();
            type.getClass();
            sb.append(y(type, false));
            sb.append(".");
        }
    }

    public final void O(cw3 cw3Var, StringBuilder sb) {
        e3s e3sVarE;
        t69 t69Var = this.a;
        if (((Boolean) t69Var.F.getValue(t69Var, t69.Z[30])).booleanValue() && (e3sVarE = cw3Var.E()) != null) {
            sb.append(" on ");
            vmh type = ((awh) e3sVarE).getType();
            type.getClass();
            sb.append(Q(type));
        }
    }

    public final String Q(vmh vmhVar) {
        vmhVar.getClass();
        StringBuilder sb = new StringBuilder();
        t69 t69Var = this.a;
        I(sb, (vmh) ((Function1) t69Var.y.getValue(t69Var, t69.Z[23])).invoke(vmhVar));
        return sb.toString();
    }

    public final String R(List list) throws IOException {
        list.getClass();
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m("<"));
        CollectionsKt.a0(list, sb, ", ", null, null, new m69(this, (byte) 0), 60);
        sb.append(m(">"));
        return sb.toString();
    }

    public final String S(y210 y210Var) {
        y210Var.getClass();
        do4 do4VarC = y210Var.C();
        if ((do4VarC instanceof t310) || (do4VarC instanceof x9l) || (do4VarC instanceof b89)) {
            do4VarC.getClass();
            return oua.f(do4VarC) ? do4VarC.f().toString() : this.a.o().b(do4VarC, this);
        }
        if (do4VarC == null) {
            return y210Var instanceof iyg ? ((iyg) y210Var).b(a29.q) : y210Var.toString();
        }
        bwm.v(do4VarC.getClass(), "Unexpected classifier: ");
        return null;
    }

    public final void T(t310 t310Var, StringBuilder sb, boolean z) {
        if (z) {
            sb.append(m("<"));
        }
        if (this.a.D()) {
            sb.append("/*");
            sb.append(t310Var.getIndex());
            sb.append("*/ ");
        }
        F("reified", sb, t310Var.p());
        String label = t310Var.s().getLabel();
        boolean z2 = true;
        F(label, sb, label.length() > 0);
        q(sb, t310Var, null);
        H(t310Var, sb, z);
        int size = t310Var.getUpperBounds().size();
        if ((size > 1 && !z) || size == 1) {
            vmh vmhVar = (vmh) t310Var.getUpperBounds().iterator().next();
            if (vmhVar == null) {
                zkh.a(141);
                throw null;
            }
            if (!zkh.y(vmhVar) || !vmhVar.d0()) {
                sb.append(" : ");
                sb.append(Q(vmhVar));
            }
        } else if (z) {
            for (vmh vmhVar2 : t310Var.getUpperBounds()) {
                if (vmhVar2 == null) {
                    zkh.a(141);
                    throw null;
                }
                if (!zkh.y(vmhVar2) || !vmhVar2.d0()) {
                    if (z2) {
                        sb.append(" : ");
                    } else {
                        sb.append(" & ");
                    }
                    sb.append(Q(vmhVar2));
                    z2 = false;
                }
            }
        }
        if (z) {
            sb.append(m(">"));
        }
    }

    public final void U(StringBuilder sb, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            T((t310) it.next(), sb, false);
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
    }

    public final void V(List list, StringBuilder sb, boolean z) {
        if (this.a.E() || list.isEmpty()) {
            return;
        }
        sb.append(m("<"));
        U(sb, list);
        sb.append(m(">"));
        if (z) {
            sb.append(ServerSentEventKt.SPACE);
        }
    }

    public final void W(qc20 qc20Var, StringBuilder sb, boolean z) {
        if (z || !(qc20Var instanceof lc20)) {
            sb.append(A(qc20Var.C() ? "var" : "val"));
            sb.append(ServerSentEventKt.SPACE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0068  */
    public final void X(lc20 lc20Var, boolean z, StringBuilder sb, boolean z2) {
        boolean z3;
        if (z2) {
            sb.append(A("value-parameter"));
            sb.append(ServerSentEventKt.SPACE);
        }
        t69 t69Var = this.a;
        if (t69Var.D()) {
            sb.append("/*");
            sb.append(lc20Var.getIndex());
            sb.append("*/ ");
        }
        q(sb, lc20Var, null);
        F("crossinline", sb, lc20Var.x0());
        F("noinline", sb, lc20Var.y0());
        u04 u04Var = t69Var.r;
        dgh[] dghVarArr = t69.Z;
        if (((Boolean) u04Var.getValue(t69Var, dghVarArr[16])).booleanValue()) {
            cw3 cw3VarU0 = lc20Var.h();
            zm4 zm4Var = cw3VarU0 instanceof zm4 ? (zm4) cw3VarU0 : null;
            if (zm4Var == null || !zm4Var.F) {
                z3 = false;
            } else {
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3) {
            F("actual", sb, ((Boolean) t69Var.s.getValue(t69Var, dghVarArr[17])).booleanValue());
        }
        vmh type = lc20Var.getType();
        type.getClass();
        vmh vmhVarW0 = lc20Var.w0();
        vmh vmhVar = vmhVarW0 == null ? type : vmhVarW0;
        F("vararg", sb, vmhVarW0 != null);
        if (z3 || (z2 && !t69Var.A())) {
            W(lc20Var, sb, z3);
        }
        if (z) {
            H(lc20Var, sb, z2);
            sb.append(": ");
        }
        sb.append(Q(vmhVar));
        z(lc20Var, sb);
        if (t69Var.D() && vmhVarW0 != null) {
            sb.append(" /*");
            sb.append(Q(type));
            sb.append("*/");
        }
        if (t69Var.q() != null) {
            if (t69Var.p() ? lc20Var.t0() : y69.a(lc20Var)) {
                StringBuilder sb2 = new StringBuilder(" = ");
                Function1 function1Q = t69Var.q();
                function1Q.getClass();
                sb2.append((String) function1Q.invoke(lc20Var));
                sb.append(sb2.toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    public final void Y(Collection collection, boolean z, StringBuilder sb) {
        boolean z2;
        t69 t69Var = this.a;
        int i = o69.b[((h3p) t69Var.E.getValue(t69Var, t69.Z[29])).ordinal()];
        if (i == 1) {
            z2 = true;
        } else {
            if (i != 2) {
                if (i != 3) {
                    k530.a();
                    return;
                }
            } else if (!z) {
                z2 = true;
            }
            z2 = false;
        }
        int size = collection.size();
        t69Var.C().getClass();
        sb.getClass();
        sb.append("(");
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            lc20 lc20Var = (lc20) it.next();
            t69Var.C().getClass();
            lc20Var.getClass();
            X(lc20Var, z2, sb, false);
            t69Var.C().getClass();
            if (i2 != size - 1) {
                sb.append(", ");
            }
            i2 = i3;
        }
        t69Var.C().getClass();
        sb.append(")");
    }

    public final boolean Z(zt8 zt8Var, StringBuilder sb) {
        t69 t69Var = this.a;
        if (!t69Var.u().contains(r69.VISIBILITY)) {
            return false;
        }
        if (((Boolean) t69Var.n.getValue(t69Var, t69.Z[12])).booleanValue()) {
            zt8Var = a79.g(zt8Var.a.c());
        }
        if (!t69Var.x() && Intrinsics.f(zt8Var, a79.l)) {
            return false;
        }
        sb.append(A(zt8Var.a.b()));
        sb.append(ServerSentEventKt.SPACE);
        return true;
    }

    @Override // defpackage.s69
    public final void a(boolean z) {
        this.a.a(true);
    }

    public final void a0(StringBuilder sb, List list) {
        if (this.a.E()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t310 t310Var = (t310) it.next();
            List upperBounds = t310Var.getUpperBounds();
            upperBounds.getClass();
            for (vmh vmhVar : CollectionsKt.Q(1, upperBounds)) {
                StringBuilder sb2 = new StringBuilder();
                ckl name = t310Var.getName();
                name.getClass();
                sb2.append(G(name, false));
                sb2.append(" : ");
                vmhVar.getClass();
                sb2.append(Q(vmhVar));
                arrayList.add(sb2.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append(ServerSentEventKt.SPACE);
        sb.append(A("where"));
        sb.append(ServerSentEventKt.SPACE);
        CollectionsKt.a0(arrayList, sb, ", ", null, null, null, 124);
    }

    @Override // defpackage.s69
    public final void b(boolean z) {
        this.a.b(false);
    }

    @Override // defpackage.s69
    public final void c(boolean z) {
        this.a.c(true);
    }

    @Override // defpackage.s69
    public final void d(boolean z) {
        this.a.d(true);
    }

    @Override // defpackage.s69
    public final ag1 e() {
        return this.a.e();
    }

    @Override // defpackage.s69
    public final void f(Set set) {
        set.getClass();
        this.a.f(set);
    }

    @Override // defpackage.s69
    public final void g(b2t b2tVar) {
        b2tVar.getClass();
        this.a.g(b2tVar);
    }

    @Override // defpackage.s69
    public final void h(boolean z) {
        this.a.h(true);
    }

    @Override // defpackage.s69
    public final void i(boolean z) {
        this.a.i(true);
    }

    @Override // defpackage.s69
    public final void j(h3p h3pVar) {
        h3pVar.getClass();
        this.a.j(h3pVar);
    }

    @Override // defpackage.s69
    public final void k(fo4 fo4Var) {
        this.a.k(fo4Var);
    }

    @Override // defpackage.s69
    public final void l(boolean z) {
        this.a.l(true);
    }

    public final String m(String str) {
        return this.a.B().escape(str);
    }

    public final String o(eh8 eh8Var) {
        eh8 eh8VarH;
        String str;
        StringBuilder sb = new StringBuilder();
        eh8Var.Q(new un8((Object) this, (byte) 4), sb);
        t69 t69Var = this.a;
        u04 u04Var = t69Var.c;
        dgh[] dghVarArr = t69.Z;
        if (((Boolean) u04Var.getValue(t69Var, dghVarArr[1])).booleanValue() && !(eh8Var instanceof nro) && !(eh8Var instanceof l1i) && (eh8VarH = eh8Var.h()) != null && !(eh8VarH instanceof z9l)) {
            sb.append(ServerSentEventKt.SPACE);
            int i = o69.a[t69Var.B().ordinal()];
            if (i == 1) {
                str = "defined in";
            } else {
                if (i != 2) {
                    k530.a();
                    return null;
                }
                str = "<i>defined in</i>";
            }
            sb.append(str);
            sb.append(ServerSentEventKt.SPACE);
            fvd fvdVarF = w69.f(eh8VarH);
            fvdVarF.getClass();
            sb.append(fvdVarF.c() ? "root package" : m(jq6.Y(fvd.f(fvdVarF))));
            if (((Boolean) t69Var.d.getValue(t69Var, dghVarArr[2])).booleanValue() && (eh8VarH instanceof nro) && (eh8Var instanceof gh8)) {
                ((gh8) eh8Var).c().getClass();
            }
        }
        return sb.toString();
    }

    public final String p(hg1 hg1Var, vg1 vg1Var) throws IOException {
        zm4 zm4VarJ0;
        List listX;
        hg1Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append('@');
        if (vg1Var != null) {
            sb.append(vg1Var.getRenderName() + CoreConstants.COLON_CHAR);
        }
        vmh type = hg1Var.getType();
        sb.append(Q(type));
        t69 t69Var = this.a;
        if (khg.n0(t69Var)) {
            Map mapD = hg1Var.d();
            List list = null;
            x9l x9lVarD = ((Boolean) t69Var.I.getValue(t69Var, t69.Z[33])).booleanValue() ? y69.d(hg1Var) : null;
            if (x9lVarD != null && (zm4VarJ0 = x9lVarD.j0()) != null && (listX = zm4VarJ0.x()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listX) {
                    if (((lc20) obj).t0()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((lc20) it.next()).getName());
                }
                list = arrayList2;
            }
            if (list == null) {
                list = y9a.b;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (!mapD.containsKey((ckl) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((ckl) it2.next()).b() + " = ...");
            }
            Set<Map.Entry> setEntrySet = mapD.entrySet();
            ArrayList arrayList5 = new ArrayList(jz4.q(10, setEntrySet));
            for (Map.Entry entry : setEntrySet) {
                ckl cklVar = (ckl) entry.getKey();
                z66 z66Var = (z66) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cklVar.b());
                sb2.append(" = ");
                sb2.append(!list.contains(cklVar) ? t(z66Var) : "...");
                arrayList5.add(sb2.toString());
            }
            List listA0 = CollectionsKt.A0(CollectionsKt.s0(arrayList4, arrayList5));
            if (khg.o0(t69Var) || !listA0.isEmpty()) {
                CollectionsKt.a0(listA0, sb, ", ", "(", ")", null, SyslogConstants.LOG_ALERT);
            }
        }
        if (t69Var.D() && (hzg.D(type) || (type.c0().C() instanceof u6n))) {
            sb.append(" /* annotation class not found */");
        }
        return sb.toString();
    }

    public final void q(StringBuilder sb, bf1 bf1Var, vg1 vg1Var) {
        t69 t69Var = this.a;
        if (t69Var.u().contains(r69.ANNOTATIONS)) {
            Set setS = bf1Var instanceof vmh ? t69Var.s() : (Set) t69Var.K.getValue(t69Var, t69.Z[35]);
            Function1 function1 = (Function1) t69Var.M.getValue(t69Var, t69.Z[37]);
            for (hg1 hg1Var : bf1Var.getAnnotations()) {
                if (!CollectionsKt.O(hg1Var.e(), setS) && !Intrinsics.f(hg1Var.e(), j2x.r) && (function1 == null || ((Boolean) function1.invoke(hg1Var)).booleanValue())) {
                    sb.append(p(hg1Var, vg1Var));
                    if (((Boolean) t69Var.J.getValue(t69Var, t69.Z[34])).booleanValue()) {
                        sb.append('\n');
                    } else {
                        sb.append(ServerSentEventKt.SPACE);
                    }
                }
            }
        }
    }

    public final void s(eo4 eo4Var, StringBuilder sb) {
        List listK = eo4Var.K();
        listK.getClass();
        List parameters = eo4Var.f().getParameters();
        parameters.getClass();
        if (this.a.D() && eo4Var.g() && parameters.size() > listK.size()) {
            sb.append(" /*captured type parameters: ");
            U(sb, parameters.subList(listK.size(), parameters.size()));
            sb.append("*/");
        }
    }

    public final String t(z66 z66Var) {
        t69 t69Var = this.a;
        Function1 function1 = (Function1) t69Var.v.getValue(t69Var, t69.Z[20]);
        if (function1 != null) {
            return (String) function1.invoke(z66Var);
        }
        if (z66Var instanceof p52) {
            Iterable iterable = (Iterable) ((p52) z66Var).b();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strT = t((z66) it.next());
                if (strT != null) {
                    arrayList.add(strT);
                }
            }
            return CollectionsKt.b0(arrayList, ", ", "{", "}", null, 56);
        }
        if (z66Var instanceof xg1) {
            return StringsKt.Y("@", p((hg1) ((xg1) z66Var).b(), null));
        }
        if (!(z66Var instanceof oeh)) {
            return z66Var.toString();
        }
        neh nehVar = (neh) ((oeh) z66Var).b();
        if (nehVar instanceof leh) {
            return ((leh) nehVar).a() + "::class";
        }
        if (!(nehVar instanceof meh)) {
            k530.a();
            return null;
        }
        meh mehVar = (meh) nehVar;
        String strD = mehVar.b().a().a.a;
        int iA = mehVar.a();
        for (int i = 0; i < iA; i++) {
            strD = fbu.d('>', "kotlin.Array<", strD);
        }
        return d6e.m(strD, "::class");
    }

    public final void u(StringBuilder sb, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb.append("context(");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            vmh type = ((awh) ((e3s) it.next())).getType();
            type.getClass();
            sb.append(y(type, true));
            if (i == iz4.i(list)) {
                sb.append(") ");
            } else {
                sb.append(", ");
            }
            i = i2;
        }
    }

    public final void v(StringBuilder sb, vcw vcwVar) {
        q(sb, vcwVar, null);
        if (hzg.D(vcwVar)) {
            boolean zP = z7j.P(vcwVar);
            t69 t69Var = this.a;
            if (zP && ((Boolean) t69Var.W.getValue(t69Var, t69.Z[47])).booleanValue()) {
                oua ouaVar = oua.a;
                z7j.P(vcwVar);
                y210 y210VarC0 = vcwVar.c0();
                y210VarC0.getClass();
                sb.append(w(((lua) y210VarC0).c[0]));
            } else {
                if (!(vcwVar instanceof jua) || ((Boolean) t69Var.Y.getValue(t69Var, t69.Z[49])).booleanValue()) {
                    sb.append(vcwVar.c0().toString());
                } else {
                    sb.append(((jua) vcwVar).i);
                }
                sb.append(R(vcwVar.R()));
            }
        } else {
            y210 y210VarC1 = vcwVar.c0();
            do4 do4VarC = vcwVar.c0().C();
            vge vgeVarA = pny.a(vcwVar, do4VarC instanceof eo4 ? (eo4) do4VarC : null, 0);
            if (vgeVarA == null) {
                sb.append(S(y210VarC1));
                sb.append(R(vcwVar.R()));
            } else {
                L(sb, vgeVarA);
            }
            Unit unit = Unit.a;
        }
        if (vcwVar.d0()) {
            sb.append(CallerData.NA);
        }
        if (vcwVar instanceof kt8) {
            sb.append(" & Any");
        }
    }

    public final String w(String str) {
        int i = o69.a[this.a.B().ordinal()];
        if (i == 1) {
            return str;
        }
        if (i == 2) {
            return d6e.B("<font color=red><b>", str, "</b></font>");
        }
        k530.a();
        return null;
    }

    public final String x(String str, String str2, zkh zkhVar) {
        str.getClass();
        str2.getClass();
        zkhVar.getClass();
        byte b = 0;
        if (jq6.s0(str, str2)) {
            return c.t(str2, "(", false) ? d6e.B("(", str, ")!") : str.concat("!");
        }
        String strX = jq6.X(str, str2, new l69(this, zkhVar, b), new l69(this, zkhVar, (byte) 1), new vi7(this));
        if (strX != null) {
            return strX;
        }
        return "(" + str + CallerDataConverter.DEFAULT_RANGE_DELIMITER + str2 + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public final String y(vmh vmhVar, boolean z) {
        String strQ = Q(vmhVar);
        return ((!b0(vmhVar) || t410.e(vmhVar)) && !(vmhVar instanceof kt8) && (!z || vmhVar.getAnnotations().isEmpty())) ? strQ : fbu.d(CoreConstants.RIGHT_PARENTHESIS_CHAR, "(", strQ);
    }

    public final void z(qc20 qc20Var, StringBuilder sb) {
        z66 z66VarP;
        String strT;
        t69 t69Var = this.a;
        if (!((Boolean) t69Var.u.getValue(t69Var, t69.Z[19])).booleanValue() || (z66VarP = qc20Var.P()) == null || (strT = t(z66VarP)) == null) {
            return;
        }
        sb.append(" = ");
        sb.append(m(strT));
    }
}
