package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vap extends bl20 {
    public final spu c;
    public final ybp d;
    public final oap e;
    public final yif f;
    public final s0o g;
    public final hz0 h;
    public final tfj i;
    public final kpe j;
    public final ecf k;
    public final g830 l;
    public final v2y m;
    public final v2y n;
    public final v2y o;
    public final v2y p;
    public y1x q;
    public final e6x r;
    public final g1s s;

    public vap(spu spuVar, ybp ybpVar, oap oapVar, yif yifVar, s0o s0oVar, hz0 hz0Var, tfj tfjVar, kpe kpeVar, ecf ecfVar, g830 g830Var) {
        ybpVar.getClass();
        oapVar.getClass();
        yifVar.getClass();
        s0oVar.getClass();
        hz0Var.getClass();
        tfjVar.getClass();
        kpeVar.getClass();
        g830Var.getClass();
        this.c = spuVar;
        this.d = ybpVar;
        this.e = oapVar;
        this.f = yifVar;
        this.g = s0oVar;
        this.h = hz0Var;
        this.i = tfjVar;
        this.j = kpeVar;
        this.k = ecfVar;
        this.l = g830Var;
        final byte b = 0;
        v2y v2yVarB = myh.b(new Function0(this) { // from class: sap
            public final /* synthetic */ vap c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                yo0 yo0Var;
                byte b2 = b;
                vap vapVar = this.c;
                switch (b2) {
                    case 0:
                        spu spuVar2 = vapVar.c;
                        spuVar2.getClass();
                        Long l = (Long) spuVar2.b.h("parkIdKey");
                        if (l != null) {
                            return l;
                        }
                        k530.f("Missing parkId");
                        return null;
                    case 1:
                        spu spuVar3 = vapVar.c;
                        spuVar3.getClass();
                        String str = (String) spuVar3.b.h("parkName");
                        if (str != null) {
                            return str;
                        }
                        k530.f("Missing parkName");
                        return null;
                    case 2:
                        spu spuVar4 = vapVar.c;
                        spuVar4.getClass();
                        Long l2 = (Long) spuVar4.b.h("parkDownloadSizeMb");
                        return new ntk(l2 != null ? l2.longValue() : 0L);
                    case 3:
                        spu spuVar5 = vapVar.c;
                        spuVar5.getClass();
                        Integer num = (Integer) spuVar5.b.h("parkTrailCount");
                        return Integer.valueOf(num != null ? num.intValue() : 0);
                    default:
                        spu spuVar6 = vapVar.c;
                        spuVar6.getClass();
                        Integer num2 = (Integer) spuVar6.b.h("parkDownloadEducationLocationKey");
                        if (num2 != null) {
                            yo0Var = (yo0) yo0.getEntries().get(num2.intValue());
                        } else {
                            yo0Var = null;
                        }
                        if (yo0Var != null) {
                            return yo0Var;
                        }
                        k530.f("Missing ParkDownloadEducationLocation");
                        return null;
                }
            }
        });
        this.m = v2yVarB;
        final byte b2 = 1;
        v2y v2yVarB2 = myh.b(new Function0(this) { // from class: sap
            public final /* synthetic */ vap c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                yo0 yo0Var;
                byte b3 = b2;
                vap vapVar = this.c;
                switch (b3) {
                    case 0:
                        spu spuVar2 = vapVar.c;
                        spuVar2.getClass();
                        Long l = (Long) spuVar2.b.h("parkIdKey");
                        if (l != null) {
                            return l;
                        }
                        k530.f("Missing parkId");
                        return null;
                    case 1:
                        spu spuVar3 = vapVar.c;
                        spuVar3.getClass();
                        String str = (String) spuVar3.b.h("parkName");
                        if (str != null) {
                            return str;
                        }
                        k530.f("Missing parkName");
                        return null;
                    case 2:
                        spu spuVar4 = vapVar.c;
                        spuVar4.getClass();
                        Long l2 = (Long) spuVar4.b.h("parkDownloadSizeMb");
                        return new ntk(l2 != null ? l2.longValue() : 0L);
                    case 3:
                        spu spuVar5 = vapVar.c;
                        spuVar5.getClass();
                        Integer num = (Integer) spuVar5.b.h("parkTrailCount");
                        return Integer.valueOf(num != null ? num.intValue() : 0);
                    default:
                        spu spuVar6 = vapVar.c;
                        spuVar6.getClass();
                        Integer num2 = (Integer) spuVar6.b.h("parkDownloadEducationLocationKey");
                        if (num2 != null) {
                            yo0Var = (yo0) yo0.getEntries().get(num2.intValue());
                        } else {
                            yo0Var = null;
                        }
                        if (yo0Var != null) {
                            return yo0Var;
                        }
                        k530.f("Missing ParkDownloadEducationLocation");
                        return null;
                }
            }
        });
        this.n = v2yVarB2;
        final byte b3 = 2;
        v2y v2yVarB3 = myh.b(new Function0(this) { // from class: sap
            public final /* synthetic */ vap c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                yo0 yo0Var;
                byte b4 = b3;
                vap vapVar = this.c;
                switch (b4) {
                    case 0:
                        spu spuVar2 = vapVar.c;
                        spuVar2.getClass();
                        Long l = (Long) spuVar2.b.h("parkIdKey");
                        if (l != null) {
                            return l;
                        }
                        k530.f("Missing parkId");
                        return null;
                    case 1:
                        spu spuVar3 = vapVar.c;
                        spuVar3.getClass();
                        String str = (String) spuVar3.b.h("parkName");
                        if (str != null) {
                            return str;
                        }
                        k530.f("Missing parkName");
                        return null;
                    case 2:
                        spu spuVar4 = vapVar.c;
                        spuVar4.getClass();
                        Long l2 = (Long) spuVar4.b.h("parkDownloadSizeMb");
                        return new ntk(l2 != null ? l2.longValue() : 0L);
                    case 3:
                        spu spuVar5 = vapVar.c;
                        spuVar5.getClass();
                        Integer num = (Integer) spuVar5.b.h("parkTrailCount");
                        return Integer.valueOf(num != null ? num.intValue() : 0);
                    default:
                        spu spuVar6 = vapVar.c;
                        spuVar6.getClass();
                        Integer num2 = (Integer) spuVar6.b.h("parkDownloadEducationLocationKey");
                        if (num2 != null) {
                            yo0Var = (yo0) yo0.getEntries().get(num2.intValue());
                        } else {
                            yo0Var = null;
                        }
                        if (yo0Var != null) {
                            return yo0Var;
                        }
                        k530.f("Missing ParkDownloadEducationLocation");
                        return null;
                }
            }
        });
        this.o = v2yVarB3;
        final byte b4 = 3;
        v2y v2yVarB4 = myh.b(new Function0(this) { // from class: sap
            public final /* synthetic */ vap c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                yo0 yo0Var;
                byte b5 = b4;
                vap vapVar = this.c;
                switch (b5) {
                    case 0:
                        spu spuVar2 = vapVar.c;
                        spuVar2.getClass();
                        Long l = (Long) spuVar2.b.h("parkIdKey");
                        if (l != null) {
                            return l;
                        }
                        k530.f("Missing parkId");
                        return null;
                    case 1:
                        spu spuVar3 = vapVar.c;
                        spuVar3.getClass();
                        String str = (String) spuVar3.b.h("parkName");
                        if (str != null) {
                            return str;
                        }
                        k530.f("Missing parkName");
                        return null;
                    case 2:
                        spu spuVar4 = vapVar.c;
                        spuVar4.getClass();
                        Long l2 = (Long) spuVar4.b.h("parkDownloadSizeMb");
                        return new ntk(l2 != null ? l2.longValue() : 0L);
                    case 3:
                        spu spuVar5 = vapVar.c;
                        spuVar5.getClass();
                        Integer num = (Integer) spuVar5.b.h("parkTrailCount");
                        return Integer.valueOf(num != null ? num.intValue() : 0);
                    default:
                        spu spuVar6 = vapVar.c;
                        spuVar6.getClass();
                        Integer num2 = (Integer) spuVar6.b.h("parkDownloadEducationLocationKey");
                        if (num2 != null) {
                            yo0Var = (yo0) yo0.getEntries().get(num2.intValue());
                        } else {
                            yo0Var = null;
                        }
                        if (yo0Var != null) {
                            return yo0Var;
                        }
                        k530.f("Missing ParkDownloadEducationLocation");
                        return null;
                }
            }
        });
        this.p = v2yVarB4;
        final byte b5 = 4;
        v2y v2yVarB5 = myh.b(new Function0(this) { // from class: sap
            public final /* synthetic */ vap c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                yo0 yo0Var;
                byte b6 = b5;
                vap vapVar = this.c;
                switch (b6) {
                    case 0:
                        spu spuVar2 = vapVar.c;
                        spuVar2.getClass();
                        Long l = (Long) spuVar2.b.h("parkIdKey");
                        if (l != null) {
                            return l;
                        }
                        k530.f("Missing parkId");
                        return null;
                    case 1:
                        spu spuVar3 = vapVar.c;
                        spuVar3.getClass();
                        String str = (String) spuVar3.b.h("parkName");
                        if (str != null) {
                            return str;
                        }
                        k530.f("Missing parkName");
                        return null;
                    case 2:
                        spu spuVar4 = vapVar.c;
                        spuVar4.getClass();
                        Long l2 = (Long) spuVar4.b.h("parkDownloadSizeMb");
                        return new ntk(l2 != null ? l2.longValue() : 0L);
                    case 3:
                        spu spuVar5 = vapVar.c;
                        spuVar5.getClass();
                        Integer num = (Integer) spuVar5.b.h("parkTrailCount");
                        return Integer.valueOf(num != null ? num.intValue() : 0);
                    default:
                        spu spuVar6 = vapVar.c;
                        spuVar6.getClass();
                        Integer num2 = (Integer) spuVar6.b.h("parkDownloadEducationLocationKey");
                        if (num2 != null) {
                            yo0Var = (yo0) yo0.getEntries().get(num2.intValue());
                        } else {
                            yo0Var = null;
                        }
                        if (yo0Var != null) {
                            return yo0Var;
                        }
                        k530.f("Missing ParkDownloadEducationLocation");
                        return null;
                }
            }
        });
        long jLongValue = ((Number) v2yVarB.getValue()).longValue();
        apy apyVarF = dpy.f((String) v2yVarB2.getValue());
        int iIntValue = ((Number) v2yVarB4.getValue()).intValue();
        ntk ntkVar = (ntk) v2yVarB3.getValue();
        qap qapVar = qap.NONE;
        ffe ffeVar = ffe.b;
        e6x e6xVarO = al6.O(new xap(jLongValue, apyVarF, iIntValue, ntkVar, qapVar, chj.Z(ffe.c), false));
        this.r = e6xVarO;
        this.s = oo3.s(e6xVarO);
        hz0Var.b(new adp((yo0) v2yVarB5.getValue(), Double.valueOf(((ntk) v2yVarB3.getValue()).a), Long.valueOf(((Number) v2yVarB4.getValue()).intValue()), String.valueOf(((Number) v2yVarB.getValue()).longValue())));
        Continuation continuation = null;
        ln1.f0(a930.G(this), null, null, new f0(this, continuation, b4), 3);
        ln1.f0(a930.G(this), null, null, new tap(this, continuation, b), 3);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(yk6 yk6Var) {
        uap uapVar;
        boolean z;
        if (yk6Var instanceof uap) {
            uapVar = (uap) yk6Var;
            int i = uapVar.k;
            if ((i & Level.ALL_INT) != 0) {
                uapVar.k = i - Level.ALL_INT;
            } else {
                uapVar = new uap(this, yk6Var);
            }
        } else {
            uapVar = new uap(this, yk6Var);
        }
        Object objH = uapVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = uapVar.k;
        if (i2 == 0) {
            hzg.W(objH);
            uapVar.k = 1;
            objH = this.k.h(uapVar);
            if (objH != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hzg.W(objH);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = uapVar.h;
            hzg.W(objH);
        }
        return Boolean.valueOf(!z && Intrinsics.f((Boolean) objH, Boolean.TRUE));
        boolean zBooleanValue = ((Boolean) objH).booleanValue();
        xee xeeVar = xee.b;
        g830 g830Var = this.l;
        g830Var.getClass();
        oh4 oh4VarA = ((zif) g830Var.a).a(xeeVar);
        uapVar.h = zBooleanValue;
        uapVar.k = 2;
        Object objO = cn3.O(oh4VarA, uapVar);
        if (objO != vo6Var) {
            objH = objO;
            z = zBooleanValue;
            return Boolean.valueOf(!z && Intrinsics.f((Boolean) objH, Boolean.TRUE));
        }
        return vo6Var;
    }
}
