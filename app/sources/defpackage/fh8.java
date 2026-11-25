package defpackage;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class fh8 extends df1 implements eh8 {
    public final ckl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh8(zg1 zg1Var, ckl cklVar) {
        super(zg1Var);
        if (zg1Var == null) {
            g0(0);
            throw null;
        }
        if (cklVar == null) {
            g0(1);
            throw null;
        }
        this.d = cklVar;
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 5 || i == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i != 2 && i != 3) {
            if (i == 4) {
                objArr[2] = "toString";
            } else if (i != 5 && i != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static String p0(eh8 eh8Var) {
        try {
            return p69.e.o(eh8Var) + "[" + eh8Var.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(eh8Var)) + "]";
        } catch (Throwable unused) {
            return eh8Var.getClass().getSimpleName() + ServerSentEventKt.SPACE + eh8Var.getName();
        }
    }

    @Override // defpackage.eh8
    public final ckl getName() {
        ckl cklVar = this.d;
        if (cklVar != null) {
            return cklVar;
        }
        g0(2);
        throw null;
    }

    @Override // defpackage.df1
    public String toString() {
        return p0(this);
    }

    /* JADX INFO: renamed from: a */
    public eh8 q0() {
        return this;
    }
}
