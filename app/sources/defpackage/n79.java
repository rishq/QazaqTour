package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n79 extends l1 implements eh8 {
    public final flr f;
    public final mb3 g;
    public final ysw h;
    public final jn4 i;
    public final i6l j;
    public final zt8 k;
    public final ln4 l;
    public final iu m;
    public final kuk n;
    public final l79 o;
    public final hxu p;
    public final q3y q;
    public final eh8 r;
    public final acj s;
    public final bcj t;
    public final acj u;
    public final enr v;
    public final zg1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n79(iu iuVar, flr flrVar, dkl dklVar, mb3 mb3Var, ysw yswVar) {
        ln4 ln4Var;
        q3y q3yVar;
        super(((b79) iuVar.a).a, szr.u(dklVar, flrVar.f).f());
        iuVar.getClass();
        flrVar.getClass();
        dklVar.getClass();
        mb3Var.getClass();
        yswVar.getClass();
        this.f = flrVar;
        this.g = mb3Var;
        this.h = yswVar;
        this.i = szr.u(dklVar, flrVar.f);
        this.j = hct.A((zlr) m6d.e.d(flrVar.e));
        this.k = szr.s((dnr) m6d.d.d(flrVar.e));
        elr elrVar = (elr) m6d.f.d(flrVar.e);
        switch (elrVar == null ? -1 : jnr.b[elrVar.ordinal()]) {
            case 1:
                ln4Var = ln4.CLASS;
                break;
            case 2:
                ln4Var = ln4.INTERFACE;
                break;
            case 3:
                ln4Var = ln4.ENUM_CLASS;
                break;
            case 4:
                ln4Var = ln4.ENUM_ENTRY;
                break;
            case 5:
                ln4Var = ln4.ANNOTATION_CLASS;
                break;
            case 6:
            case 7:
                ln4Var = ln4.OBJECT;
                break;
            default:
                ln4Var = ln4.CLASS;
                break;
        }
        ln4 ln4Var2 = ln4Var;
        this.l = ln4Var2;
        List list = flrVar.h;
        list.getClass();
        vmr vmrVar = flrVar.B;
        vmrVar.getClass();
        p410 p410Var = new p410(vmrVar);
        of20 of20Var = of20.b;
        cnr cnrVar = flrVar.D;
        cnrVar.getClass();
        iu iuVarB = iuVar.b(this, list, dklVar, p410Var, bty.a(cnrVar), mb3Var);
        b79 b79Var = (b79) iuVarB.a;
        fcj fcjVar = b79Var.a;
        this.m = iuVarB;
        boolean zBooleanValue = m6d.m.d(flrVar.e).booleanValue();
        kuk k79Var = new k79(this);
        ln4 ln4Var3 = ln4.ENUM_CLASS;
        byte b = 0;
        if (ln4Var2 == ln4Var3) {
            boolean z = zBooleanValue || Intrinsics.f(b79Var.s.n(), Boolean.TRUE);
            String strB = getName().b();
            strB.getClass();
            k79Var = oo3.G(strB, w52.r(new kuk[]{k79Var, new a7x(fcjVar, this, z)}));
        }
        this.n = k79Var;
        this.o = new l79(this);
        ug5 ug5Var = hxu.d;
        ((b1n) b79Var.q).getClass();
        m79 m79Var = new m79(1, this, j79.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lkotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;)V", 0, (byte) 0);
        ug5Var.getClass();
        fcjVar.getClass();
        this.p = new hxu(this, fcjVar, m79Var);
        if (ln4Var2 == ln4Var3) {
            q3yVar = new q3y();
            q3yVar.e = this;
            List list2 = this.f.u;
            list2.getClass();
            List list3 = list2;
            int iA = rjk.a(jz4.q(10, list3));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
            for (Object obj : list3) {
                linkedHashMap.put(szr.y((dkl) this.m.b, ((slr) obj).e), obj);
            }
            q3yVar.b = linkedHashMap;
            n79 n79Var = (n79) q3yVar.e;
            q3yVar.c = ((b79) n79Var.m.a).a.c(new z5(q3yVar, n79Var, (byte) 6));
            fcj fcjVar2 = ((b79) ((n79) q3yVar.e).m.a).a;
            e6 e6Var = new e6(q3yVar, (byte) 19);
            fcjVar2.getClass();
            q3yVar.d = new bcj(fcjVar2, e6Var);
        } else {
            q3yVar = null;
        }
        this.q = q3yVar;
        eh8 eh8Var = (eh8) iuVar.c;
        this.r = eh8Var;
        this.s = new acj(fcjVar, new f79(this, b));
        this.t = new bcj(fcjVar, new f79(this, (byte) 1));
        new acj(fcjVar, new f79(this, (byte) 2));
        this.u = new acj(fcjVar, new f79(this, (byte) 3));
        dkl dklVar2 = (dkl) iuVarB.b;
        p410 p410Var2 = (p410) iuVarB.d;
        n79 n79Var2 = eh8Var instanceof n79 ? (n79) eh8Var : null;
        this.v = new enr(flrVar, dklVar2, p410Var2, yswVar, n79Var2 != null ? n79Var2.v : null);
        this.w = !m6d.c.d(flrVar.e).booleanValue() ? ofj.d : new g5n(fcjVar, new f79(this, (byte) 4));
    }

    @Override // defpackage.x9l
    public final List D() {
        iu iuVar = this.m;
        List listD = c8j.D(this.f, (p410) iuVar.d);
        ArrayList arrayList = new ArrayList(jz4.q(10, listD));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(new awh(f0(), new vi6(this, ((d310) iuVar.h).g((pmr) it.next()), (ckl) null), ofj.d));
        }
        return arrayList;
    }

    @Override // defpackage.xtk
    public final boolean J() {
        return false;
    }

    @Override // defpackage.x9l, defpackage.eo4
    public final List K() {
        return ((d310) this.m.h).b();
    }

    @Override // defpackage.x9l
    public final ln4 L() {
        return this.l;
    }

    @Override // defpackage.xtk
    public final boolean O() {
        return m6d.j.d(this.f.e).booleanValue();
    }

    @Override // defpackage.gh8
    public final ysw c() {
        return this.h;
    }

    @Override // defpackage.x9l
    public final kuk d0() {
        return this.n;
    }

    @Override // defpackage.do4
    public final y210 f() {
        return this.o;
    }

    @Override // defpackage.eo4
    public final boolean g() {
        return m6d.g.d(this.f.e).booleanValue();
    }

    @Override // defpackage.bf1
    public final zg1 getAnnotations() {
        return this.w;
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final zt8 getVisibility() {
        return this.k;
    }

    @Override // defpackage.eh8
    public final eh8 h() {
        return this.r;
    }

    @Override // defpackage.x9l
    public final kuk i0(bnh bnhVar) {
        hxu hxuVar = this.p;
        l1 l1Var = hxuVar.a;
        int i = y69.a;
        w69.c(l1Var).getClass();
        return (kuk) bb20.V(hxuVar.c, hxu.e[0]);
    }

    @Override // defpackage.xtk
    public final boolean isExternal() {
        return m6d.i.d(this.f.e).booleanValue();
    }

    @Override // defpackage.x9l
    public final boolean isInline() {
        if (!m6d.k.d(this.f.e).booleanValue()) {
            return false;
        }
        mb3 mb3Var = this.g;
        int i = mb3Var.b;
        if (i >= 1) {
            if (i > 1) {
                return false;
            }
            int i2 = mb3Var.c;
            if (i2 >= 4 && (i2 > 4 || mb3Var.d > 1)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.x9l
    public final zm4 j0() {
        return (zm4) this.s.invoke();
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final i6l k() {
        return this.j;
    }

    @Override // defpackage.x9l
    public final zb20 k0() {
        return (zb20) this.u.invoke();
    }

    @Override // defpackage.x9l
    public final Collection l() {
        return (Collection) this.t.invoke();
    }

    @Override // defpackage.x9l
    public final boolean l0() {
        return m6d.f.d(this.f.e) == elr.COMPANION_OBJECT;
    }

    @Override // defpackage.x9l
    public final boolean m0() {
        return m6d.h.d(this.f.e).booleanValue();
    }

    @Override // defpackage.x9l
    public final boolean n0() {
        return m6d.l.d(this.f.e).booleanValue();
    }

    @Override // defpackage.x9l
    public final boolean o0() {
        return m6d.k.d(this.f.e).booleanValue() && this.g.a(1, 4, 2);
    }

    public final j79 r0() {
        ((b1n) ((b79) this.m.a).q).getClass();
        hxu hxuVar = this.p;
        hxuVar.getClass();
        l1 l1Var = hxuVar.a;
        int i = y69.a;
        w69.c(l1Var).getClass();
        return (j79) ((kuk) bb20.V(hxuVar.c, hxu.e[0]));
    }

    public final vcw s0(ckl cklVar) {
        Iterator it = r0().d(cklVar, y3n.FROM_DESERIALIZATION).iterator();
        boolean z = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            ekr ekrVar = (ekr) next;
            if (ekrVar.E() == null && ekrVar.U().isEmpty()) {
                if (!z) {
                    z = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        ekr ekrVar2 = (ekr) obj;
        return (vcw) (ekrVar2 != null ? ekrVar2.getType() : null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("deserialized ");
        sb.append(O() ? "expect " : "");
        sb.append("class ");
        sb.append(getName());
        return sb.toString();
    }
}
