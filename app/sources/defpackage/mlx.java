package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mlx implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nmx c;

    public /* synthetic */ mlx(nmx nmxVar, byte b) {
        this.b = b;
        this.c = nmxVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v22 */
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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        Object value8;
        Object value9;
        Object value10;
        Object value11;
        Object value12;
        ybc ybcVar;
        byte b = this.b;
        ejx ejxVar = ejx.b;
        byte b2 = 1;
        byte b3 = 0;
        beq beqVar = 0;
        ffc oecVar = null;
        nmx nmxVar = this.c;
        switch (b) {
            case 0:
                ddc ddcVar = (ddc) obj;
                ddcVar.getClass();
                qmx qmxVar = nmxVar.h;
                b6x b6xVar = nmxVar.c;
                e6x e6xVar = b6xVar.c;
                if (ddcVar.equals(zcc.INSTANCE)) {
                    do {
                        value11 = e6xVar.getValue();
                        ((omx) b6xVar.U4()).getClass();
                    } while (!e6xVar.k(value11, omx.c(nmxVar.U4(), null, null, false, new xqr(null, ejxVar), false, false, null, false, null, 503)));
                    Unit unit = Unit.a;
                } else {
                    boolean z = ddcVar instanceof lcc;
                    fjx fjxVar = fjx.b;
                    if (z) {
                        do {
                            value9 = e6xVar.getValue();
                            ((omx) b6xVar.U4()).getClass();
                        } while (!e6xVar.k(value9, qmx.e(nmxVar.U4(), fjxVar)));
                        ln1.f0(a930.G(nmxVar), null, null, new jmx(nmxVar, ddcVar, beqVar, b3), 3);
                    } else if (ddcVar instanceof icc) {
                        do {
                            value8 = e6xVar.getValue();
                            ((omx) b6xVar.U4()).getClass();
                        } while (!e6xVar.k(value8, omx.c(nmxVar.U4(), null, null, false, null, false, false, null, false, u2j.Q((icc) ddcVar), ModuleDescriptor.MODULE_VERSION)));
                        nmx.L6(nmxVar, false, false, 3);
                        Unit unit2 = Unit.a;
                    } else if (ddcVar instanceof vcc) {
                        ceq ceqVar = nmxVar.U4().b;
                        beq beqVar2 = ceqVar instanceof beq ? (beq) ceqVar : null;
                        if (beqVar2 != null) {
                            nmxVar.H6(((vcc) ddcVar).a, beqVar2);
                            Unit unit3 = Unit.a;
                        }
                        Unit unit4 = Unit.a;
                    } else if (ddcVar instanceof ycc) {
                        ceq ceqVar2 = nmxVar.U4().b;
                        beq beqVar3 = ceqVar2 instanceof beq ? (beq) ceqVar2 : null;
                        if (beqVar3 != null) {
                            nmxVar.H6(((ycc) ddcVar).a, beqVar3);
                            Unit unit5 = Unit.a;
                        }
                        Unit unit6 = Unit.a;
                    } else if (ddcVar instanceof cdc) {
                        ceq ceqVar3 = nmxVar.U4().b;
                        beqVar = ceqVar3 instanceof beq ? (beq) ceqVar3 : 0;
                        if (beqVar != 0) {
                            nmxVar.H6(((cdc) ddcVar).a, beqVar);
                            Unit unit7 = Unit.a;
                        }
                        Unit unit8 = Unit.a;
                    } else if (ddcVar instanceof fcc) {
                        do {
                            value7 = e6xVar.getValue();
                            ((omx) b6xVar.U4()).getClass();
                        } while (!e6xVar.k(value7, qmx.e(nmxVar.U4(), ejxVar)));
                        ln1.f0(a930.G(nmxVar), null, null, new jmx(nmxVar, ddcVar, beqVar, b2), 3);
                    } else {
                        if (!(ddcVar instanceof scc)) {
                            k530.a();
                            return null;
                        }
                        scc sccVar = (scc) ddcVar;
                        if (sccVar.equals(rcc.INSTANCE)) {
                            do {
                                value5 = e6xVar.getValue();
                                ((omx) b6xVar.U4()).getClass();
                            } while (!e6xVar.k(value5, qmx.e(nmxVar.U4(), fjxVar)));
                            do {
                                value6 = e6xVar.getValue();
                                ((omx) b6xVar.U4()).getClass();
                            } while (!e6xVar.k(value6, qmx.f(nmxVar.U4())));
                        } else if (sccVar.equals(qcc.INSTANCE)) {
                            do {
                                value3 = e6xVar.getValue();
                                ((omx) b6xVar.U4()).getClass();
                            } while (!e6xVar.k(value3, qmx.e(nmxVar.U4(), ejxVar)));
                            do {
                                value4 = e6xVar.getValue();
                                ((omx) b6xVar.U4()).getClass();
                            } while (!e6xVar.k(value4, qmx.f(nmxVar.U4())));
                        } else if (sccVar.equals(pcc.INSTANCE)) {
                            do {
                                value2 = e6xVar.getValue();
                                ((omx) b6xVar.U4()).getClass();
                            } while (!e6xVar.k(value2, omx.c(nmxVar.U4(), null, wd9.a, false, null, false, false, null, false, null, 493)));
                        } else {
                            if (!sccVar.equals(occ.INSTANCE)) {
                                k530.a();
                                return null;
                            }
                            ae9 ae9VarD = qmx.d(smx.IOS, ejxVar);
                            if (ae9VarD != null) {
                                do {
                                    value = e6xVar.getValue();
                                    ((omx) b6xVar.U4()).getClass();
                                } while (!e6xVar.k(value, omx.c(nmxVar.U4(), null, ae9VarD, false, null, false, false, null, false, null, 493)));
                            }
                        }
                        Unit unit9 = Unit.a;
                    }
                }
                do {
                    value10 = e6xVar.getValue();
                    ((omx) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value10, omx.c(nmxVar.U4(), null, null, false, null, false, false, null, false, null, 383)));
                return Unit.a;
            case 1:
                ((r8i) obj).getClass();
                if (nmxVar.U4().i) {
                    b6x b6xVar2 = nmxVar.c;
                    e6x e6xVar2 = b6xVar2.c;
                    do {
                        value12 = e6xVar2.getValue();
                        ((omx) b6xVar2.U4()).getClass();
                    } while (!e6xVar2.k(value12, omx.c(nmxVar.U4(), null, null, false, null, false, false, null, false, null, 383)));
                    if (!(nmxVar.U4().b instanceof beq)) {
                        nmx.L6(nmxVar, false, false, 3);
                    }
                }
                xqr xqrVar = nmxVar.U4().e;
                jk4 jk4Var = xqrVar != null ? xqrVar.b : null;
                if (jk4Var != null && jk4Var.a) {
                    nmx.L6(nmxVar, false, jk4Var.equals(ejxVar), 1);
                }
                return new ql((byte) 7);
            case 2:
                qn10 qn10Var = (qn10) obj;
                qn10Var.getClass();
                nmxVar.G6(new glx(qn10Var));
                return Unit.a;
            case 3:
                ((omx) obj).getClass();
                omx omxVarU4 = nmxVar.U4();
                ybc ybcVar2 = nmxVar.U4().h;
                if (ybcVar2 != null) {
                    cpy cpyVar = ybcVar2.a;
                    cpy cpyVar2 = ybcVar2.b;
                    Long l = ybcVar2.d;
                    i1r i1rVar = ybcVar2.e;
                    cpyVar.getClass();
                    i1rVar.getClass();
                    ybcVar = new ybc(cpyVar, cpyVar2, false, l, i1rVar);
                } else {
                    ybcVar = null;
                }
                return omx.c(omxVarU4, null, null, false, null, false, false, ybcVar, false, null, 447);
            case 4:
                beq beqVar4 = (beq) obj;
                beqVar4.getClass();
                ybc ybcVar3 = nmxVar.U4().h;
                if (ybcVar3 != null) {
                    wdq wdqVar = beqVar4.a;
                    jeq jeqVar = wdqVar.b;
                    if (Intrinsics.f(jeqVar, eeq.a)) {
                        nnx nnxVar = wdqVar.a;
                        Long l2 = ybcVar3.d;
                        oecVar = new wec(nnxVar, l2 != null ? l2.longValue() : 0L);
                    } else if (Intrinsics.f(jeqVar, feq.a)) {
                        oecVar = new sec(wdqVar.a);
                    } else if (Intrinsics.f(jeqVar, heq.a) || Intrinsics.f(jeqVar, ieq.a)) {
                        oecVar = new oec(wdqVar.a);
                    }
                    if (oecVar != null) {
                        nmxVar.J6(oecVar);
                    }
                }
                return Unit.a;
            default:
                qmx qmxVar2 = nmxVar.h;
                omx omxVarU5 = nmxVar.U4();
                omxVarU5.getClass();
                ceq ceqVar4 = omxVarU5.b;
                ceqVar4.getClass();
                return omx.c(omxVarU5, null, null, false, new xqr(((beq) ceqVar4).a.a, new ijx(false)), true, false, null, false, null, 487);
        }
    }
}
