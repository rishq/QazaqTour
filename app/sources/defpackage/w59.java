package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class w59 extends t49 implements ios {
    public final cfh i;
    public final String j;
    public final String k;
    public final Object l;
    public final xvh m;
    public final mos n;
    public static final /* synthetic */ dgh[] p = {new lkr(w59.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", 0)};
    public static final fv5 o = new fv5();
    public static final Object q = new Object();

    public w59(cfh cfhVar, String str, String str2, ekr ekrVar, Object obj, beh behVar) {
        super(behVar);
        this.i = cfhVar;
        this.j = str;
        this.k = str2;
        this.l = obj;
        this.m = myh.a(f2i.PUBLICATION, new h59(this, (byte) 0));
        this.n = oo3.N(ekrVar, new h59(this, (byte) 1));
    }

    @Override // defpackage.dos
    public final cfh B() {
        return this.i;
    }

    @Override // defpackage.dos
    public final Object F() {
        return this.l;
    }

    @Override // defpackage.t49
    public final b69 H() {
        vmh returnType = I().getReturnType();
        returnType.getClass();
        return new b69(returnType, vzd.w(this) ? null : new h59(this, (byte) 2), false);
    }

    public final Member J() {
        if (!I().t()) {
            return null;
        }
        jn4 jn4Var = peu.a;
        hvo hvoVarB = peu.b(I());
        if (hvoVarB instanceof zch) {
            zch zchVar = (zch) hvoVarB;
            dkl dklVar = zchVar.o;
            hdh hdhVar = zchVar.n;
            if ((hdhVar.c & 16) == 16) {
                fdh fdhVar = hdhVar.h;
                int i = fdhVar.c;
                if ((i & 1) != 1 || (i & 2) != 2) {
                    return null;
                }
                return this.i.M(dklVar.getString(fdhVar.d), dklVar.getString(fdhVar.e));
            }
        }
        return w();
    }

    @Override // defpackage.t49
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final ekr I() {
        dgh dghVar = p[0];
        Object objInvoke = this.n.invoke();
        objInvoke.getClass();
        return (ekr) objInvoke;
    }

    public abstract k59 L();

    public final boolean equals(Object obj) {
        ios iosVarC = xa20.c(obj);
        return iosVarC != null && Intrinsics.f(this.i, iosVarC.B()) && Intrinsics.f(this.j, iosVarC.getName()) && Intrinsics.f(this.k, iosVarC.getSignature()) && Intrinsics.f(this.l, iosVarC.F());
    }

    @Override // defpackage.klh
    public final GenericDeclaration findJavaDeclaration() {
        return oie.v(this.i, this.k);
    }

    @Override // defpackage.aeh
    public final String getName() {
        return this.j;
    }

    @Override // defpackage.ios
    public final String getSignature() {
        return this.k;
    }

    public final int hashCode() {
        return this.k.hashCode() + fbu.a(this.i.hashCode() * 31, 31, this.j);
    }

    @Override // defpackage.dgh
    public final boolean isConst() {
        return I().isConst();
    }

    @Override // defpackage.dgh
    public final boolean isLateinit() {
        return I().V();
    }

    @Override // defpackage.aeh, defpackage.dfh
    public final boolean isSuspend() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        e3o.m(sb, this);
        sb.append(this instanceof ofh ? "var " : "val ");
        e3o.o(sb, this);
        e3o.n(this.j, sb);
        sb.append(": ");
        sb.append(e3o.H(getReturnType(), false));
        return sb.toString();
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return L().v();
    }

    @Override // defpackage.ios
    public final Field w() {
        return (Field) this.m.getValue();
    }

    @Override // defpackage.dos
    public final yw3 x() {
        L().getClass();
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w59(cfh cfhVar, String str, String str2, Object obj) {
        this(cfhVar, str, str2, null, obj, beh.k);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w59(cfh cfhVar, ekr ekrVar, beh behVar) {
        cfhVar.getClass();
        ekrVar.getClass();
        behVar.getClass();
        String strB = ekrVar.getName().b();
        strB.getClass();
        this(cfhVar, strB, peu.b(ekrVar).q(), ekrVar, hw3.NO_RECEIVER, behVar);
    }
}
