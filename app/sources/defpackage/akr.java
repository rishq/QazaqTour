package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class akr extends hh8 implements q4e {
    public boolean g;
    public final boolean h;
    public final i6l i;
    public final ekr j;
    public final boolean k;
    public final ew3 l;
    public zt8 m;
    public q4e n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akr(i6l i6lVar, zt8 zt8Var, ekr ekrVar, zg1 zg1Var, ckl cklVar, boolean z, boolean z2, boolean z3, ew3 ew3Var, ysw yswVar) {
        super(ekrVar.h(), zg1Var, cklVar, yswVar);
        if (i6lVar == null) {
            g0(0);
            throw null;
        }
        if (zt8Var == null) {
            g0(1);
            throw null;
        }
        if (ekrVar == null) {
            g0(2);
            throw null;
        }
        if (zg1Var == null) {
            g0(3);
            throw null;
        }
        if (yswVar == null) {
            g0(5);
            throw null;
        }
        this.n = null;
        this.i = i6lVar;
        this.m = zt8Var;
        this.j = ekrVar;
        this.g = z;
        this.h = z2;
        this.k = z3;
        this.l = ew3Var;
    }

    public static /* synthetic */ void g0(int i) {
        String str;
        int i2;
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i2 = 2;
                break;
            case 7:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // defpackage.cw3
    public final e3s A() {
        return r0().A();
    }

    @Override // defpackage.cw3
    public final e3s E() {
        return r0().E();
    }

    @Override // defpackage.xtk
    public final boolean J() {
        return false;
    }

    @Override // defpackage.cw3
    public final boolean N() {
        return false;
    }

    @Override // defpackage.xtk
    public final boolean O() {
        return false;
    }

    @Override // defpackage.q4e
    public final q4e S() {
        return this.n;
    }

    @Override // defpackage.cw3
    public final List U() {
        List listU = r0().U();
        if (listU != null) {
            return listU;
        }
        g0(14);
        throw null;
    }

    @Override // defpackage.q4e
    public final boolean X() {
        return false;
    }

    @Override // defpackage.fw3
    public final void Y(Collection collection) {
        if (collection != null) {
            return;
        }
        g0(16);
        throw null;
    }

    @Override // defpackage.q4e
    public final boolean Z() {
        return false;
    }

    @Override // defpackage.fw3
    public final ew3 b() {
        ew3 ew3Var = this.l;
        if (ew3Var != null) {
            return ew3Var;
        }
        g0(6);
        throw null;
    }

    @Override // defpackage.q4e, defpackage.tnx
    public final q4e e(m410 m410Var) {
        if (m410Var != null) {
            return this;
        }
        g0(7);
        throw null;
    }

    @Override // defpackage.cw3
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        g0(9);
        throw null;
    }

    @Override // defpackage.jh8, defpackage.xtk
    public final zt8 getVisibility() {
        zt8 zt8Var = this.m;
        if (zt8Var != null) {
            return zt8Var;
        }
        g0(11);
        throw null;
    }

    @Override // defpackage.xtk
    public final boolean isExternal() {
        return this.h;
    }

    @Override // defpackage.q4e
    public final boolean isInfix() {
        return false;
    }

    @Override // defpackage.q4e
    public final boolean isInline() {
        return this.k;
    }

    @Override // defpackage.q4e
    public final boolean isOperator() {
        return false;
    }

    @Override // defpackage.q4e
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.xtk
    public final i6l k() {
        i6l i6lVar = this.i;
        if (i6lVar != null) {
            return i6lVar;
        }
        g0(10);
        throw null;
    }

    @Override // defpackage.fw3
    public final fw3 n(eh8 eh8Var, i6l i6lVar, zt8 zt8Var, ew3 ew3Var) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // defpackage.cw3
    public final Object o(q79 q79Var) {
        return null;
    }

    public final ekr r0() {
        ekr ekrVar = this.j;
        if (ekrVar != null) {
            return ekrVar;
        }
        g0(13);
        throw null;
    }

    public final ArrayList s0(boolean z) {
        ArrayList arrayList = new ArrayList(0);
        for (ekr ekrVar : r0().i()) {
            rb1 getter = z ? ekrVar.getGetter() : ekrVar.getSetter();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    public final boolean t0() {
        return this.g;
    }

    @Override // defpackage.q4e
    public final boolean u() {
        return false;
    }

    public final void u0() {
        this.g = false;
    }

    public final void v0(zt8 zt8Var) {
        this.m = zt8Var;
    }

    @Override // defpackage.tnx
    public final /* bridge */ /* synthetic */ gh8 e(m410 m410Var) {
        e(m410Var);
        return this;
    }
}
