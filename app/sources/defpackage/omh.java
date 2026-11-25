package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class omh extends plh implements ios {
    public final cfh d;
    public final String e;
    public final Object f;
    public final lkh g;
    public final xvh h;
    public final xvh i;
    public final xvh j;
    public final xvh k;
    public final xvh l;
    public final xvh m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public omh(cfh cfhVar, String str, Object obj, lkh lkhVar, beh behVar) {
        super(behVar);
        cfhVar.getClass();
        str.getClass();
        lkhVar.getClass();
        behVar.getClass();
        this.d = cfhVar;
        this.e = str;
        this.f = obj;
        this.g = lkhVar;
        f2i f2iVar = f2i.PUBLICATION;
        this.h = myh.a(f2iVar, new dmh(this, (byte) 0));
        this.i = myh.a(f2iVar, new dmh(this, (byte) 1));
        this.j = myh.a(f2iVar, new dmh(this, (byte) 2));
        this.k = myh.a(f2iVar, new dmh(this, (byte) 3));
        this.l = myh.a(f2iVar, new dmh(this, (byte) 4));
        this.m = myh.a(f2iVar, new dmh(this, (byte) 5));
    }

    @Override // defpackage.dos
    public final cfh B() {
        return this.d;
    }

    public final Member E() {
        dgh[] dghVarArr = nb2.a;
        lkh lkhVar = this.g;
        lkhVar.getClass();
        if (!nb2.u.p(lkhVar, nb2.a[42])) {
            return null;
        }
        och ochVar = uwm.z(lkhVar).f;
        if (ochVar == null) {
            return w();
        }
        return this.d.M(ochVar.f, ochVar.g);
    }

    @Override // defpackage.dos
    public final Object F() {
        return this.f;
    }

    public abstract fmh H();

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        return (List) this.i.getValue();
    }

    public final boolean equals(Object obj) {
        ios iosVarC = xa20.c(obj);
        return iosVarC != null && Intrinsics.f(this.d, iosVarC.B()) && Intrinsics.f(this.g.b, iosVarC.getName()) && Intrinsics.f(this.e, iosVarC.getSignature()) && Intrinsics.f(this.f, iosVarC.F());
    }

    @Override // defpackage.klh
    public final GenericDeclaration findJavaDeclaration() {
        return oie.v(this.d, this.e);
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        Annotation[] annotations;
        List listX;
        boolean zW = vzd.w(this);
        lkh lkhVar = this.g;
        cfh cfhVar = this.d;
        if (zW || cfhVar.s().isAnnotation()) {
            ArrayList arrayList = lkhVar.m;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(wv7.K((cjh) it.next(), zms.d(cfhVar.s())));
            }
            return arrayList2;
        }
        if (!(cfhVar instanceof tfh)) {
            StringBuilder sb = new StringBuilder("Annotations are only supported for top-level properties for now: ");
            sb.append(cfhVar);
            ktg.m(sb, lkhVar.b, this.e);
            return null;
        }
        lkhVar.getClass();
        och ochVar = uwm.z(lkhVar).e;
        if (ochVar == null) {
            return y9a.b;
        }
        Method methodM = cfhVar.M(ochVar.f, ochVar.g);
        if (methodM != null && (annotations = methodM.getAnnotations()) != null && (listX = w52.X(annotations)) != null) {
            return xa20.t(listX);
        }
        ktg.o(this, "No synthetic method found: ");
        return null;
    }

    @Override // defpackage.aeh
    public final String getName() {
        return this.g.b;
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return (List) this.j.getValue();
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return (fgh) this.k.getValue();
    }

    @Override // defpackage.ios
    public final String getSignature() {
        return this.e;
    }

    @Override // defpackage.aeh, defpackage.lgh
    public final List getTypeParameters() {
        return ((a410) this.l.getValue()).a;
    }

    @Override // defpackage.aeh
    public final sgh getVisibility() {
        return wv7.S(nb2.c(this.g));
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(this.d.hashCode() * 31, 31, this.g.b);
    }

    @Override // defpackage.dgh
    public final boolean isConst() {
        dgh[] dghVarArr = nb2.a;
        lkh lkhVar = this.g;
        lkhVar.getClass();
        return nb2.s.p(lkhVar, nb2.a[38]);
    }

    @Override // defpackage.dgh
    public final boolean isLateinit() {
        dgh[] dghVarArr = nb2.a;
        lkh lkhVar = this.g;
        lkhVar.getClass();
        return nb2.t.p(lkhVar, nb2.a[39]);
    }

    @Override // defpackage.aeh, defpackage.dfh
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.dos
    public final h6l k() {
        dgh[] dghVarArr = nb2.a;
        lkh lkhVar = this.g;
        lkhVar.getClass();
        return (h6l) nb2.q.q(lkhVar, nb2.a[35]);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        e3o.m(sb, this);
        sb.append(this instanceof ofh ? "var " : "val ");
        e3o.o(sb, this);
        e3o.n(this.g.b, sb);
        sb.append(": ");
        sb.append(e3o.H(getReturnType(), false));
        return sb.toString();
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return H().v();
    }

    @Override // defpackage.ios
    public final Field w() {
        return (Field) this.m.getValue();
    }

    @Override // defpackage.dos
    public final yw3 x() {
        H().getClass();
        return null;
    }
}
