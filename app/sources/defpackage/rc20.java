package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class rc20 extends hh8 implements qc20 {
    public vmh g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc20(eh8 eh8Var, zg1 zg1Var, ckl cklVar, vmh vmhVar, ysw yswVar) {
        super(eh8Var, zg1Var, cklVar, yswVar);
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
        if (yswVar == null) {
            g0(3);
            throw null;
        }
        this.g = vmhVar;
    }

    public static /* synthetic */ void g0(int i) {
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
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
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
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public e3s E() {
        return null;
    }

    public boolean N() {
        return false;
    }

    public List U() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        g0(9);
        throw null;
    }

    public vmh getReturnType() {
        vmh type = getType();
        if (type != null) {
            return type;
        }
        g0(10);
        throw null;
    }

    @Override // defpackage.ac20
    public final vmh getType() {
        vmh vmhVar = this.g;
        if (vmhVar != null) {
            return vmhVar;
        }
        g0(4);
        throw null;
    }

    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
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
        g0(6);
        throw null;
    }
}
