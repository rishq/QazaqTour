package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class yxh implements Function1 {
    public final /* synthetic */ byte b;
    public final byh c;

    public /* synthetic */ yxh(byh byhVar, byte b) {
        this.b = b;
        this.c = byhVar;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x015d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0180  */
    /* JADX WARN: Code duplicated, block: B:91:0x023a  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        yns ensVar;
        yns wnsVar;
        byte b = this.b;
        byh byhVar = this.c;
        switch (b) {
            case 0:
                ckl cklVar = (ckl) obj;
                cklVar.getClass();
                byh byhVar2 = byhVar.c;
                if (byhVar2 != null) {
                    return (Collection) byhVar2.f.invoke(cklVar);
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = ((lh8) byhVar.e.invoke()).d(cklVar).iterator();
                while (it.hasNext()) {
                    n6h n6hVarT = byhVar.t((uns) it.next());
                    if (byhVar.r(n6hVarT)) {
                        Object obj2 = byhVar.b.b;
                        arrayList.add(n6hVarT);
                    }
                }
                byhVar.j(cklVar, arrayList);
                return arrayList;
            case 1:
                ckl cklVar2 = (ckl) obj;
                cklVar2.getClass();
                byh byhVar3 = byhVar.c;
                if (byhVar3 != null) {
                    return (ekr) byhVar3.g.invoke(cklVar2);
                }
                rns rnsVarF = ((lh8) byhVar.e.invoke()).f(cklVar2);
                if (rnsVarF != null) {
                    Field field = rnsVarF.a;
                    if (!field.isEnumConstant()) {
                        els elsVar = new els();
                        boolean z = !rnsVarF.h();
                        opv opvVar = byhVar.b;
                        hxh hxhVarR = o41.R(opvVar, rnsVarF);
                        b00 b00Var = (b00) opvVar.b;
                        q6h q6hVarZ0 = q6h.z0(byhVar.q(), hxhVarR, i6l.FINAL, qri.Y(rnsVarF.f()), z, rnsVarF.d(), jy9.J(rnsVarF), rnsVarF.h() && rnsVarF.i());
                        elsVar.b = q6hVarZ0;
                        q6hVarZ0.v0(null, null, null, null);
                        rt60 rt60Var = (rt60) opvVar.e;
                        Type genericType = field.getGenericType();
                        genericType.getClass();
                        boolean z2 = genericType instanceof Class;
                        if (z2) {
                            Class cls = (Class) genericType;
                            if (cls.isPrimitive()) {
                                wnsVar = new wns(cls);
                            } else {
                                if (!(genericType instanceof GenericArrayType) || (z2 && ((Class) genericType).isArray())) {
                                    ensVar = new ens(genericType);
                                } else {
                                    ensVar = genericType instanceof WildcardType ? new bos((WildcardType) genericType) : new nns(genericType);
                                }
                                wnsVar = ensVar;
                            }
                        } else {
                            if (genericType instanceof GenericArrayType) {
                                ensVar = new ens(genericType);
                            } else {
                                ensVar = new ens(genericType);
                            }
                            wnsVar = ensVar;
                        }
                        vmh vmhVarN = rt60Var.N(wnsVar, oie.I(q410.COMMON, false, null, 7));
                        if ((zkh.H(vmhVarN) || zkh.I(vmhVarN)) && rnsVarF.h()) {
                            rnsVarF.i();
                        }
                        fkr fkrVar = (fkr) elsVar.b;
                        y9a y9aVar = y9a.b;
                        fkrVar.y0(vmhVarN, y9aVar, byhVar.p(), null, y9aVar);
                        eh8 eh8VarQ = byhVar.q();
                        x9l x9lVar = eh8VarQ instanceof x9l ? (x9l) eh8VarQ : null;
                        if (x9lVar != null) {
                            elsVar.b = ((pl5) ((y2y) b00Var.o)).h(x9lVar, (fkr) elsVar.b, opvVar);
                        }
                        Object obj3 = elsVar.b;
                        qc20 qc20Var = (qc20) obj3;
                        vmh type = ((fkr) obj3).getType();
                        if (qc20Var == null) {
                            w69.a(65);
                            throw null;
                        }
                        if (type == null) {
                            w69.a(66);
                            throw null;
                        }
                        int i = w69.a;
                        byte b2 = 6;
                        if (!qc20Var.C() && !hzg.D(type)) {
                            if (t410.b(type)) {
                                ((fkr) elsVar.b).w0(null, new e64(byhVar, rnsVarF, elsVar, b2));
                            } else {
                                int i2 = y69.a;
                                z9l z9lVarC = w69.c(qc20Var);
                                z9lVarC.getClass();
                                zkh zkhVarD = z9lVarC.d();
                                if (zkh.H(type)) {
                                    ((fkr) elsVar.b).w0(null, new e64(byhVar, rnsVarF, elsVar, b2));
                                } else {
                                    b1n b1nVar = xmh.a;
                                    if (b1nVar.a(zkhVarD.v(), type) || b1nVar.a(zkhVarD.k("Number").H(), type) || b1nVar.a(zkhVarD.e(), type) || kd10.c(type)) {
                                        ((fkr) elsVar.b).w0(null, new e64(byhVar, rnsVarF, elsVar, b2));
                                    }
                                }
                            }
                        }
                        Object obj4 = elsVar.b;
                        if (((ekr) obj4) != null) {
                            return (ekr) obj4;
                        }
                        eo1.a(6);
                        throw null;
                    }
                }
                return null;
            case 2:
                ckl cklVar3 = (ckl) obj;
                cklVar3.getClass();
                LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) byhVar.f.invoke(cklVar3));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj5 : linkedHashSet) {
                    String strF = rzi.F((gcw) obj5, 2);
                    Object arrayList2 = linkedHashMap.get(strF);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(strF, arrayList2);
                    }
                    ((List) arrayList2).add(obj5);
                }
                for (List list : linkedHashMap.values()) {
                    if (list.size() != 1) {
                        List list2 = list;
                        Collection collectionP = pgj.P(list2, x4h.t);
                        linkedHashSet.removeAll(list2);
                        linkedHashSet.addAll(collectionP);
                    }
                }
                byhVar.m(linkedHashSet, cklVar3);
                opv opvVar2 = byhVar.b;
                return CollectionsKt.M0(((c66) ((b00) opvVar2.b).k).g(opvVar2, linkedHashSet));
            default:
                ckl cklVar4 = (ckl) obj;
                cklVar4.getClass();
                ArrayList arrayList3 = new ArrayList();
                Object objInvoke = byhVar.g.invoke(cklVar4);
                if (objInvoke != null) {
                    arrayList3.add(objInvoke);
                }
                byhVar.n(cklVar4, arrayList3);
                eh8 eh8VarQ2 = byhVar.q();
                int i3 = w69.a;
                if (w69.m(eh8VarQ2, ln4.ANNOTATION_CLASS)) {
                    return CollectionsKt.M0(arrayList3);
                }
                opv opvVar3 = byhVar.b;
                return CollectionsKt.M0(((c66) ((b00) opvVar3.b).k).g(opvVar3, arrayList3));
        }
    }
}
