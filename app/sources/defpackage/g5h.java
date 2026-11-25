package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class g5h extends zm4 implements e5h {
    public Boolean G;
    public Boolean H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5h(x9l x9lVar, g5h g5hVar, zg1 zg1Var, boolean z, ew3 ew3Var, ysw yswVar) {
        super(x9lVar, g5hVar, zg1Var, z, ew3Var, yswVar);
        if (x9lVar == null) {
            g0(0);
            throw null;
        }
        if (zg1Var == null) {
            g0(1);
            throw null;
        }
        if (ew3Var == null) {
            g0(2);
            throw null;
        }
        if (yswVar == null) {
            g0(3);
            throw null;
        }
        this.G = null;
        this.H = null;
    }

    public static g5h H0(x9l x9lVar, zg1 zg1Var, boolean z, oeu oeuVar) {
        if (x9lVar != null) {
            return new g5h(x9lVar, null, zg1Var, z, ew3.DECLARATION, oeuVar);
        }
        g0(4);
        throw null;
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 11 || i == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 11 || i == 18) ? 2 : 3];
        switch (i) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.zm4
    /* JADX INFO: renamed from: A0 */
    public final /* bridge */ /* synthetic */ zm4 s0(zg1 zg1Var, ew3 ew3Var, eh8 eh8Var, q4e q4eVar, ckl cklVar, ysw yswVar) {
        return I0(eh8Var, q4eVar, ew3Var, zg1Var, yswVar);
    }

    public final g5h I0(eh8 eh8Var, q4e q4eVar, ew3 ew3Var, zg1 zg1Var, ysw yswVar) {
        if (eh8Var == null) {
            g0(7);
            throw null;
        }
        if (ew3Var == null) {
            g0(8);
            throw null;
        }
        if (zg1Var == null) {
            g0(9);
            throw null;
        }
        if (yswVar == null) {
            g0(10);
            throw null;
        }
        if (ew3Var != ew3.DECLARATION && ew3Var != ew3.SYNTHESIZED) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + eh8Var + "\nkind: " + ew3Var);
        }
        g5h g5hVar = new g5h((x9l) eh8Var, (g5h) q4eVar, zg1Var, this.F, ew3Var, yswVar);
        Boolean bool = this.G;
        bool.getClass();
        g5hVar.G = bool;
        Boolean bool2 = this.H;
        bool2.getClass();
        g5hVar.H = bool2;
        return g5hVar;
    }

    @Override // defpackage.s4e, defpackage.cw3
    public final boolean N() {
        return this.H.booleanValue();
    }

    @Override // defpackage.e5h
    public final e5h e0(vmh vmhVar, ArrayList arrayList, vmh vmhVar2, Pair pair) {
        g5h g5hVarI0 = I0(h(), null, b(), getAnnotations(), c());
        g5hVarI0.v0(vmhVar == null ? null : c0f.y(g5hVarI0, vmhVar, ofj.d), this.l, y9a.b, getTypeParameters(), uhj.v(arrayList, x(), g5hVarI0), vmhVar2, k(), getVisibility());
        if (pair != null) {
            q79 q79Var = (q79) pair.b;
            Object obj = pair.c;
            Map linkedHashMap = g5hVarI0.E;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                g5hVarI0.E = linkedHashMap;
            }
            linkedHashMap.put(q79Var, obj);
        }
        return g5hVarI0;
    }

    @Override // defpackage.zm4, defpackage.s4e
    public final /* bridge */ /* synthetic */ s4e s0(zg1 zg1Var, ew3 ew3Var, eh8 eh8Var, q4e q4eVar, ckl cklVar, ysw yswVar) {
        return I0(eh8Var, q4eVar, ew3Var, zg1Var, yswVar);
    }

    @Override // defpackage.s4e
    public final void x0(boolean z) {
        this.G = Boolean.valueOf(z);
    }

    @Override // defpackage.s4e
    public final void y0(boolean z) {
        this.H = Boolean.valueOf(z);
    }
}
