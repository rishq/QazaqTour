package defpackage;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zcy extends lwx implements Function2 {
    public tev h;
    public lcy i;
    public ddy j;
    public tev k;
    public long l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public byte q;
    public final /* synthetic */ ddy r;
    public final /* synthetic */ dcy s;
    public final /* synthetic */ to6 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zcy(ddy ddyVar, dcy dcyVar, to6 to6Var, Continuation continuation) {
        super(2, continuation);
        this.r = ddyVar;
        this.s = dcyVar;
        this.t = to6Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new zcy(this.r, this.s, this.t, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((zcy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0155  */
    /* JADX WARN: Code duplicated, block: B:56:0x0157  */
    /* JADX WARN: Code duplicated, block: B:59:0x015e  */
    /* JADX WARN: Code duplicated, block: B:62:0x017a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0188  */
    /* JADX WARN: Code duplicated, block: B:66:0x018f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0193  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01df  */
    /* JADX WARN: Code duplicated, block: B:80:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:83:0x023f  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objR0;
        tev tevVar;
        Object objI;
        tev tevVar2;
        lcy lcyVar;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        lcy lcyVar2;
        ddy ddyVar;
        boolean z4;
        tev tevVar3;
        Object objInvoke;
        tev tevVar4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        ddy ddyVar2;
        tev tevVar5;
        int i;
        int i2;
        Object objM;
        boolean z9;
        tev tevVar6;
        lcy lcyVar3;
        hcy hcyVar;
        boolean z10;
        tev tevVar7;
        lcy lcyVar4;
        y1x y1xVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.q;
        dcy dcyVar = this.s;
        ddy ddyVar3 = this.r;
        if (b == 0) {
            hzg.W(obj);
            unm unmVar = ddyVar3.b;
            yev yevVar = dcyVar.b;
            this.q = (byte) 1;
            if (yevVar instanceof uev) {
                objR0 = new oev(new pev(((uev) yevVar).a));
            } else if (yevVar instanceof vev) {
                ilq ilqVar = ((vev) yevVar).a;
                pev pevVar = new pev(ilqVar.g);
                long j2 = ilqVar.a;
                String str = ilqVar.b;
                String str2 = ilqVar.e;
                objR0 = new qev(pevVar, j2, str, str2 == null ? null : str2);
            } else if (yevVar instanceof xev) {
                eu20 eu20Var = ((xev) yevVar).a;
                objR0 = new sev(zfj.W(eu20Var.j), eu20Var.i, eu20Var.l);
            } else {
                if (!(yevVar instanceof wev)) {
                    k530.a();
                    return null;
                }
                gf00 gf00Var = ((wev) yevVar).a;
                if (gf00Var instanceof ef00) {
                    objR0 = unmVar.R0(gf00Var, ((ef00) gf00Var).j, this);
                } else if (gf00Var instanceof cf00) {
                    objR0 = unmVar.G0(gf00Var, ((cf00) gf00Var).j, this);
                } else {
                    if (!(gf00Var instanceof df00)) {
                        k530.a();
                        return null;
                    }
                    df00 df00Var = (df00) gf00Var;
                    r30 r30Var = (r30) CollectionsKt.firstOrNull(df00Var.p);
                    v30 v30Var = (v30) CollectionsKt.firstOrNull(df00Var.q);
                    if (r30Var != null) {
                        objR0 = unmVar.G0(df00Var, r30Var.a, this);
                    } else {
                        objR0 = v30Var != null ? unmVar.R0(df00Var, v30Var.a, this) : new oev(zfj.W(df00Var.k));
                    }
                }
            }
            if (objR0 != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
            objR0 = obj;
        } else {
            if (b == 2) {
                tevVar = this.h;
                hzg.W(obj);
                objI = obj;
                tevVar2 = tevVar;
                lcyVar = (lcy) objI;
                j = dcyVar.c;
                z = lcyVar.a;
                if (lcyVar.b != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = lcyVar.c;
                if (tevVar2 instanceof sev) {
                    lcyVar2 = lcyVar;
                    ddyVar = ddyVar3;
                    z4 = z3;
                    tevVar3 = tevVar2;
                    boolean z11 = z4;
                    z7 = z2;
                    z8 = z11;
                    tev tevVar8 = tevVar3;
                    ddyVar2 = ddyVar;
                    tevVar5 = tevVar8;
                    tevVar4 = tevVar2;
                    z5 = z;
                    i = 0;
                    i550 i550Var = ddyVar3.k;
                    vie vieVar = tevVar5.c().a;
                    vie vieVar2 = lcyVar2.b;
                    boolean z12 = lcyVar2.a;
                    this.h = tevVar5;
                    this.i = lcyVar2;
                    this.j = ddyVar2;
                    this.k = tevVar4;
                    this.l = j;
                    this.m = z5;
                    this.n = z7;
                    this.o = z8;
                    this.p = i;
                    i2 = i;
                    this.q = (byte) 4;
                    objM = i550Var.m(vieVar, vieVar2, z12, this);
                    if (objM != vo6Var) {
                        z9 = z5;
                        tevVar6 = tevVar5;
                        lcyVar3 = lcyVar2;
                        boolean z13 = z8;
                        boolean z14 = z7;
                        tev tevVar9 = tevVar4;
                        long j3 = j;
                        boolean zBooleanValue = ((Boolean) objM).booleanValue();
                        if (i2 != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        hcyVar = new hcy(tevVar9, j3, cfv.a, z9, z14, z13, z10, zBooleanValue);
                        this.h = tevVar6;
                        this.i = lcyVar3;
                        this.j = null;
                        this.k = null;
                        this.q = (byte) 5;
                        if (ddyVar2.k(hcyVar, this) != vo6Var) {
                            tevVar7 = tevVar6;
                            lcyVar4 = lcyVar3;
                        }
                    }
                } else {
                    Function1 function1 = dcyVar.d;
                    this.h = tevVar2;
                    this.i = lcyVar;
                    this.j = ddyVar3;
                    this.k = tevVar2;
                    this.l = j;
                    this.m = z;
                    this.n = z2;
                    this.o = z3;
                    this.q = (byte) 3;
                    objInvoke = function1.invoke(this);
                    if (objInvoke != vo6Var) {
                        tevVar4 = tevVar2;
                        lcyVar2 = lcyVar;
                        ddyVar = ddyVar3;
                        z5 = z;
                        z6 = z3;
                        tevVar3 = tevVar4;
                        if (((Boolean) objInvoke).booleanValue()) {
                            tev tevVar10 = tevVar3;
                            ddyVar2 = ddyVar;
                            tevVar5 = tevVar10;
                            z7 = z2;
                            z8 = z6;
                            i = 1;
                        } else {
                            z4 = z6;
                            z = z5;
                            tevVar2 = tevVar4;
                            boolean z15 = z4;
                            z7 = z2;
                            z8 = z15;
                            tev tevVar11 = tevVar3;
                            ddyVar2 = ddyVar;
                            tevVar5 = tevVar11;
                            tevVar4 = tevVar2;
                            z5 = z;
                            i = 0;
                        }
                        i550 i550Var2 = ddyVar3.k;
                        vie vieVar3 = tevVar5.c().a;
                        vie vieVar4 = lcyVar2.b;
                        boolean z16 = lcyVar2.a;
                        this.h = tevVar5;
                        this.i = lcyVar2;
                        this.j = ddyVar2;
                        this.k = tevVar4;
                        this.l = j;
                        this.m = z5;
                        this.n = z7;
                        this.o = z8;
                        this.p = i;
                        i2 = i;
                        this.q = (byte) 4;
                        objM = i550Var2.m(vieVar3, vieVar4, z16, this);
                        if (objM != vo6Var) {
                            z9 = z5;
                            tevVar6 = tevVar5;
                            lcyVar3 = lcyVar2;
                            boolean z17 = z8;
                            boolean z18 = z7;
                            tev tevVar12 = tevVar4;
                            long j4 = j;
                            boolean zBooleanValue2 = ((Boolean) objM).booleanValue();
                            if (i2 != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            hcyVar = new hcy(tevVar12, j4, cfv.a, z9, z18, z17, z10, zBooleanValue2);
                            this.h = tevVar6;
                            this.i = lcyVar3;
                            this.j = null;
                            this.k = null;
                            this.q = (byte) 5;
                            if (ddyVar2.k(hcyVar, this) != vo6Var) {
                                tevVar7 = tevVar6;
                                lcyVar4 = lcyVar3;
                            }
                        }
                    }
                }
                return vo6Var;
            }
            if (b == 3) {
                z6 = this.o;
                z2 = this.n;
                boolean z19 = this.m;
                j = this.l;
                tev tevVar13 = this.k;
                ddy ddyVar4 = this.j;
                lcy lcyVar5 = this.i;
                tevVar3 = this.h;
                hzg.W(obj);
                lcyVar2 = lcyVar5;
                ddyVar = ddyVar4;
                tevVar4 = tevVar13;
                z5 = z19;
                objInvoke = obj;
                if (((Boolean) objInvoke).booleanValue()) {
                    tev tevVar14 = tevVar3;
                    ddyVar2 = ddyVar;
                    tevVar5 = tevVar14;
                    z7 = z2;
                    z8 = z6;
                    i = 1;
                } else {
                    z4 = z6;
                    z = z5;
                    tevVar2 = tevVar4;
                    boolean z110 = z4;
                    z7 = z2;
                    z8 = z110;
                    tev tevVar15 = tevVar3;
                    ddyVar2 = ddyVar;
                    tevVar5 = tevVar15;
                    tevVar4 = tevVar2;
                    z5 = z;
                    i = 0;
                }
                i550 i550Var3 = ddyVar3.k;
                vie vieVar5 = tevVar5.c().a;
                vie vieVar6 = lcyVar2.b;
                boolean z111 = lcyVar2.a;
                this.h = tevVar5;
                this.i = lcyVar2;
                this.j = ddyVar2;
                this.k = tevVar4;
                this.l = j;
                this.m = z5;
                this.n = z7;
                this.o = z8;
                this.p = i;
                i2 = i;
                this.q = (byte) 4;
                objM = i550Var3.m(vieVar5, vieVar6, z111, this);
                if (objM != vo6Var) {
                    z9 = z5;
                    tevVar6 = tevVar5;
                    lcyVar3 = lcyVar2;
                    boolean z112 = z8;
                    boolean z113 = z7;
                    tev tevVar16 = tevVar4;
                    long j5 = j;
                    boolean zBooleanValue3 = ((Boolean) objM).booleanValue();
                    if (i2 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    hcyVar = new hcy(tevVar16, j5, cfv.a, z9, z113, z112, z10, zBooleanValue3);
                    this.h = tevVar6;
                    this.i = lcyVar3;
                    this.j = null;
                    this.k = null;
                    this.q = (byte) 5;
                    if (ddyVar2.k(hcyVar, this) != vo6Var) {
                        tevVar7 = tevVar6;
                        lcyVar4 = lcyVar3;
                    }
                }
                return vo6Var;
            }
            if (b == 4) {
                int i3 = this.p;
                z8 = this.o;
                z7 = this.n;
                boolean z20 = this.m;
                j = this.l;
                tevVar4 = this.k;
                ddyVar2 = this.j;
                lcyVar3 = this.i;
                tevVar6 = this.h;
                hzg.W(obj);
                i2 = i3;
                z9 = z20;
                objM = obj;
                boolean z114 = z8;
                boolean z115 = z7;
                tev tevVar17 = tevVar4;
                long j6 = j;
                boolean zBooleanValue4 = ((Boolean) objM).booleanValue();
                if (i2 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                hcyVar = new hcy(tevVar17, j6, cfv.a, z9, z115, z114, z10, zBooleanValue4);
                this.h = tevVar6;
                this.i = lcyVar3;
                this.j = null;
                this.k = null;
                this.q = (byte) 5;
                if (ddyVar2.k(hcyVar, this) != vo6Var) {
                    tevVar7 = tevVar6;
                    lcyVar4 = lcyVar3;
                }
                return vo6Var;
            }
            if (b != 5) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lcyVar4 = this.i;
            tev tevVar18 = this.h;
            hzg.W(obj);
            tevVar7 = tevVar18;
        }
        ddyVar3.C.invoke(new v3m(lcyVar4.a, aij.N(tevVar7), aij.M(tevVar7), tevVar7.c().a.b, tevVar7.c().a.c));
        ddyVar3.s.a(tay.a);
        m45 m45Var = ddyVar3.c;
        k3v k3vVar = new k3v(ddyVar3, tevVar7, (Continuation) null, (byte) 26);
        to6 to6Var = this.t;
        to6Var.getClass();
        y1xVar = (y1x) m45Var.i;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        m45Var.i = ln1.f0(to6Var, (io6) m45Var.g, null, new ia(m45Var, tevVar7, k3vVar, null, (byte) 28), 2);
        return Unit.a;
        tevVar = (tev) objR0;
        this.h = tevVar;
        this.q = (byte) 2;
        objI = ddyVar3.i(this);
        if (objI != vo6Var) {
            tevVar2 = tevVar;
            lcyVar = (lcy) objI;
            j = dcyVar.c;
            z = lcyVar.a;
            if (lcyVar.b != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = lcyVar.c;
            if (tevVar2 instanceof sev) {
                Function1 function2 = dcyVar.d;
                this.h = tevVar2;
                this.i = lcyVar;
                this.j = ddyVar3;
                this.k = tevVar2;
                this.l = j;
                this.m = z;
                this.n = z2;
                this.o = z3;
                this.q = (byte) 3;
                objInvoke = function2.invoke(this);
                if (objInvoke != vo6Var) {
                    tevVar4 = tevVar2;
                    lcyVar2 = lcyVar;
                    ddyVar = ddyVar3;
                    z5 = z;
                    z6 = z3;
                    tevVar3 = tevVar4;
                    if (((Boolean) objInvoke).booleanValue()) {
                        tev tevVar19 = tevVar3;
                        ddyVar2 = ddyVar;
                        tevVar5 = tevVar19;
                        z7 = z2;
                        z8 = z6;
                        i = 1;
                    } else {
                        z4 = z6;
                        z = z5;
                        tevVar2 = tevVar4;
                        boolean z116 = z4;
                        z7 = z2;
                        z8 = z116;
                        tev tevVar110 = tevVar3;
                        ddyVar2 = ddyVar;
                        tevVar5 = tevVar110;
                        tevVar4 = tevVar2;
                        z5 = z;
                        i = 0;
                    }
                    i550 i550Var4 = ddyVar3.k;
                    vie vieVar7 = tevVar5.c().a;
                    vie vieVar8 = lcyVar2.b;
                    boolean z117 = lcyVar2.a;
                    this.h = tevVar5;
                    this.i = lcyVar2;
                    this.j = ddyVar2;
                    this.k = tevVar4;
                    this.l = j;
                    this.m = z5;
                    this.n = z7;
                    this.o = z8;
                    this.p = i;
                    i2 = i;
                    this.q = (byte) 4;
                    objM = i550Var4.m(vieVar7, vieVar8, z117, this);
                    if (objM != vo6Var) {
                        z9 = z5;
                        tevVar6 = tevVar5;
                        lcyVar3 = lcyVar2;
                        boolean z118 = z8;
                        boolean z119 = z7;
                        tev tevVar111 = tevVar4;
                        long j7 = j;
                        boolean zBooleanValue5 = ((Boolean) objM).booleanValue();
                        if (i2 != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        hcyVar = new hcy(tevVar111, j7, cfv.a, z9, z119, z118, z10, zBooleanValue5);
                        this.h = tevVar6;
                        this.i = lcyVar3;
                        this.j = null;
                        this.k = null;
                        this.q = (byte) 5;
                        if (ddyVar2.k(hcyVar, this) != vo6Var) {
                            tevVar7 = tevVar6;
                            lcyVar4 = lcyVar3;
                            ddyVar3.C.invoke(new v3m(lcyVar4.a, aij.N(tevVar7), aij.M(tevVar7), tevVar7.c().a.b, tevVar7.c().a.c));
                            ddyVar3.s.a(tay.a);
                            m45 m45Var2 = ddyVar3.c;
                            k3v k3vVar2 = new k3v(ddyVar3, tevVar7, (Continuation) null, (byte) 26);
                            to6 to6Var2 = this.t;
                            to6Var2.getClass();
                            y1xVar = (y1x) m45Var2.i;
                            if (y1xVar != null) {
                                y1xVar.a(null);
                            }
                            m45Var2.i = ln1.f0(to6Var2, (io6) m45Var2.g, null, new ia(m45Var2, tevVar7, k3vVar2, null, (byte) 28), 2);
                            return Unit.a;
                        }
                    }
                }
            } else {
                lcyVar2 = lcyVar;
                ddyVar = ddyVar3;
                z4 = z3;
                tevVar3 = tevVar2;
                boolean z1110 = z4;
                z7 = z2;
                z8 = z1110;
                tev tevVar112 = tevVar3;
                ddyVar2 = ddyVar;
                tevVar5 = tevVar112;
                tevVar4 = tevVar2;
                z5 = z;
                i = 0;
                i550 i550Var5 = ddyVar3.k;
                vie vieVar9 = tevVar5.c().a;
                vie vieVar10 = lcyVar2.b;
                boolean z1111 = lcyVar2.a;
                this.h = tevVar5;
                this.i = lcyVar2;
                this.j = ddyVar2;
                this.k = tevVar4;
                this.l = j;
                this.m = z5;
                this.n = z7;
                this.o = z8;
                this.p = i;
                i2 = i;
                this.q = (byte) 4;
                objM = i550Var5.m(vieVar9, vieVar10, z1111, this);
                if (objM != vo6Var) {
                    z9 = z5;
                    tevVar6 = tevVar5;
                    lcyVar3 = lcyVar2;
                    boolean z1112 = z8;
                    boolean z1113 = z7;
                    tev tevVar113 = tevVar4;
                    long j8 = j;
                    boolean zBooleanValue6 = ((Boolean) objM).booleanValue();
                    if (i2 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    hcyVar = new hcy(tevVar113, j8, cfv.a, z9, z1113, z1112, z10, zBooleanValue6);
                    this.h = tevVar6;
                    this.i = lcyVar3;
                    this.j = null;
                    this.k = null;
                    this.q = (byte) 5;
                    if (ddyVar2.k(hcyVar, this) != vo6Var) {
                        tevVar7 = tevVar6;
                        lcyVar4 = lcyVar3;
                        ddyVar3.C.invoke(new v3m(lcyVar4.a, aij.N(tevVar7), aij.M(tevVar7), tevVar7.c().a.b, tevVar7.c().a.c));
                        ddyVar3.s.a(tay.a);
                        m45 m45Var3 = ddyVar3.c;
                        k3v k3vVar3 = new k3v(ddyVar3, tevVar7, (Continuation) null, (byte) 26);
                        to6 to6Var3 = this.t;
                        to6Var3.getClass();
                        y1xVar = (y1x) m45Var3.i;
                        if (y1xVar != null) {
                            y1xVar.a(null);
                        }
                        m45Var3.i = ln1.f0(to6Var3, (io6) m45Var3.g, null, new ia(m45Var3, tevVar7, k3vVar3, null, (byte) 28), 2);
                        return Unit.a;
                    }
                }
            }
        }
        return vo6Var;
    }
}
