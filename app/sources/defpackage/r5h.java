package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class r5h extends eos implements zfh, ios {
    public static final Method i;
    public final ieh d;
    public final wra e;
    public final xvh f;
    public final q5h g;
    public final xvh h;

    static {
        evd evdVar = xa20.a;
        Method[] declaredMethods = zms.d(Unit.class).loadClass("kotlin.enums.EnumEntriesKt").getDeclaredMethods();
        declaredMethods.getClass();
        Method method = null;
        boolean z = false;
        for (Method method2 : declaredMethods) {
            if (Intrinsics.f(method2.getName(), "enumEntries")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                parameterTypes.getClass();
                Class cls = (Class) w52.N(parameterTypes);
                if (cls != null && cls.isArray() && Intrinsics.f(cls.getComponentType(), Enum.class)) {
                    if (z) {
                        k530.l("Array contains more than one matching element.");
                        return;
                    } else {
                        z = true;
                        method = method2;
                    }
                }
            }
        }
        if (!z) {
            wg3.r("Array contains no element matching the predicate.");
        } else {
            method.getClass();
            i = method;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5h(ieh iehVar) throws IllegalAccessException, InvocationTargetException {
        super(beh.k);
        iehVar.getClass();
        this.d = iehVar;
        Object objInvoke = i.invoke(null, vbh.E(iehVar).getEnumConstants());
        objInvoke.getClass();
        this.e = (wra) objInvoke;
        f2i f2iVar = f2i.PUBLICATION;
        this.f = myh.a(f2iVar, new o5h(this, (byte) 0));
        this.g = new q5h(this);
        this.h = myh.a(f2iVar, new o5h(this, (byte) 1));
    }

    @Override // defpackage.dos
    public final cfh B() {
        return this.d;
    }

    @Override // defpackage.dos
    public final Object F() {
        return null;
    }

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        return y9a.b;
    }

    public final boolean equals(Object obj) {
        ios iosVarC = xa20.c(obj);
        return iosVarC != null && Intrinsics.f(this.d, iosVarC.B()) && "entries".equals(iosVarC.getName()) && "getEntries()Lkotlin/enums/EnumEntries;".equals(iosVarC.getSignature()) && Intrinsics.f(null, iosVarC.F());
    }

    @Override // defpackage.klh
    public final GenericDeclaration findJavaDeclaration() {
        return oie.v(this.d, "getEntries()Lkotlin/enums/EnumEntries;");
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        return y9a.b;
    }

    @Override // defpackage.zfh
    public final Object getDelegate() {
        return null;
    }

    @Override // defpackage.dgh
    public final yfh getGetter() {
        return (yfh) this.h.getValue();
    }

    @Override // defpackage.aeh
    public final String getName() {
        return "entries";
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return y9a.b;
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return (fgh) this.f.getValue();
    }

    @Override // defpackage.ios
    public final String getSignature() {
        return "getEntries()Lkotlin/enums/EnumEntries;";
    }

    @Override // defpackage.aeh, defpackage.lgh
    public final List getTypeParameters() {
        return y9a.b;
    }

    @Override // defpackage.aeh
    public final sgh getVisibility() {
        return sgh.PUBLIC;
    }

    public final int hashCode() {
        return (((this.d.hashCode() * 31) - 1591573360) * 31) - 2087422618;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.e;
    }

    @Override // defpackage.dgh
    public final boolean isConst() {
        return false;
    }

    @Override // defpackage.dgh
    public final boolean isLateinit() {
        return false;
    }

    @Override // defpackage.aeh, defpackage.dfh
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.dos
    public final h6l k() {
        return h6l.FINAL;
    }

    @Override // defpackage.dos
    public final boolean p() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        e3o.m(sb, this);
        sb.append(this instanceof ofh ? "var " : "val ");
        e3o.o(sb, this);
        e3o.n("entries", sb);
        sb.append(": ");
        sb.append(e3o.H(getReturnType(), false));
        return sb.toString();
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return this.g;
    }

    @Override // defpackage.ios
    public final Field w() {
        return null;
    }

    @Override // defpackage.dos
    public final yw3 x() {
        return null;
    }

    @Override // defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new r5h(this.d);
    }
}
