package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class e2i extends x9l {
    public final x9l b;
    public final m410 c;
    public m410 d;
    public ArrayList e;
    public ArrayList f;
    public sn4 g;

    public e2i(x9l x9lVar, m410 m410Var) {
        this.b = x9lVar;
        this.c = m410Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    public static /* synthetic */ void p0(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10 || i == 13 || i == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10 || i == 13 || i == 23) ? 3 : 2];
        if (i == 2) {
            objArr[0] = "typeArguments";
        } else if (i == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i == 8) {
            objArr[0] = "typeArguments";
        } else if (i == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[1] = "getKind";
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                objArr[1] = "getModality";
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[1] = "getVisibility";
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10) {
            objArr[2] = "getMemberScope";
        } else if (i == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 5 && i != 6 && i != 8 && i != 10 && i != 13 && i != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // defpackage.x9l
    public final List D() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        p0(17);
        throw null;
    }

    @Override // defpackage.x9l, defpackage.do4
    public final vcw H() {
        t210 t210VarI;
        List listD = t410.d(f().getParameters());
        zg1 annotations = getAnnotations();
        if (annotations.isEmpty()) {
            t210.c.getClass();
            t210VarI = t210.d;
        } else {
            z930 z930Var = t210.c;
            List listC = a.c(new ch1(annotations));
            z930Var.getClass();
            t210VarI = z930.i(listC);
        }
        return isg.a0(h0(), t210VarI, f(), listD, false);
    }

    @Override // defpackage.xtk
    public final boolean J() {
        return this.b.J();
    }

    @Override // defpackage.x9l, defpackage.eo4
    public final List K() {
        q0();
        ArrayList arrayList = this.f;
        if (arrayList != null) {
            return arrayList;
        }
        p0(30);
        throw null;
    }

    @Override // defpackage.x9l
    public final ln4 L() {
        ln4 ln4VarL = this.b.L();
        if (ln4VarL != null) {
            return ln4VarL;
        }
        p0(25);
        throw null;
    }

    @Override // defpackage.xtk
    public final boolean O() {
        return this.b.O();
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.k(this, obj);
    }

    @Override // defpackage.x9l
    public final kuk R(i410 i410Var) {
        y69.h(w69.c(this));
        return a0(i410Var, bnh.k);
    }

    @Override // defpackage.x9l
    public final kuk a0(i410 i410Var, bnh bnhVar) {
        kuk kukVarA0 = this.b.a0(i410Var, bnhVar);
        if (!this.c.a.e()) {
            return new unx(kukVarA0, q0());
        }
        if (kukVarA0 != null) {
            return kukVarA0;
        }
        p0(7);
        throw null;
    }

    @Override // defpackage.gh8
    public final ysw c() {
        return ysw.P0;
    }

    @Override // defpackage.eh8, defpackage.cw3
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final x9l q0() {
        x9l x9lVarQ0 = this.b.q0();
        if (x9lVarQ0 != null) {
            return x9lVarQ0;
        }
        p0(21);
        throw null;
    }

    @Override // defpackage.x9l
    public final kuk d0() {
        kuk kukVarD0 = this.b.d0();
        if (kukVarD0 != null) {
            return kukVarD0;
        }
        p0(15);
        throw null;
    }

    @Override // defpackage.tnx
    public final gh8 e(m410 m410Var) {
        if (m410Var != null) {
            i410 i410Var = m410Var.a;
            return i410Var.e() ? this : new e2i(this, m410.e(i410Var, q0().a));
        }
        p0(23);
        throw null;
    }

    @Override // defpackage.do4
    public final y210 f() {
        y210 y210VarF = this.b.f();
        if (this.c.a.e()) {
            if (y210VarF != null) {
                return y210VarF;
            }
            p0(0);
            throw null;
        }
        sn4 sn4Var = this.g;
        if (sn4Var != null) {
            return sn4Var;
        }
        m410 m410VarQ0 = q0();
        Collection collectionC = y210VarF.c();
        ArrayList arrayList = new ArrayList(collectionC.size());
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            arrayList.add(m410VarQ0.h((vmh) it.next(), sc20.INVARIANT));
        }
        sn4 sn4Var2 = new sn4(this, this.e, arrayList, fcj.e);
        this.g = sn4Var2;
        return sn4Var2;
    }

    @Override // defpackage.eo4
    public final boolean g() {
        return this.b.g();
    }

    @Override // defpackage.x9l
    public final kuk g0() {
        kuk kukVarG0 = this.b.g0();
        if (kukVarG0 != null) {
            return kukVarG0;
        }
        p0(28);
        throw null;
    }

    @Override // defpackage.bf1
    public final zg1 getAnnotations() {
        zg1 annotations = this.b.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        p0(19);
        throw null;
    }

    @Override // defpackage.eh8
    public final ckl getName() {
        ckl name = this.b.getName();
        if (name != null) {
            return name;
        }
        p0(20);
        throw null;
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final zt8 getVisibility() {
        zt8 visibility = this.b.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        p0(27);
        throw null;
    }

    @Override // defpackage.eh8
    public final eh8 h() {
        eh8 eh8VarH = this.b.h();
        if (eh8VarH != null) {
            return eh8VarH;
        }
        p0(22);
        throw null;
    }

    @Override // defpackage.x9l
    public final kuk h0() {
        y69.h(w69.c(this.b));
        return i0(bnh.k);
    }

    @Override // defpackage.x9l
    public final kuk i0(bnh bnhVar) {
        kuk kukVarI0 = this.b.i0(bnhVar);
        if (!this.c.a.e()) {
            return new unx(kukVarI0, q0());
        }
        if (kukVarI0 != null) {
            return kukVarI0;
        }
        p0(14);
        throw null;
    }

    @Override // defpackage.xtk
    public final boolean isExternal() {
        return this.b.isExternal();
    }

    @Override // defpackage.x9l
    public final boolean isInline() {
        return this.b.isInline();
    }

    @Override // defpackage.x9l
    public final zm4 j0() {
        return this.b.j0();
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final i6l k() {
        i6l i6lVarK = this.b.k();
        if (i6lVarK != null) {
            return i6lVarK;
        }
        p0(26);
        throw null;
    }

    @Override // defpackage.x9l
    public final zb20 k0() {
        zb20 zb20VarK0 = this.b.k0();
        ArrayList arrayList = null;
        if (zb20VarK0 == null) {
            return null;
        }
        boolean z = zb20VarK0 instanceof kmg;
        m410 m410Var = this.c;
        if (z) {
            kmg kmgVar = (kmg) zb20VarK0;
            ckl cklVar = kmgVar.a;
            vcw vcwVar = (vcw) kmgVar.b;
            if (vcwVar != null && !m410Var.a.e()) {
                vcwVar = (vcw) q0().h(vcwVar, sc20.INVARIANT);
            }
            return new kmg(cklVar, vcwVar);
        }
        if (!(zb20VarK0 instanceof d3e)) {
            k530.a();
            return null;
        }
        List list = ((d3e) zb20VarK0).a;
        if (list != null) {
            List<Pair> list2 = list;
            arrayList = new ArrayList(jz4.q(10, list2));
            for (Pair pair : list2) {
                ckl cklVar2 = (ckl) pair.b;
                vcw vcwVar2 = (vcw) ((cut) pair.c);
                if (vcwVar2 != null && !m410Var.a.e()) {
                    vcwVar2 = (vcw) q0().h(vcwVar2, sc20.INVARIANT);
                }
                arrayList.add(new Pair(cklVar2, vcwVar2));
            }
        }
        return new d3e(arrayList);
    }

    @Override // defpackage.x9l
    public final Collection l() {
        Collection<zm4> collectionL = this.b.l();
        ArrayList arrayList = new ArrayList(collectionL.size());
        for (zm4 zm4Var : collectionL) {
            zm4Var.getClass();
            r4e r4eVarW0 = zm4Var.w0(m410.b);
            r4eVarW0.f = zm4Var.q0();
            r4eVarW0.A(zm4Var.k());
            r4eVarW0.l(zm4Var.getVisibility());
            r4eVarW0.J(zm4Var.b());
            r4eVarW0.n = false;
            arrayList.add(((zm4) r4eVarW0.y.t0(r4eVarW0)).e(q0()));
        }
        return arrayList;
    }

    @Override // defpackage.x9l
    public final boolean l0() {
        return this.b.l0();
    }

    @Override // defpackage.x9l
    public final boolean m0() {
        return this.b.m0();
    }

    @Override // defpackage.x9l
    public final boolean n0() {
        return this.b.n0();
    }

    @Override // defpackage.x9l
    public final boolean o0() {
        return this.b.o0();
    }

    public final m410 q0() {
        if (this.d == null) {
            m410 m410Var = this.c;
            if (m410Var.a.e()) {
                this.d = m410Var;
            } else {
                List parameters = this.b.f().getParameters();
                ArrayList arrayList = new ArrayList(parameters.size());
                this.e = arrayList;
                this.d = keh.r0(parameters, m410Var.a, this, arrayList);
                ArrayList arrayList2 = this.e;
                arrayList2.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (!((t310) obj).G()) {
                        arrayList3.add(obj);
                    }
                }
                this.f = arrayList3;
            }
        }
        return this.d;
    }
}
