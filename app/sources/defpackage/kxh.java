package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kxh extends dn4 {
    public static final Set x = w52.a0(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});
    public final opv h;
    public final kns i;
    public final x9l j;
    public final opv k;
    public final v2y l;
    public final ln4 m;
    public final i6l n;
    public final dp20 o;
    public final boolean p;
    public final jxh q;
    public final oxh r;
    public final hxu s;
    public final qmg t;
    public final dyh u;
    public final hxh v;
    public final bcj w;

    /* JADX WARN: Illegal instructions before constructor call */
    public kxh(opv opvVar, eh8 eh8Var, f5h f5hVar, x9l x9lVar) throws IllegalAccessException, InvocationTargetException {
        i6l i6lVar;
        opvVar.getClass();
        eh8Var.getClass();
        f5hVar.getClass();
        kns knsVar = (kns) f5hVar;
        super((fcj) ((b00) opvVar.b).a, eh8Var, knsVar.f(), jy9.J(knsVar));
        this.h = opvVar;
        this.i = knsVar;
        this.j = x9lVar;
        opv opvVarC = cn1.C(opvVar, this, knsVar, 4);
        this.k = opvVarC;
        fcj fcjVar = (fcj) ((b00) opvVarC.b).a;
        this.l = myh.b(new ixh(this, (byte) 0));
        Class cls = knsVar.a;
        this.m = cls.isAnnotation() ? ln4.ANNOTATION_CLASS : cls.isInterface() ? ln4.INTERFACE : cls.isEnum() ? ln4.ENUM_CLASS : ln4.CLASS;
        byte b = 1;
        if (cls.isAnnotation() || cls.isEnum()) {
            i6lVar = i6l.FINAL;
        } else {
            g6l g6lVar = i6l.Companion;
            Boolean boolZ = nw4.z(cls);
            boolean zBooleanValue = boolZ != null ? boolZ.booleanValue() : false;
            Boolean boolZ2 = nw4.z(cls);
            boolean z = (boolZ2 != null ? boolZ2.booleanValue() : false) || Modifier.isAbstract(cls.getModifiers()) || cls.isInterface();
            boolean zIsFinal = Modifier.isFinal(cls.getModifiers());
            g6lVar.getClass();
            i6lVar = zBooleanValue ? i6l.SEALED : z ? i6l.ABSTRACT : !zIsFinal ? i6l.OPEN : i6l.FINAL;
        }
        this.n = i6lVar;
        int modifiers = cls.getModifiers();
        this.o = Modifier.isPublic(modifiers) ? xo20.c : Modifier.isPrivate(modifiers) ? uo20.c : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? i7h.c : h7h.c : g7h.c;
        this.p = (knsVar.g() == null || Modifier.isStatic(cls.getModifiers())) ? false : true;
        this.q = new jxh(this);
        oxh oxhVar = new oxh(opvVarC, this, knsVar, x9lVar != null, null);
        this.r = oxhVar;
        ug5 ug5Var = hxu.d;
        c1 c1Var = new c1(this, (byte) 18);
        ug5Var.getClass();
        this.s = new hxu(this, fcjVar, c1Var);
        this.t = new qmg(oxhVar);
        this.u = new dyh(opvVarC, knsVar, this);
        this.v = o41.R(opvVarC, knsVar);
        this.w = new bcj(fcjVar, new ixh(this, b));
    }

    @Override // defpackage.xtk
    public final boolean J() {
        return false;
    }

    @Override // defpackage.x9l, defpackage.eo4
    public final List K() {
        return (List) this.w.invoke();
    }

    @Override // defpackage.x9l
    public final ln4 L() {
        return this.m;
    }

    @Override // defpackage.xtk
    public final boolean O() {
        return false;
    }

    @Override // defpackage.x9l
    public final kuk d0() {
        return this.u;
    }

    @Override // defpackage.do4
    public final y210 f() {
        return this.q;
    }

    @Override // defpackage.eo4
    public final boolean g() {
        return this.p;
    }

    @Override // defpackage.l1, defpackage.x9l
    public final kuk g0() {
        return this.t;
    }

    @Override // defpackage.bf1
    public final zg1 getAnnotations() {
        return this.v;
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final zt8 getVisibility() {
        z69 z69Var = a79.a;
        dp20 dp20Var = this.o;
        if (!Intrinsics.f(dp20Var, z69Var) || this.i.g() != null) {
            return qri.Y(dp20Var);
        }
        l5h l5hVar = m5h.a;
        l5hVar.getClass();
        return l5hVar;
    }

    @Override // defpackage.x9l
    public final kuk h0() {
        return (oxh) super.h0();
    }

    @Override // defpackage.x9l
    public final kuk i0(bnh bnhVar) {
        hxu hxuVar = this.s;
        l1 l1Var = hxuVar.a;
        int i = y69.a;
        w69.c(l1Var).getClass();
        return (oxh) ((kuk) bb20.V(hxuVar.c, hxu.e[0]));
    }

    @Override // defpackage.x9l
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.x9l
    public final zm4 j0() {
        return null;
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final i6l k() {
        return this.n;
    }

    @Override // defpackage.x9l
    public final zb20 k0() {
        return null;
    }

    @Override // defpackage.x9l
    public final boolean l0() {
        return false;
    }

    @Override // defpackage.x9l
    public final boolean m0() {
        return false;
    }

    @Override // defpackage.x9l
    public final boolean n0() {
        return false;
    }

    @Override // defpackage.x9l
    public final boolean o0() {
        return false;
    }

    @Override // defpackage.x9l
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public final List l() {
        return (List) this.r.q.invoke();
    }

    public final List s0() {
        return (List) this.l.getValue();
    }

    public final oxh t0() {
        return (oxh) super.h0();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Lazy Java class ");
        int i = y69.a;
        fvd fvdVarF = w69.f(this);
        fvdVarF.getClass();
        sb.append(fvdVarF);
        return sb.toString();
    }
}
