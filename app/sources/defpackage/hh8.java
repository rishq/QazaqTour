package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hh8 extends fh8 implements gh8 {
    public final eh8 e;
    public final ysw f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh8(eh8 eh8Var, zg1 zg1Var, ckl cklVar, ysw yswVar) {
        super(zg1Var, cklVar);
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
        this.e = eh8Var;
        this.f = yswVar;
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 4 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5 || i == 6) ? 2 : 3];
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
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i == 4) {
            objArr[1] = "getOriginal";
        } else if (i == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5 && i != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.gh8
    public ysw c() {
        ysw yswVar = this.f;
        if (yswVar != null) {
            return yswVar;
        }
        g0(6);
        throw null;
    }

    @Override // defpackage.eh8
    public eh8 h() {
        eh8 eh8Var = this.e;
        if (eh8Var != null) {
            return eh8Var;
        }
        g0(5);
        throw null;
    }

    @Override // defpackage.fh8, defpackage.eh8, defpackage.cw3
    public gh8 q0() {
        return this;
    }
}
