package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class v49 implements Function0 {
    public final /* synthetic */ byte b;
    public final w49 c;

    public /* synthetic */ v49(w49 w49Var, byte b) {
        this.b = b;
        this.c = w49Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0278  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:59:0x0112  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objM;
        px3 px3VarK;
        GenericDeclaration genericDeclarationJ;
        px3 px3VarK2;
        ceh cehVar;
        Object next;
        gos gosVar;
        byte b = this.b;
        w49 w49Var = this.c;
        switch (b) {
            case 0:
                jn4 jn4Var = peu.a;
                q4e q4eVarI = w49Var.I();
                cfh cfhVar = w49Var.i;
                o2o o2oVarC = peu.c(q4eVarI);
                if (o2oVarC instanceof hch) {
                    if (fos.F(w49Var)) {
                        Class clsS = cfhVar.s();
                        List parameters = w49Var.getParameters();
                        ArrayList arrayList = new ArrayList(jz4.q(10, parameters));
                        Iterator it = parameters.iterator();
                        while (it.hasNext()) {
                            String name = ((vfh) it.next()).getName();
                            name.getClass();
                            arrayList.add(name);
                        }
                        return new fg1(clsS, arrayList, dg1.POSITIONAL_CALL, eg1.KOTLIN);
                    }
                    String str = ((hch) o2oVarC).r.x;
                    cfhVar.getClass();
                    str.getClass();
                    objM = cfh.W(xa20.m(zms.d(cfhVar.s()), str, false).k(), cfhVar.s());
                } else if (o2oVarC instanceof ich) {
                    kch kchVar = ((ich) o2oVarC).r;
                    objM = cfhVar.M(kchVar.w, kchVar.x);
                } else if (o2oVarC instanceof gch) {
                    objM = ((gch) o2oVarC).r;
                } else {
                    if (!(o2oVarC instanceof fch)) {
                        if (!(o2oVarC instanceof ech)) {
                            k530.a();
                            return null;
                        }
                        List list = ((ech) o2oVarC).r;
                        Class clsS2 = cfhVar.s();
                        List list2 = list;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((Method) it2.next()).getName());
                        }
                        return new fg1(clsS2, arrayList2, dg1.POSITIONAL_CALL, eg1.JAVA, list);
                    }
                    objM = ((fch) o2oVarC).r;
                    objM.getClass();
                }
                if (objM instanceof Constructor) {
                    px3VarK = w49Var.J((Constructor) objM, w49Var.I(), false);
                } else {
                    if (!(objM instanceof Method)) {
                        throw new zo6("Could not compute caller for function: " + w49Var.I() + " (member = " + objM + CoreConstants.RIGHT_PARENTHESIS_CHAR);
                    }
                    Method method = (Method) objM;
                    if (!Modifier.isStatic(method.getModifiers())) {
                        px3VarK = fos.H(w49Var) ? new lx3(method, fos.y(w49Var)) : new ox3((byte) 0, 6, method, false);
                    } else if (((df1) w49Var.I()).getAnnotations().B0(xa20.a) != null) {
                        px3VarK = fos.H(w49Var) ? new mx3(method, false, 4) : new ox3((byte) 1, 4, method, true);
                    } else {
                        px3VarK = w49Var.K(method, false);
                    }
                }
                return iyi.q(px3VarK, w49Var, y9a.b, false);
            case 1:
                ArrayList arrayList3 = new ArrayList();
                jn4 jn4Var2 = peu.a;
                q4e q4eVarI2 = w49Var.I();
                cfh cfhVar2 = w49Var.i;
                o2o o2oVarC2 = peu.c(q4eVarI2);
                if (o2oVarC2 instanceof ich) {
                    ArrayList arrayListJ = mwr.J(w49Var);
                    if (arrayListJ.isEmpty()) {
                        if (cfhVar2 instanceof ceh) {
                            cehVar = (ceh) cfhVar2;
                        } else {
                            cehVar = null;
                        }
                        if (cehVar == null && cehVar.z()) {
                            Member memberB = w49Var.v().b();
                            memberB.getClass();
                            if (Modifier.isStatic(memberB.getModifiers())) {
                                Collection collectionI = w49Var.I().i();
                                collectionI.getClass();
                                Collection<q4e> collection = collectionI;
                                ArrayList arrayList4 = new ArrayList(jz4.q(10, collection));
                                for (q4e q4eVar : collection) {
                                    eh8 eh8VarH = q4eVar.h();
                                    eh8VarH.getClass();
                                    Class clsQ = xa20.q((x9l) eh8VarH);
                                    if (clsQ == null) {
                                        ktg.o(w49Var, "Unknown container class for overridden function: ");
                                        return null;
                                    }
                                    arrayList4.add(new w49((ieh) tos.a.b(clsQ), q4eVar));
                                }
                                Iterator it3 = arrayList4.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        next = it3.next();
                                        ArrayList arrayListJ2 = mwr.J((gos) next);
                                        if (!arrayListJ2.isEmpty()) {
                                            Iterator it4 = arrayListJ2.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    vfh vfhVar = (vfh) it4.next();
                                                    hos hosVar = vfhVar instanceof hos ? (hos) vfhVar : null;
                                                    if (hosVar == null || !hosVar.n()) {
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                gosVar = (gos) next;
                            } else {
                                gosVar = null;
                            }
                        } else {
                            gosVar = null;
                        }
                    } else {
                        Iterator it5 = arrayListJ.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                vfh vfhVar2 = (vfh) it5.next();
                                hos hosVar2 = vfhVar2 instanceof hos ? (hos) vfhVar2 : null;
                                if (hosVar2 == null || !hosVar2.n()) {
                                }
                            } else {
                                if (cfhVar2 instanceof ceh) {
                                    cehVar = (ceh) cfhVar2;
                                } else {
                                    cehVar = null;
                                }
                                if (cehVar == null) {
                                }
                            }
                            gosVar = null;
                        }
                    }
                    if (gosVar != null) {
                        String signature = gosVar.getSignature();
                        String strM0 = StringsKt.m0(CoreConstants.LEFT_PARENTHESIS_CHAR, signature, signature);
                        i550 i550VarK = l3j.K(gosVar, gosVar.getSignature().substring(strM0.length()));
                        arrayList3.addAll((Set) i550VarK.d);
                        genericDeclarationJ = cfhVar2.K(strM0, (String) i550VarK.c, true, w49Var.I().E() != null);
                    } else {
                        kch kchVar2 = ((ich) o2oVarC2).r;
                        i550 i550VarK2 = l3j.K(w49Var, kchVar2.x);
                        arrayList3.addAll((Set) i550VarK2.d);
                        String str2 = kchVar2.w;
                        String str3 = (String) i550VarK2.c;
                        Member memberB2 = w49Var.v().b();
                        memberB2.getClass();
                        genericDeclarationJ = cfhVar2.K(str2, str3, !Modifier.isStatic(memberB2.getModifiers()), w49Var.I().E() != null);
                    }
                } else if (o2oVarC2 instanceof hch) {
                    if (fos.F(w49Var)) {
                        Class clsS3 = cfhVar2.s();
                        List parameters2 = w49Var.getParameters();
                        ArrayList arrayList5 = new ArrayList(jz4.q(10, parameters2));
                        Iterator it6 = parameters2.iterator();
                        while (it6.hasNext()) {
                            String name2 = ((vfh) it6.next()).getName();
                            name2.getClass();
                            arrayList5.add(name2);
                        }
                        return new fg1(clsS3, arrayList5, dg1.CALL_BY_NAME, eg1.KOTLIN);
                    }
                    i550 i550VarK3 = l3j.K(w49Var, ((hch) o2oVarC2).r.x);
                    arrayList3.addAll((Set) i550VarK3.d);
                    genericDeclarationJ = cfhVar2.J((String) i550VarK3.c);
                } else {
                    if (o2oVarC2 instanceof ech) {
                        List list3 = ((ech) o2oVarC2).r;
                        Class clsS4 = cfhVar2.s();
                        List list4 = list3;
                        ArrayList arrayList6 = new ArrayList(jz4.q(10, list4));
                        Iterator it7 = list4.iterator();
                        while (it7.hasNext()) {
                            arrayList6.add(((Method) it7.next()).getName());
                        }
                        return new fg1(clsS4, arrayList6, dg1.CALL_BY_NAME, eg1.JAVA, list3);
                    }
                    genericDeclarationJ = null;
                }
                if (genericDeclarationJ instanceof Constructor) {
                    px3VarK2 = w49Var.J((Constructor) genericDeclarationJ, w49Var.I(), true);
                } else if (!(genericDeclarationJ instanceof Method)) {
                    px3VarK2 = null;
                } else if (((df1) w49Var.I()).getAnnotations().B0(xa20.a) != null) {
                    eh8 eh8VarH2 = w49Var.I().h();
                    eh8VarH2.getClass();
                    if (((x9l) eh8VarH2).l0()) {
                        px3VarK2 = w49Var.K((Method) genericDeclarationJ, w49Var.v().c());
                    } else {
                        Method method2 = (Method) genericDeclarationJ;
                        px3VarK2 = fos.H(w49Var) ? new mx3(method2, false, 4) : new ox3((byte) 1, 4, method2, true);
                    }
                } else {
                    px3VarK2 = w49Var.K((Method) genericDeclarationJ, w49Var.v().c());
                }
                if (px3VarK2 != null) {
                    return iyi.q(px3VarK2, w49Var, arrayList3, true);
                }
                return null;
            default:
                Type typeG = l3j.G(w49Var);
                return typeG == null ? w49Var.v().getReturnType() : typeG;
        }
    }
}
