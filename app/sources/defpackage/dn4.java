package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class dn4 extends l1 {
    public final eh8 f;
    public final ysw g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn4(fcj fcjVar, eh8 eh8Var, ckl cklVar, ysw yswVar) {
        super(fcjVar, cklVar);
        if (fcjVar == null) {
            p0(0);
            throw null;
        }
        if (eh8Var == null) {
            p0(1);
            throw null;
        }
        if (cklVar == null) {
            p0(2);
            throw null;
        }
        this.f = eh8Var;
        this.g = yswVar;
    }

    public static /* synthetic */ void p0(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i == 2) {
            objArr[0] = "name";
        } else if (i == 3) {
            objArr[0] = "source";
        } else if (i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.gh8
    public final ysw c() {
        ysw yswVar = this.g;
        if (yswVar != null) {
            return yswVar;
        }
        p0(5);
        throw null;
    }

    @Override // defpackage.eh8
    public final eh8 h() {
        eh8 eh8Var = this.f;
        if (eh8Var != null) {
            return eh8Var;
        }
        p0(4);
        throw null;
    }

    @Override // defpackage.xtk
    public boolean isExternal() {
        return false;
    }
}
