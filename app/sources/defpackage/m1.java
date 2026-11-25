package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m1 extends h6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(fcj fcjVar) {
        super(fcjVar);
        if (fcjVar != null) {
        } else {
            i(0);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public static /* synthetic */ void i(int i) {
        String str = (i == 1 || i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 3 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i == 2) {
            objArr[0] = "classifier";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i == 3 || i == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i != 1) {
            if (i == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i != 3 && i != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 3 && i != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.h6
    public final vmh b() {
        x9l x9lVarJ = j();
        if (x9lVarJ == null) {
            zkh.a(107);
            throw null;
        }
        ckl cklVar = zkh.e;
        if (zkh.b(x9lVarJ, j2x.a) || zkh.b(x9lVarJ, j2x.b)) {
            return null;
        }
        return d().e();
    }

    @Override // defpackage.y210
    public final zkh d() {
        zkh zkhVarE = y69.e(j());
        if (zkhVarE != null) {
            return zkhVarE;
        }
        i(1);
        throw null;
    }

    @Override // defpackage.h6
    public final boolean g(do4 do4Var) {
        boolean z;
        if (do4Var instanceof x9l) {
            x9l x9lVarJ = j();
            x9lVarJ.getClass();
            if (!Intrinsics.f(x9lVarJ.getName(), do4Var.getName())) {
                z = false;
                break;
            }
            eh8 eh8VarH = x9lVarJ.h();
            eh8 eh8VarH2 = do4Var.h();
            while (true) {
                if (eh8VarH != null && eh8VarH2 != null) {
                    if (!(eh8VarH instanceof z9l)) {
                        if (!(eh8VarH2 instanceof z9l)) {
                            if (eh8VarH instanceof nro) {
                                if (!(eh8VarH2 instanceof nro) || !Intrinsics.f(((oro) ((nro) eh8VarH)).g, ((oro) ((nro) eh8VarH2)).g)) {
                                    break;
                                }
                            } else if (!(eh8VarH2 instanceof nro) && Intrinsics.f(eh8VarH.getName(), eh8VarH2.getName())) {
                                eh8VarH = eh8VarH.h();
                                eh8VarH2 = eh8VarH2.h();
                            }
                        }
                        z = false;
                        break;
                    }
                    z = eh8VarH2 instanceof z9l;
                    break;
                }
                z = true;
                break;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public abstract x9l j();
}
