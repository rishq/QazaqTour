package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ieh extends cfh implements klh, ceh, lgh, z210 {
    public static final HashSet e;
    public final Class c;
    public final xvh d = myh.a(f2i.PUBLICATION, new deh(this, 0));

    static {
        LinkedHashSet linkedHashSetA = uww.a();
        HashSet hashSet = new HashSet();
        Iterator it = linkedHashSetA.iterator();
        while (it.hasNext()) {
            hashSet.add(((jn4) it.next()).a().a.toString());
        }
        e = hashSet;
    }

    public ieh(Class cls) {
        this.c = cls;
    }

    public static fn4 Y(jn4 jn4Var, neu neuVar) {
        b79 b79Var = neuVar.a;
        baa baaVar = new baa(b79Var.b, jn4Var.a);
        ckl cklVarF = jn4Var.f();
        i6l i6lVar = i6l.FINAL;
        ln4 ln4Var = ln4.CLASS;
        List listC = a.c(b79Var.b.d().k("Any").H());
        fcj fcjVar = b79Var.a;
        fn4 fn4Var = new fn4(baaVar, cklVarF, i6lVar, ln4Var, listC, fcjVar);
        fn4Var.r0(new o4e(fn4Var, fcjVar), jaa.b, null);
        return fn4Var;
    }

    @Override // defpackage.ceh
    public final String A() {
        mos mosVar = ((geh) this.d.getValue()).f;
        dgh dghVar = geh.u[2];
        return (String) mosVar.invoke();
    }

    @Override // defpackage.cfh
    public final Collection O() {
        Collection collectionL = b0().l();
        collectionL.getClass();
        return collectionL;
    }

    @Override // defpackage.cfh
    public final Collection P() {
        xjh xjhVarC0 = c0();
        Collection collectionD = xjhVarC0 != null ? xjhVarC0.d() : null;
        if (collectionD == null) {
            collectionD = y9a.b;
        }
        return collectionD;
    }

    @Override // defpackage.cfh
    public final Collection Q(ckl cklVar) {
        kuk kukVarW = b0().H().w();
        y3n y3nVar = y3n.FROM_REFLECTION;
        Collection collectionB = kukVarW.b(cklVar, y3nVar);
        kuk kukVarD0 = b0().d0();
        kukVarD0.getClass();
        return CollectionsKt.s0(collectionB, kukVarD0.b(cklVar, y3nVar));
    }

    @Override // defpackage.cfh
    public final ekr R(int i) {
        x9l x9lVarB0 = b0();
        n79 n79Var = x9lVarB0 instanceof n79 ? (n79) x9lVarB0 : null;
        if (n79Var != null) {
            flr flrVar = n79Var.f;
            uhe uheVar = ndh.h;
            uheVar.getClass();
            emr emrVar = (emr) z7j.L(flrVar, uheVar, i);
            if (emrVar != null) {
                f4j f4jVar = new f4j(this);
                iu iuVar = n79Var.m;
                return (ekr) xa20.g(this.c, f4jVar, emrVar, (dkl) iuVar.b, (p410) iuVar.d, n79Var.g, d1.f);
            }
        }
        return null;
    }

    @Override // defpackage.cfh
    public final lkh S(int i) {
        xjh xjhVarC0 = c0();
        if (xjhVarC0 != null) {
            return (lkh) CollectionsKt.W(i, iym.B(xjhVarC0));
        }
        return null;
    }

    @Override // defpackage.cfh
    public final Collection U(ckl cklVar) {
        kuk kukVarW = b0().H().w();
        y3n y3nVar = y3n.FROM_REFLECTION;
        Collection collectionD = kukVarW.d(cklVar, y3nVar);
        kuk kukVarD0 = b0().d0();
        kukVarD0.getClass();
        return CollectionsKt.s0(collectionD, kukVarD0.d(cklVar, y3nVar));
    }

    public final jn4 Z() {
        l5r primitiveType;
        jn4 jn4Var = peu.a;
        Class cls = this.c;
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            componentType.getClass();
            primitiveType = componentType.isPrimitive() ? vch.get(componentType.getSimpleName()).getPrimitiveType() : null;
            return primitiveType != null ? new jn4(k2x.k, primitiveType.getArrayTypeName()) : oie.L(j2x.g.i());
        }
        if (cls.equals(Void.TYPE)) {
            return peu.a;
        }
        primitiveType = cls.isPrimitive() ? vch.get(cls.getSimpleName()).getPrimitiveType() : null;
        if (primitiveType != null) {
            return new jn4(k2x.k, primitiveType.getTypeName());
        }
        jn4 jn4VarA = zms.a(cls);
        if (!jn4VarA.c) {
            String str = v6h.a;
            jn4 jn4VarF = v6h.f(jn4VarA.a());
            if (jn4VarF != null) {
                return jn4VarF;
            }
        }
        return jn4VarA;
    }

    public final kn4 a0() {
        kn4 kn4VarA;
        xjh xjhVarC0 = c0();
        if (xjhVarC0 != null && (kn4VarA = nb2.a(xjhVarC0)) != null) {
            return kn4VarA;
        }
        Class cls = this.c;
        if (cls.isAnnotation()) {
            return kn4.ANNOTATION_CLASS;
        }
        if (cls.isInterface()) {
            return kn4.INTERFACE;
        }
        if (cls.isEnum()) {
            return kn4.ENUM_CLASS;
        }
        return cls.getSuperclass().isEnum() ? kn4.ENUM_ENTRY : kn4.CLASS;
    }

    public final x9l b0() {
        return ((geh) this.d.getValue()).b();
    }

    @Override // defpackage.ceh
    public final List c() {
        mos mosVar = ((geh) this.d.getValue()).m;
        dgh dghVar = geh.u[8];
        Object objInvoke = mosVar.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    public final xjh c0() {
        return ((geh) this.d.getValue()).c();
    }

    public final h6l d0() {
        h6l h6lVarB;
        xjh xjhVarC0 = c0();
        if (xjhVarC0 != null && (h6lVarB = nb2.b(xjhVarC0)) != null) {
            return h6lVarB;
        }
        Class cls = this.c;
        if (cls.isAnnotation() || cls.isEnum()) {
            return h6l.FINAL;
        }
        if (Intrinsics.f(nw4.z(cls), Boolean.TRUE)) {
            return h6l.SEALED;
        }
        if (Modifier.isAbstract(cls.getModifiers())) {
            return h6l.ABSTRACT;
        }
        return !Modifier.isFinal(cls.getModifiers()) ? h6l.OPEN : h6l.FINAL;
    }

    @Override // defpackage.ceh
    public final Collection e() {
        mos mosVar = ((geh) this.d.getValue()).i;
        dgh dghVar = geh.u[5];
        Object objInvoke = mosVar.invoke();
        objInvoke.getClass();
        return (Collection) objInvoke;
    }

    public final boolean e0() {
        return ((Boolean) ((geh) this.d.getValue()).p.getValue()).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ieh) && vbh.F(this).equals(vbh.F((ceh) obj));
    }

    @Override // defpackage.klh
    public final GenericDeclaration findJavaDeclaration() {
        return this.c;
    }

    @Override // defpackage.ceh
    public final boolean g() {
        xjh xjhVarC0 = c0();
        if (xjhVarC0 != null) {
            return nb2.d(xjhVarC0);
        }
        Class cls = this.c;
        return (cls.getDeclaringClass() == null || Modifier.isStatic(cls.getModifiers())) ? false : true;
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        mos mosVar = ((geh) this.d.getValue()).e;
        dgh dghVar = geh.u[1];
        Object objInvoke = mosVar.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    @Override // defpackage.ceh, defpackage.lgh
    public final List getTypeParameters() {
        mos mosVar = ((geh) this.d.getValue()).k;
        dgh dghVar = geh.u[6];
        Object objInvoke = mosVar.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    @Override // defpackage.ceh
    public final Collection h() {
        mos mosVar = ((geh) this.d.getValue()).h;
        dgh dghVar = geh.u[4];
        Object objInvoke = mosVar.invoke();
        objInvoke.getClass();
        return (Collection) objInvoke;
    }

    @Override // defpackage.ceh
    public final int hashCode() {
        return vbh.F(this).hashCode();
    }

    @Override // defpackage.ceh
    public final List i() {
        mos mosVar = ((geh) this.d.getValue()).n;
        dgh dghVar = geh.u[9];
        Object objInvoke = mosVar.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    @Override // defpackage.ceh
    public final Object j() {
        return ((geh) this.d.getValue()).j.getValue();
    }

    @Override // defpackage.ceh
    public final boolean l() {
        xjh xjhVarC0 = c0();
        return (xjhVarC0 != null ? nb2.a(xjhVarC0) : null) == kn4.COMPANION_OBJECT;
    }

    @Override // defpackage.ceh
    public final boolean m() {
        return d0() == h6l.SEALED;
    }

    @Override // defpackage.ceh
    public final boolean q(Object obj) {
        Map map = zms.d;
        Class cls = this.c;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return p310.f(num.intValue(), obj);
        }
        Class clsE = zms.e(cls);
        if (clsE != null) {
            cls = clsE;
        }
        return cls.isInstance(obj);
    }

    @Override // defpackage.ceh
    public final Collection r() {
        mos mosVar = ((geh) this.d.getValue()).r;
        dgh dghVar = geh.u[11];
        Object objInvoke = mosVar.invoke();
        objInvoke.getClass();
        return (Collection) objInvoke;
    }

    @Override // defpackage.ym4
    public final Class s() {
        return this.c;
    }

    @Override // defpackage.ceh
    public final String t() {
        mos mosVar = ((geh) this.d.getValue()).g;
        dgh dghVar = geh.u[3];
        return (String) mosVar.invoke();
    }

    public final String toString() {
        jn4 jn4VarZ = Z();
        evd evdVar = jn4VarZ.a;
        return "class ".concat((evdVar.a.c() ? "" : u.o(new StringBuilder(), evdVar.a.a, CoreConstants.DOT)).concat(c.r(jn4VarZ.b.a.a, CoreConstants.DOT, CoreConstants.DOLLAR)));
    }

    @Override // defpackage.ceh
    public final boolean z() {
        xjh xjhVarC0 = c0();
        return xjhVarC0 != null && nb2.e(xjhVarC0);
    }
}
