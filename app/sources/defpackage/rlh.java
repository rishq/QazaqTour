package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class rlh implements Function0 {
    public final /* synthetic */ byte b;
    public final slh c;

    public /* synthetic */ rlh(slh slhVar, byte b) {
        this.b = b;
        this.c = slhVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:97:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[LOOP:1: B:36:0x00f5->B:98:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        GenericDeclaration genericDeclarationM;
        px3 px3VarH;
        List listA;
        Iterator it;
        GenericDeclaration genericDeclarationK;
        px3 px3VarH2;
        byte b = this.b;
        boolean z = false;
        slh slhVar = this.c;
        switch (b) {
            case 0:
                slh slhVar2 = this.c;
                return c0f.p(slhVar2, slhVar2.I(), slhVar2.J(), slhVar2.M(), slhVar2.L(), true);
            case 1:
                slh slhVar3 = this.c;
                return fos.H(slhVar3) ? c0f.p(slhVar3, slhVar3.I(), slhVar3.J(), slhVar3.M(), slhVar3.L(), false) : slhVar3.a();
            case 2:
                boolean zI = fos.I(slhVar);
                cfh cfhVar = slhVar.d;
                if (!zI && !(cfhVar instanceof tfh)) {
                    StringBuilder sb = new StringBuilder("Only constructors and top-level functions are supported for now: ");
                    sb.append(cfhVar);
                    ktg.m(sb, slhVar.getName(), slhVar.e);
                    return null;
                }
                och ochVarK = slhVar.K();
                String str = ochVarK.g;
                if (fos.I(slhVar)) {
                    if (cfhVar instanceof ieh) {
                        ieh iehVar = (ieh) cfhVar;
                        if (iehVar.z()) {
                            xjh xjhVarC0 = iehVar.c0();
                            if ((xjhVarC0 != null ? xjhVarC0.e() : null) != null) {
                                genericDeclarationM = cfhVar.M(ochVarK.f, str);
                            }
                        }
                    }
                    if (fos.F(slhVar)) {
                        Class clsS = cfhVar.s();
                        List parameters = slhVar.getParameters();
                        ArrayList arrayList = new ArrayList(jz4.q(10, parameters));
                        Iterator it2 = parameters.iterator();
                        while (it2.hasNext()) {
                            String name = ((vfh) it2.next()).getName();
                            name.getClass();
                            arrayList.add(name);
                        }
                        return new fg1(clsS, arrayList, dg1.POSITIONAL_CALL, eg1.KOTLIN);
                    }
                    cfhVar.getClass();
                    str.getClass();
                    genericDeclarationM = cfh.W(xa20.m(zms.d(cfhVar.s()), str, false).k(), cfhVar.s());
                } else {
                    genericDeclarationM = cfhVar.M(ochVarK.f, str);
                }
                if (genericDeclarationM instanceof Constructor) {
                    px3VarH = slhVar.E((Constructor) genericDeclarationM, false);
                } else {
                    if (!(genericDeclarationM instanceof Method)) {
                        ktg.o(slhVar, "Could not compute caller for function: ");
                        return null;
                    }
                    px3VarH = slhVar.H((Method) genericDeclarationM, false);
                }
                return iyi.q(px3VarH, slhVar, y9a.b, false);
            default:
                boolean zI2 = fos.I(slhVar);
                cfh cfhVar2 = slhVar.d;
                if (!zI2 && !(cfhVar2 instanceof tfh)) {
                    StringBuilder sb2 = new StringBuilder("Only constructors and top-level functions are supported for now: ");
                    sb2.append(cfhVar2);
                    ktg.m(sb2, slhVar.getName(), slhVar.e);
                    return null;
                }
                och ochVarK2 = slhVar.K();
                ArrayList arrayList2 = new ArrayList();
                if (fos.I(slhVar)) {
                    if (cfhVar2 instanceof ieh) {
                        ieh iehVar2 = (ieh) cfhVar2;
                        if (iehVar2.z()) {
                            xjh xjhVarC1 = iehVar2.c0();
                            if ((xjhVarC1 != null ? xjhVarC1.e() : null) != null) {
                                i550 i550VarK = l3j.K(slhVar, ochVarK2.g);
                                arrayList2.addAll((Set) i550VarK.d);
                                String str2 = ochVarK2.f;
                                String str3 = (String) i550VarK.c;
                                Member memberB = slhVar.v().b();
                                memberB.getClass();
                                boolean z2 = !Modifier.isStatic(memberB.getModifiers());
                                listA = slhVar.a();
                                if (listA instanceof Collection) {
                                    it = listA.iterator();
                                    while (it.hasNext()) {
                                        if (((vfh) it.next()).b() == ufh.EXTENSION_RECEIVER) {
                                            z = true;
                                        }
                                    }
                                } else {
                                    it = listA.iterator();
                                    while (it.hasNext()) {
                                        if (((vfh) it.next()).b() == ufh.EXTENSION_RECEIVER) {
                                            z = true;
                                        }
                                    }
                                }
                                genericDeclarationK = cfhVar2.K(str2, str3, z2, z);
                            }
                        }
                    }
                    if (fos.F(slhVar)) {
                        Class clsS2 = cfhVar2.s();
                        List parameters2 = slhVar.getParameters();
                        ArrayList arrayList3 = new ArrayList(jz4.q(10, parameters2));
                        Iterator it3 = parameters2.iterator();
                        while (it3.hasNext()) {
                            String name2 = ((vfh) it3.next()).getName();
                            name2.getClass();
                            arrayList3.add(name2);
                        }
                        return new fg1(clsS2, arrayList3, dg1.CALL_BY_NAME, eg1.KOTLIN);
                    }
                    i550 i550VarK2 = l3j.K(slhVar, slhVar.K().g);
                    arrayList2.addAll((Set) i550VarK2.d);
                    genericDeclarationK = cfhVar2.J((String) i550VarK2.c);
                } else {
                    i550 i550VarK3 = l3j.K(slhVar, ochVarK2.g);
                    arrayList2.addAll((Set) i550VarK3.d);
                    String str4 = ochVarK2.f;
                    String str5 = (String) i550VarK3.c;
                    Member memberB2 = slhVar.v().b();
                    memberB2.getClass();
                    boolean z3 = !Modifier.isStatic(memberB2.getModifiers());
                    listA = slhVar.a();
                    if ((listA instanceof Collection) || !listA.isEmpty()) {
                        it = listA.iterator();
                        while (it.hasNext()) {
                            if (((vfh) it.next()).b() == ufh.EXTENSION_RECEIVER) {
                                z = true;
                            }
                        }
                    }
                    genericDeclarationK = cfhVar2.K(str4, str5, z3, z);
                }
                if (genericDeclarationK instanceof Constructor) {
                    px3VarH2 = slhVar.E((Constructor) genericDeclarationK, true);
                } else {
                    px3VarH2 = genericDeclarationK instanceof Method ? slhVar.H((Method) genericDeclarationK, slhVar.v().c()) : null;
                }
                if (px3VarH2 != null) {
                    return iyi.q(px3VarH2, slhVar, arrayList2, true);
                }
                return null;
        }
    }
}
