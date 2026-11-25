package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class t94 {
    public static final bx9 a = new bx9(new au1((byte) 25), (byte) 1);

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final ra4 ra4Var, rk5 rk5Var, final int i) {
        int i2;
        f6s f6sVarE;
        Function2 function2;
        List listJ;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-419451224);
        int i3 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i3 == 0) {
            i2 = (wceVar.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(ra4Var) ? 32 : 16;
        }
        final byte b = 1;
        final byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            String str = ra4Var.a;
            wceVar.F0(-1811392856);
            wceVar.w(false);
            yh6 yh6Var = ofj.g;
            l7l l7lVar = l7l.b;
            p45.c(str, null, fk3Var.b(l7lVar), null, yh6Var, wceVar, 1572864, 4024);
            mx8 mx8Var = zfx.a;
            long jD = w19.d.d(wceVar);
            int i4 = s94.a[ra4Var.b.ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    long j = vz4.i;
                    listJ = iz4.j(new vz4(j), new vz4(j), new vz4(jD));
                } else if (i4 != 3) {
                    k530.a();
                    return;
                } else {
                    vz4 vz4Var = new vz4(jD);
                    long j2 = vz4.i;
                    listJ = iz4.j(vz4Var, new vz4(j2), new vz4(j2), new vz4(jD));
                }
                rj3.a(yg8.m(fk3Var.b(l7lVar), ofj.M(listJ, 0.0f, 0.0f, 14), null, 0.0f, 6), wceVar, 0);
            } else {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: r94
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = b2;
                            int i5 = i;
                            ra4 ra4Var2 = ra4Var;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    t94.a(ra4Var2, rk5Var2, p45.i0(i5 | 1));
                                    break;
                                default:
                                    t94.a(ra4Var2, rk5Var2, p45.i0(i5 | 1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2() { // from class: r94
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b;
                    int i5 = i;
                    ra4 ra4Var2 = ra4Var;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            t94.a(ra4Var2, rk5Var2, p45.i0(i5 | 1));
                            break;
                        default:
                            t94.a(ra4Var2, rk5Var2, p45.i0(i5 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }
}
