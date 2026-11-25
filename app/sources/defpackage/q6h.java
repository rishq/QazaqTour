package defpackage;

import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class q6h extends fkr implements e5h {
    public final boolean C;
    public final Pair D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6h(eh8 eh8Var, zg1 zg1Var, i6l i6lVar, zt8 zt8Var, boolean z, ckl cklVar, ysw yswVar, ekr ekrVar, ew3 ew3Var, boolean z2, Pair pair) {
        super(eh8Var, ekrVar, zg1Var, i6lVar, zt8Var, z, cklVar, ew3Var, yswVar, false, false, false, false, false);
        if (eh8Var == null) {
            g0(0);
            throw null;
        }
        if (zg1Var == null) {
            g0(1);
            throw null;
        }
        if (i6lVar == null) {
            g0(2);
            throw null;
        }
        if (zt8Var == null) {
            g0(3);
            throw null;
        }
        if (cklVar == null) {
            g0(4);
            throw null;
        }
        if (yswVar == null) {
            g0(5);
            throw null;
        }
        if (ew3Var == null) {
            g0(6);
            throw null;
        }
        this.C = z2;
        this.D = pair;
    }

    public static /* synthetic */ void g0(int i) {
        String str = i != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 21 ? 3 : 2];
        switch (i) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i == 21) {
            throw new IllegalStateException(str2);
        }
    }

    public static q6h z0(eh8 eh8Var, hxh hxhVar, i6l i6lVar, zt8 zt8Var, boolean z, ckl cklVar, oeu oeuVar, boolean z2) {
        if (eh8Var == null) {
            g0(7);
            throw null;
        }
        if (i6lVar == null) {
            g0(9);
            throw null;
        }
        if (cklVar != null) {
            return new q6h(eh8Var, hxhVar, i6lVar, zt8Var, z, cklVar, oeuVar, null, ew3.DECLARATION, z2, null);
        }
        g0(11);
        throw null;
    }

    @Override // defpackage.rc20, defpackage.cw3
    public final boolean N() {
        return false;
    }

    @Override // defpackage.e5h
    public final e5h e0(vmh vmhVar, ArrayList arrayList, vmh vmhVar2, Pair pair) {
        vmh vmhVar3;
        hkr hkrVar;
        rkr rkrVar;
        ekr ekrVarQ0 = q0() == this ? null : q0();
        q6h q6hVar = new q6h(h(), getAnnotations(), k(), getVisibility(), this.h, getName(), c(), ekrVarQ0, b(), this.C, pair);
        hkr hkrVar2 = this.y;
        if (hkrVar2 != null) {
            hkr hkrVar3 = new hkr(q6hVar, hkrVar2.getAnnotations(), hkrVar2.k(), hkrVar2.getVisibility(), hkrVar2.g, hkrVar2.h, hkrVar2.k, b(), ekrVarQ0 == null ? null : ekrVarQ0.getGetter(), hkrVar2.c());
            hkrVar3.n = hkrVar2.n;
            vmhVar3 = vmhVar2;
            hkrVar3.o = vmhVar3;
            hkrVar = hkrVar3;
        } else {
            vmhVar3 = vmhVar2;
            hkrVar = null;
        }
        rkr rkrVar2 = this.z;
        if (rkrVar2 != null) {
            rkrVar = new rkr(q6hVar, rkrVar2.getAnnotations(), rkrVar2.k(), rkrVar2.getVisibility(), rkrVar2.g, rkrVar2.h, rkrVar2.k, b(), ekrVarQ0 == null ? null : ekrVarQ0.getSetter(), rkrVar2.c());
            rkrVar.n = rkrVar.n;
            rkrVar.y0((lc20) rkrVar2.x().get(0));
        } else {
            rkrVar = null;
        }
        q6hVar.v0(hkrVar, rkrVar, this.A, this.B);
        Function0 function0 = this.j;
        if (function0 != null) {
            q6hVar.w0(this.i, function0);
        }
        q6hVar.Y(i());
        q6hVar.y0(vmhVar3, getTypeParameters(), this.v, vmhVar != null ? c0f.y(this, vmhVar, ofj.d) : null, y9a.b);
        return q6hVar;
    }

    @Override // defpackage.fkr, defpackage.qc20
    public final boolean isConst() {
        vmh type = getType();
        if (!this.C) {
            return false;
        }
        type.getClass();
        if (((!zkh.H(type) && !kd10.c(type)) || t410.e(type)) && !zkh.I(type)) {
            return false;
        }
        bh1 bh1Var = h310.a;
        evd evdVar = bbh.q;
        evdVar.getClass();
        return !d0f.i0(type, evdVar) || zkh.I(type);
    }

    @Override // defpackage.fkr, defpackage.cw3
    public final Object o(q79 q79Var) {
        throw null;
    }

    @Override // defpackage.fkr
    public final fkr t0(eh8 eh8Var, i6l i6lVar, zt8 zt8Var, ekr ekrVar, ew3 ew3Var, ckl cklVar) {
        if (eh8Var == null) {
            g0(13);
            throw null;
        }
        if (i6lVar == null) {
            g0(14);
            throw null;
        }
        if (zt8Var == null) {
            g0(15);
            throw null;
        }
        if (ew3Var == null) {
            g0(16);
            throw null;
        }
        if (cklVar == null) {
            g0(17);
            throw null;
        }
        return new q6h(eh8Var, getAnnotations(), i6lVar, zt8Var, this.h, cklVar, ysw.P0, ekrVar, ew3Var, this.C, this.D);
    }

    @Override // defpackage.fkr
    public final void x0(vmh vmhVar) {
    }
}
