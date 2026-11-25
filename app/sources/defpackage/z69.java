package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z69 extends zt8 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z69(dp20 dp20Var, byte b) {
        super(dp20Var);
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0168 A[LOOP:1: B:91:0x0138->B:103:0x0168, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0138 A[ADDED_TO_REGION, LOOP:1: B:91:0x0138->B:103:0x0168, LOOP_START, PHI: r8
  0x0138: PHI (r8v1 eh8) = (r8v0 eh8), (r8v2 eh8) binds: [B:89:0x0135, B:103:0x0168] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x013d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [eh8] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r7v0, types: [eh8, jh8] */
    /* JADX WARN: Type inference failed for: r7v1, types: [eh8] */
    /* JADX WARN: Type inference failed for: r7v2, types: [eh8] */
    /* JADX WARN: Type inference failed for: r7v3, types: [eh8] */
    @Override // defpackage.zt8
    public final boolean a(f3s f3sVar, jh8 jh8Var, eh8 eh8Var) {
        eh8 eh8VarI;
        x9l x9lVar;
        switch (this.b) {
            case 0:
                if (w69.q(jh8Var) && w69.e(eh8Var) != e3o.s) {
                    return a79.d(jh8Var, eh8Var);
                }
                if (jh8Var instanceof n96) {
                    ((n96) jh8Var).h();
                }
                while (jh8Var != 0) {
                    jh8Var = jh8Var.h();
                    if (((jh8Var instanceof x9l) && !w69.l(jh8Var)) || (jh8Var instanceof nro)) {
                        if (jh8Var != 0) {
                            while (eh8Var != null) {
                                if (jh8Var == eh8Var) {
                                    return true;
                                }
                                if (eh8Var instanceof nro) {
                                    eh8Var = eh8Var.h();
                                } else if ((jh8Var instanceof nro) && ((oro) ((nro) jh8Var)).g.equals(((oro) ((nro) eh8Var)).g) && w69.c(eh8Var).equals(w69.c(jh8Var))) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                }
                if (jh8Var != 0) {
                    while (eh8Var != null) {
                        if (jh8Var == eh8Var) {
                            return true;
                        }
                        if (eh8Var instanceof nro) {
                            eh8Var = eh8Var.h();
                        } else if (jh8Var instanceof nro) {
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                if (a79.a.a(f3sVar, jh8Var, eh8Var)) {
                    if (f3sVar == a79.n) {
                        return true;
                    }
                    if (f3sVar != a79.m && (eh8VarI = w69.i(jh8Var, x9l.class, true)) != null && (f3sVar instanceof sgg)) {
                        return ((sgg) f3sVar).a().q0().equals(eh8VarI.q0());
                    }
                }
                return false;
            case 2:
                if (eh8Var == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3", "isVisible"));
                }
                x9l x9lVar2 = (x9l) w69.i(jh8Var, x9l.class, true);
                x9l x9lVar3 = (x9l) w69.i(eh8Var, x9l.class, false);
                if (x9lVar3 != null) {
                    if (x9lVar2 != null && w69.l(x9lVar2) && (x9lVar = (x9l) w69.i(x9lVar2, x9l.class, true)) != null && w69.p(x9lVar3.H(), x9lVar.q0())) {
                        return true;
                    }
                    ?? R = jh8Var instanceof fw3 ? w69.r((fw3) jh8Var) : jh8Var;
                    x9l x9lVar4 = (x9l) w69.i(R, x9l.class, true);
                    if (x9lVar4 != null) {
                        if (w69.p(x9lVar3.H(), x9lVar4.q0()) && f3sVar != a79.o) {
                            if (!(R instanceof fw3) || (R instanceof n96) || f3sVar == a79.n) {
                                return true;
                            }
                            if (f3sVar != a79.m && f3sVar != null) {
                                vmh type = f3sVar.getType();
                                if (w69.p(type, x9lVar3)) {
                                    return true;
                                }
                                mwr.K(type);
                            }
                        }
                        return a(f3sVar, jh8Var, x9lVar3.h());
                    }
                }
                return false;
            case 3:
                if (!w69.c(eh8Var).r(w69.c(jh8Var))) {
                    return false;
                }
                a79.p.getClass();
                return true;
            case 4:
                return true;
            case 5:
                throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
            case 6:
                throw new IllegalStateException("Visibility is unknown yet");
            case 7:
            default:
                return false;
        }
    }
}
