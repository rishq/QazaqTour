package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class awh extends fh8 implements e3s {
    public final /* synthetic */ byte e = 1;
    public final eh8 f;
    public final f3s g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awh(eh8 eh8Var, x0 x0Var, zg1 zg1Var, ckl cklVar) {
        super(zg1Var, cklVar);
        if (eh8Var == null) {
            g0(3);
            throw null;
        }
        if (zg1Var == null) {
            g0(5);
            throw null;
        }
        if (cklVar == null) {
            g0(6);
            throw null;
        }
        this.f = eh8Var;
        this.g = x0Var;
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i == 7) {
            objArr[1] = "getValue";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 7 && i != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static /* synthetic */ void q0(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // defpackage.cw3
    public final e3s E() {
        return null;
    }

    @Override // defpackage.cw3
    public final boolean N() {
        return false;
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.g(this, obj);
    }

    @Override // defpackage.gh8
    public final ysw c() {
        return ysw.P0;
    }

    @Override // defpackage.cw3
    public final vmh getReturnType() {
        return getType();
    }

    @Override // defpackage.ac20
    public final vmh getType() {
        vmh type = getValue().getType();
        if (type != null) {
            return type;
        }
        q0(6);
        throw null;
    }

    @Override // defpackage.cw3
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        q0(5);
        throw null;
    }

    @Override // defpackage.e3s
    public final f3s getValue() {
        byte b = this.e;
        f3s f3sVar = this.g;
        switch (b) {
            case 0:
                return (sgg) f3sVar;
            default:
                x0 x0Var = (x0) f3sVar;
                if (x0Var != null) {
                    return x0Var;
                }
                g0(7);
                throw null;
        }
    }

    @Override // defpackage.jh8, defpackage.xtk
    public final zt8 getVisibility() {
        z69 z69Var = a79.f;
        if (z69Var != null) {
            return z69Var;
        }
        q0(9);
        throw null;
    }

    @Override // defpackage.eh8
    public final eh8 h() {
        byte b = this.e;
        eh8 eh8Var = this.f;
        switch (b) {
            case 0:
                return (x9l) eh8Var;
            default:
                if (eh8Var != null) {
                    return eh8Var;
                }
                g0(8);
                throw null;
        }
    }

    @Override // defpackage.cw3
    public final Collection i() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        q0(8);
        throw null;
    }

    @Override // defpackage.tnx
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public final awh e(m410 m410Var) {
        if (m410Var == null) {
            q0(3);
            throw null;
        }
        if (!m410Var.a.e()) {
            vmh vmhVarH = h() instanceof x9l ? m410Var.h(getType(), sc20.OUT_VARIANCE) : m410Var.h(getType(), sc20.INVARIANT);
            if (vmhVarH == null) {
                return null;
            }
            if (vmhVarH != getType()) {
                return new awh(h(), new yo00(vmhVarH), getAnnotations());
            }
        }
        return this;
    }

    @Override // defpackage.fh8, defpackage.df1
    public String toString() {
        switch (this.e) {
            case 0:
                return "class " + ((x9l) this.f).getName() + "::this";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.cw3
    public final List x() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        q0(7);
        throw null;
    }

    @Override // defpackage.fh8, defpackage.eh8, defpackage.cw3
    /* JADX INFO: renamed from: a */
    public final eh8 q0() {
        return this;
    }

    public awh(x9l x9lVar) {
        super(ofj.d, vww.d);
        this.f = x9lVar;
        this.g = new sgg(x9lVar);
    }

    @Override // defpackage.fh8, defpackage.eh8, defpackage.cw3
    /* JADX INFO: renamed from: a */
    public final cw3 q0() {
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public awh(eh8 eh8Var, x0 x0Var, zg1 zg1Var) {
        this(eh8Var, x0Var, zg1Var, vww.d);
        if (eh8Var == null) {
            g0(0);
            throw null;
        }
        if (zg1Var != null) {
        } else {
            g0(2);
            throw null;
        }
    }
}
