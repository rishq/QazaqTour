package defpackage;

import io.ktor.http.LinkHeader;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rkr extends akr {
    public lc20 o;
    public final rkr p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rkr(ekr ekrVar, zg1 zg1Var, i6l i6lVar, zt8 zt8Var, boolean z, boolean z2, boolean z3, ew3 ew3Var, rkr rkrVar, ysw yswVar) {
        super(i6lVar, zt8Var, ekrVar, zg1Var, ckl.g("<set-" + ekrVar.getName() + ">"), z, z2, z3, ew3Var, yswVar);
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
        this.p = rkrVar != null ? rkrVar : this;
    }

    public static /* synthetic */ void g0(int i) {
        String str;
        int i2;
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static lc20 w0(rkr rkrVar, vmh vmhVar, zg1 zg1Var) {
        if (vmhVar == null) {
            g0(8);
            throw null;
        }
        if (zg1Var != null) {
            return new lc20(rkrVar, null, 0, zg1Var, vww.g, vmhVar, false, false, false, null, ysw.P0);
        }
        g0(9);
        throw null;
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.s(this, obj);
    }

    @Override // defpackage.cw3
    public final vmh getReturnType() {
        int i = y69.a;
        z9l z9lVarC = w69.c(this);
        z9lVarC.getClass();
        return z9lVarC.d().x();
    }

    @Override // defpackage.fw3, defpackage.cw3
    public final Collection i() {
        return s0(false);
    }

    @Override // defpackage.cw3
    public final List x() {
        lc20 lc20Var = this.o;
        if (lc20Var == null) {
            ea20.q();
            return null;
        }
        List listSingletonList = Collections.singletonList(lc20Var);
        if (listSingletonList != null) {
            return listSingletonList;
        }
        g0(11);
        throw null;
    }

    @Override // defpackage.hh8
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public final rkr q0() {
        rkr rkrVar = this.p;
        if (rkrVar != null) {
            return rkrVar;
        }
        g0(13);
        throw null;
    }

    public final void y0(lc20 lc20Var) {
        if (lc20Var != null) {
            this.o = lc20Var;
        } else {
            g0(6);
            throw null;
        }
    }
}
