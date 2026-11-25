package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class hkr extends akr {
    public vmh o;
    public final hkr p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hkr(ekr ekrVar, zg1 zg1Var, i6l i6lVar, zt8 zt8Var, boolean z, boolean z2, boolean z3, ew3 ew3Var, hkr hkrVar, ysw yswVar) {
        super(i6lVar, zt8Var, ekrVar, zg1Var, ckl.g("<get-" + ekrVar.getName() + ">"), z, z2, z3, ew3Var, yswVar);
        if (ekrVar == null) {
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
        if (ew3Var == null) {
            g0(4);
            throw null;
        }
        if (yswVar == null) {
            g0(5);
            throw null;
        }
        this.p = hkrVar != null ? hkrVar : this;
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 6 || i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 6 || i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i == 7) {
            objArr[1] = "getValueParameters";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i != 6 && i != 7 && i != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 6 && i != 7 && i != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.a(this, obj);
    }

    @Override // defpackage.cw3
    public final vmh getReturnType() {
        return this.o;
    }

    @Override // defpackage.fw3, defpackage.cw3
    public final Collection i() {
        return s0(true);
    }

    @Override // defpackage.hh8
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public final hkr q0() {
        hkr hkrVar = this.p;
        if (hkrVar != null) {
            return hkrVar;
        }
        g0(8);
        throw null;
    }

    @Override // defpackage.cw3
    public final List x() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        g0(7);
        throw null;
    }

    public final void x0(vmh vmhVar) {
        if (vmhVar == null) {
            vmhVar = r0().getType();
        }
        this.o = vmhVar;
    }
}
