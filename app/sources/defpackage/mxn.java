package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class mxn implements Function1 {
    public final /* synthetic */ byte b;
    public static final mxn c = new mxn(0);
    public static final mxn d = new mxn(1);
    public static final mxn e = new mxn(2);
    public static final mxn f = new mxn(3);
    public static final mxn g = new mxn(4);
    public static final mxn h = new mxn(5);
    public static final mxn i = new mxn(6);
    public static final mxn j = new mxn(7);
    public static final mxn k = new mxn(8);
    public static final mxn l = new mxn(9);
    public static final mxn m = new mxn(10);
    public static final mxn n = new mxn(11);
    public static final mxn o = new mxn(12);
    public static final mxn p = new mxn(HttpConstants.CR);
    public static final mxn q = new mxn(14);
    public static final mxn r = new mxn(15);
    public static final mxn s = new mxn(16);
    public static final mxn t = new mxn(17);
    public static final mxn u = new mxn(18);
    public static final mxn v = new mxn(19);
    public static final mxn w = new mxn(20);
    public static final mxn x = new mxn(21);
    public static final mxn y = new mxn(22);
    public static final mxn z = new mxn(23);
    public static final mxn A = new mxn(24);
    public static final mxn B = new mxn(25);
    public static final mxn C = new mxn(26);
    public static final mxn D = new mxn(27);
    public static final mxn E = new mxn(28);
    public static final mxn F = new mxn(29);

    public /* synthetic */ mxn(byte b) {
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        vcw vcwVarH;
        od10 od10VarU;
        vmh returnType;
        jn4 jn4VarF;
        vmh returnType2;
        boolean zO = false;
        switch (this.b) {
            case 0:
                ool oolVar = (ool) obj;
                oolVar.getClass();
                oolVar.h = tos.a.b(xwn.class);
                oolVar.f = false;
                oolVar.a(-1);
                Unit unit = Unit.a;
                oolVar.f = true;
                oolVar.g = false;
                return Unit.a;
            case 1:
                ool oolVar2 = (ool) obj;
                oolVar2.getClass();
                oolVar2.h = tos.a.b(rwn.class);
                oolVar2.f = false;
                oolVar2.a(-1);
                Unit unit2 = Unit.a;
                oolVar2.f = true;
                oolVar2.g = false;
                return Unit.a;
            case 2:
                ool oolVar3 = (ool) obj;
                oolVar3.getClass();
                oolVar3.h = tos.a.b(mwn.class);
                oolVar3.f = false;
                oolVar3.a(-1);
                Unit unit3 = Unit.a;
                oolVar3.f = true;
                oolVar3.g = false;
                return Unit.a;
            case 3:
                ool oolVar4 = (ool) obj;
                oolVar4.getClass();
                oolVar4.h = tos.a.b(mwn.class);
                oolVar4.f = false;
                oolVar4.a(-1);
                Unit unit4 = Unit.a;
                oolVar4.f = true;
                oolVar4.g = false;
                return Unit.a;
            case 4:
                ool oolVar5 = (ool) obj;
                oolVar5.getClass();
                oolVar5.h = tos.a.b(uwn.class);
                oolVar5.f = false;
                oolVar5.a(-1);
                Unit unit5 = Unit.a;
                oolVar5.f = true;
                oolVar5.g = false;
                return Unit.a;
            case 5:
                q4e q4eVar = (q4e) obj;
                List list = tao.a;
                q4eVar.getClass();
                List listX = q4eVar.x();
                listX.getClass();
                lc20 lc20Var = (lc20) CollectionsKt.f0(listX);
                if (lc20Var == null || y69.a(lc20Var) || lc20Var.l != null) {
                    return "last parameter should not have a default value or be a vararg";
                }
                return null;
            case 6:
                q4e q4eVar2 = (q4e) obj;
                List list2 = tao.a;
                q4eVar2.getClass();
                eh8 eh8VarH = q4eVar2.h();
                eh8VarH.getClass();
                if (eh8VarH instanceof x9l) {
                    ckl cklVar = zkh.e;
                    if (zkh.b((x9l) eh8VarH, j2x.a)) {
                        return null;
                    }
                }
                Collection collectionI = q4eVar2.i();
                collectionI.getClass();
                Collection collection = collectionI;
                if (!collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        eh8 eh8VarH2 = ((q4e) it.next()).h();
                        eh8VarH2.getClass();
                        if (eh8VarH2 instanceof x9l) {
                            ckl cklVar2 = zkh.e;
                            if (zkh.b((x9l) eh8VarH2, j2x.a)) {
                                return null;
                            }
                        }
                    }
                }
                eh8 eh8VarH3 = q4eVar2.h();
                x9l x9lVar = eh8VarH3 instanceof x9l ? (x9l) eh8VarH3 : null;
                if (x9lVar != null) {
                    if (!lmg.a(x9lVar)) {
                        x9lVar = null;
                    }
                    if (x9lVar != null && (vcwVarH = x9lVar.H()) != null && (od10VarU = z7j.U(vcwVarH)) != null && (returnType = q4eVar2.getReturnType()) != null && Intrinsics.f(((fh8) q4eVar2).getName(), uao.d)) {
                        ckl cklVar3 = zkh.e;
                        if ((zkh.C(returnType, j2x.h) || zkh.F(returnType)) && q4eVar2.x().size() == 1) {
                            vmh type = ((lc20) q4eVar2.x().get(0)).getType();
                            type.getClass();
                            if (Intrinsics.f(z7j.U(type), od10VarU) && q4eVar2.U().isEmpty() && q4eVar2.E() == null) {
                                return null;
                            }
                        }
                    }
                }
                StringBuilder sb = new StringBuilder("must override ''equals()'' in Any");
                eh8 eh8VarH4 = q4eVar2.h();
                eh8VarH4.getClass();
                if (lmg.a(eh8VarH4)) {
                    p69 p69Var = p69.d;
                    eh8 eh8VarH5 = q4eVar2.h();
                    eh8VarH5.getClass();
                    vcw vcwVarH2 = ((x9l) eh8VarH5).H();
                    vcwVarH2.getClass();
                    sb.append(" or define ''equals(other: " + p69Var.Q(z7j.U(vcwVarH2)) + "): Boolean''");
                }
                return sb.toString();
            case 7:
                q4e q4eVar3 = (q4e) obj;
                List list3 = tao.a;
                q4eVar3.getClass();
                e3s e3sVarA = q4eVar3.A();
                if (e3sVarA == null) {
                    e3sVarA = q4eVar3.E();
                }
                if (e3sVarA != null) {
                    vmh returnType3 = q4eVar3.getReturnType();
                    if (returnType3 != null ? z7j.O(returnType3, ((awh) e3sVarA).getType()) : false) {
                        return null;
                    }
                    f3s value = e3sVarA.getValue();
                    value.getClass();
                    if (value instanceof sgg) {
                        x9l x9lVar2 = ((sgg) value).b;
                        if (x9lVar2.O() && (jn4VarF = y69.f(x9lVar2)) != null) {
                            z9l z9lVarC = w69.c(x9lVar2);
                            z9lVarC.getClass();
                            do4 do4VarU = vbh.u(z9lVarC, jn4VarF);
                            b89 b89Var = do4VarU instanceof b89 ? (b89) do4VarU : null;
                            if (b89Var != null && (returnType2 = q4eVar3.getReturnType()) != null) {
                                zO = z7j.O(returnType2, b89Var.r0());
                            }
                        }
                    }
                    if (zO) {
                        return null;
                    }
                }
                return "receiver must be a supertype of the return type";
            case 8:
                nro nroVar = (nro) obj;
                nroVar.getClass();
                return ((oro) nroVar).g;
            case 9:
                return obj.toString();
            case 10:
                String str = (String) obj;
                str.getClass();
                return "(raw) ".concat(str);
            case 11:
                ParameterizedType parameterizedType = (ParameterizedType) obj;
                List list4 = zms.a;
                parameterizedType.getClass();
                Type ownerType = parameterizedType.getOwnerType();
                if (ownerType instanceof ParameterizedType) {
                    return (ParameterizedType) ownerType;
                }
                return null;
            case 12:
                ParameterizedType parameterizedType2 = (ParameterizedType) obj;
                List list5 = zms.a;
                parameterizedType2.getClass();
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                actualTypeArguments.getClass();
                return w52.s(actualTypeArguments);
            case 13:
                return Boolean.valueOf(((Class) obj).getSimpleName().length() == 0);
            case 14:
                String simpleName = ((Class) obj).getSimpleName();
                if (!ckl.f(simpleName)) {
                    simpleName = null;
                }
                if (simpleName != null) {
                    return ckl.e(simpleName);
                }
                return null;
            case 15:
                vfh vfhVar = (vfh) obj;
                vfhVar.getClass();
                String name = vfhVar.getName();
                if (name == null) {
                    name = "_";
                }
                return name + ": " + vfhVar.getType();
            case 16:
                vfh vfhVar2 = (vfh) obj;
                vfhVar2.getClass();
                return e3o.H(vfhVar2.getType(), false);
            case 17:
                vfh vfhVar3 = (vfh) obj;
                vfhVar3.getClass();
                return e3o.H(vfhVar3.getType(), false);
            case 18:
                ckl cklVar4 = (ckl) obj;
                cklVar4.getClass();
                return mcj.g0(cklVar4);
            case 19:
                String str2 = (String) obj;
                str2.getClass();
                return str2;
            case 20:
                zkh zkhVar = (zkh) obj;
                ldt ldtVar = ldt.c;
                zkhVar.getClass();
                return zkhVar.t(l5r.BOOLEAN);
            case 21:
                zkh zkhVar2 = (zkh) obj;
                mdt mdtVar = mdt.c;
                zkhVar2.getClass();
                return zkhVar2.t(l5r.INT);
            case 22:
                zkh zkhVar3 = (zkh) obj;
                ndt ndtVar = ndt.c;
                zkhVar3.getClass();
                return zkhVar3.x();
            case 23:
                f76 f76Var = (f76) obj;
                f76Var.getClass();
                i550 i550Var = f76Var.d;
                g76 g76Var = f76Var.c;
                u76 u76Var = g76Var.c;
                float f2 = y29.E;
                i550.r(i550Var, u76Var, f2, 4);
                lng.y(f76Var.e, g76Var.d, f2, 4);
                lng.y(f76Var.g, g76Var.f, f2, 4);
                f76Var.i.setValue(f76Var, f76.j[1], new ig9("spread"));
                return Unit.a;
            case 24:
                f76 f76Var2 = (f76) obj;
                f76Var2.getClass();
                i550 i550Var2 = f76Var2.f;
                g76 g76Var2 = f76Var2.c;
                i550.r(i550Var2, g76Var2.e, 0.0f, 6);
                lng.y(f76Var2.e, g76Var2.d, 0.0f, 6);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                f76 f76Var3 = (f76) obj;
                f76Var3.getClass();
                i550 i550Var3 = f76Var3.d;
                g76 g76Var3 = f76Var3.c;
                i550.r(i550Var3, g76Var3.c, 0.0f, 6);
                lng.y(f76Var3.e, g76Var3.d, y29.G, 4);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Class cls = (Class) obj;
                cls.getClass();
                return zms.b(cls);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Class cls2 = (Class) obj;
                cls2.getClass();
                return zms.b(cls2);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                String str3 = (String) obj;
                str3.getClass();
                return str3.length() > 1 ? fbu.d(';', "L", str3) : str3;
            default:
                fw3 fw3Var = (fw3) obj;
                fw3Var.getClass();
                e3s e3sVarE = fw3Var.E();
                e3sVarE.getClass();
                return ((awh) e3sVarE).getType();
        }
    }
}
