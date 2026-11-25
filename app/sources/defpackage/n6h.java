package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class n6h extends gcw implements e5h {
    public static final q79 H = new q79();
    public static final q79 I = new q79();
    public m6h F;
    public final boolean G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6h(eh8 eh8Var, gcw gcwVar, zg1 zg1Var, ckl cklVar, ew3 ew3Var, ysw yswVar, boolean z) {
        super(eh8Var, gcwVar, zg1Var, cklVar, ew3Var, yswVar);
        if (eh8Var == null) {
            g0(0);
            throw null;
        }
        if (zg1Var == null) {
            g0(1);
            throw null;
        }
        if (cklVar == null) {
            g0(2);
            throw null;
        }
        if (ew3Var == null) {
            g0(3);
            throw null;
        }
        this.F = null;
        this.G = z;
    }

    public static n6h F0(eh8 eh8Var, hxh hxhVar, ckl cklVar, oeu oeuVar, boolean z) {
        if (eh8Var == null) {
            g0(5);
            throw null;
        }
        if (cklVar != null) {
            return new n6h(eh8Var, null, hxhVar, cklVar, ew3.DECLARATION, oeuVar, z);
        }
        g0(7);
        throw null;
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 13 || i == 18 || i == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 21) ? 2 : 3];
        switch (i) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 13) {
            objArr[1] = "initialize";
        } else if (i == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.gcw
    public final gcw E0(e3s e3sVar, e3s e3sVar2, List list, List list2, List list3, vmh vmhVar, i6l i6lVar, zt8 zt8Var, Map map) {
        ik4 ik4Var;
        if (list == null) {
            g0(9);
            throw null;
        }
        if (list2 == null) {
            g0(10);
            throw null;
        }
        if (list3 == null) {
            g0(11);
            throw null;
        }
        if (zt8Var == null) {
            g0(12);
            throw null;
        }
        super.E0(e3sVar, e3sVar2, list, list2, list3, vmhVar, i6lVar, zt8Var, map);
        for (pk4 pk4Var : tao.a) {
            Regex regex = pk4Var.b;
            ckl cklVar = pk4Var.a;
            if (cklVar == null || Intrinsics.f(getName(), cklVar)) {
                if (regex != null) {
                    String strB = getName().b();
                    strB.getClass();
                    if (!regex.f(strB)) {
                        continue;
                    }
                }
                Collection collection = pk4Var.c;
                if (collection == null || collection.contains(getName())) {
                    for (ej4 ej4Var : pk4Var.e) {
                        if (ej4Var.a(this) != null) {
                            ik4Var = new ik4(false);
                            this.o = ik4Var.a;
                            return this;
                        }
                    }
                    ik4Var = ((String) pk4Var.d.invoke(this)) != null ? new ik4(false) : ik4.c;
                    this.o = ik4Var.a;
                    return this;
                }
            }
        }
        ik4Var = ik4.b;
        this.o = ik4Var.a;
        return this;
    }

    public final void G0(boolean z, boolean z2) {
        this.F = m6h.get(z, z2);
    }

    @Override // defpackage.s4e, defpackage.cw3
    public final boolean N() {
        return this.F.isSynthesized;
    }

    @Override // defpackage.e5h
    public final e5h e0(vmh vmhVar, ArrayList arrayList, vmh vmhVar2, Pair pair) {
        ArrayList arrayListV = uhj.v(arrayList, x(), this);
        awh awhVarY = vmhVar == null ? null : c0f.y(this, vmhVar, ofj.d);
        r4e r4eVarW0 = w0(m410.b);
        r4eVarW0.h = arrayListV;
        r4eVarW0.l = vmhVar2;
        r4eVarW0.j = awhVarY;
        r4eVarW0.q = true;
        r4eVarW0.p = true;
        n6h n6hVar = (n6h) r4eVarW0.y.t0(r4eVarW0);
        if (pair != null) {
            q79 q79Var = (q79) pair.b;
            Object obj = pair.c;
            Map linkedHashMap = n6hVar.E;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                n6hVar.E = linkedHashMap;
            }
            linkedHashMap.put(q79Var, obj);
        }
        if (n6hVar != null) {
            return n6hVar;
        }
        g0(21);
        throw null;
    }

    @Override // defpackage.gcw, defpackage.s4e
    public final s4e s0(zg1 zg1Var, ew3 ew3Var, eh8 eh8Var, q4e q4eVar, ckl cklVar, ysw yswVar) {
        if (eh8Var == null) {
            g0(14);
            throw null;
        }
        if (ew3Var == null) {
            g0(15);
            throw null;
        }
        if (zg1Var == null) {
            g0(16);
            throw null;
        }
        gcw gcwVar = (gcw) q4eVar;
        if (cklVar == null) {
            cklVar = getName();
        }
        n6h n6hVar = new n6h(eh8Var, gcwVar, zg1Var, cklVar, ew3Var, yswVar, this.G);
        m6h m6hVar = this.F;
        n6hVar.G0(m6hVar.isStable, m6hVar.isSynthesized);
        return n6hVar;
    }
}
