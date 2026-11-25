package defpackage;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class q3 extends k6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(int i, zg1 zg1Var, eh8 eh8Var, fcj fcjVar, ckl cklVar, sc20 sc20Var, boolean z) {
        super(i, zg1Var, eh8Var, fcjVar, cklVar, sc20Var, z);
        if (fcjVar == null) {
            g0(0);
            throw null;
        }
        if (eh8Var == null) {
            g0(1);
            throw null;
        }
        if (sc20Var != null) {
        } else {
            g0(4);
            throw null;
        }
    }

    public static /* synthetic */ void g0(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // defpackage.fh8, defpackage.df1
    public final String toString() {
        String str = "";
        String str2 = this.h ? "reified " : "";
        if (s() != sc20.INVARIANT) {
            str = s() + ServerSentEventKt.SPACE;
        }
        return str2 + str + getName();
    }
}
