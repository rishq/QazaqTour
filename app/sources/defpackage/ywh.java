package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ywh implements ozu {
    public static final fzq w = uq50.Q(new hpg(9), new cpg((byte) 20));
    public final go8 a;
    public boolean b;
    public pwh c;
    public final lp3 d;
    public final uhl e;
    public final lgl f;
    public float g;
    public final nq8 h;
    public final boolean i;
    public bvh j;
    public final wwh k;
    public final hx2 l;
    public final fzh m;
    public final il3 n;
    public final zzh o;
    public final vwh p;
    public final wzh q;
    public final uhl r;
    public final uhl s;
    public final uhl t;
    public final uhl u;
    public final p9b v;

    public ywh(int i, int i2) {
        go8 go8Var = new go8();
        go8Var.a = -1;
        go8Var.e = new cil(new yzh[16]);
        go8Var.c = -1;
        this.a = go8Var;
        lp3 lp3Var = new lp3();
        lp3Var.c = b.b(i);
        lp3Var.d = b.b(i2);
        lp3Var.f = new ozh(i, 90, 200);
        this.d = lp3Var;
        this.e = b.d(axh.a, jy9.B);
        this.f = new lgl();
        this.h = new nq8(new ojd(this, (byte) 29));
        this.i = true;
        this.k = new wwh(this);
        this.l = new hx2();
        this.m = new fzh();
        this.n = new il3((byte) 1);
        this.o = new zzh(new cs((Object) this, i, (byte) 7));
        this.p = new vwh((Object) this, (byte) 0);
        this.q = new wzh();
        this.r = yg8.r();
        this.s = yg8.r();
        Boolean bool = Boolean.FALSE;
        vlf vlfVar = vlf.t;
        this.t = b.d(bool, vlfVar);
        this.u = b.d(bool, vlfVar);
        this.v = new p9b((byte) 17);
    }

    public static Object i(ywh ywhVar, int i, lwx lwxVar) {
        ywhVar.getClass();
        Object objA = ywhVar.a(fil.Default, new go3(ywhVar, i, null, (byte) 7), lwxVar);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (r6.h.a(r7, r8, r0) == r1) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // defpackage.ozu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.fil r7, kotlin.jvm.functions.Function2 r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.xwh
            if (r0 == 0) goto L13
            r0 = r9
            xwh r0 = (defpackage.xwh) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            xwh r0 = new xwh
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r9)
            goto L6c
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            lwx r7 = r0.i
            r8 = r7
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            fil r7 = r0.h
            defpackage.hzg.W(r9)
            goto L5d
        L3c:
            defpackage.hzg.W(r9)
            uhl r9 = r6.e
            nqw r9 = (defpackage.nqw) r9
            java.lang.Object r9 = r9.getValue()
            pwh r2 = defpackage.axh.a
            if (r9 != r2) goto L5d
            r0.h = r7
            r9 = r8
            lwx r9 = (defpackage.lwx) r9
            r0.i = r9
            r0.l = r5
            hx2 r9 = r6.l
            java.lang.Object r9 = r9.o(r0)
            if (r9 != r1) goto L5d
            goto L6b
        L5d:
            r0.h = r3
            r0.i = r3
            r0.l = r4
            nq8 r6 = r6.h
            java.lang.Object r6 = r6.a(r7, r8, r0)
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ywh.a(fil, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.ozu
    public final boolean b() {
        return this.h.b();
    }

    @Override // defpackage.ozu
    public final boolean c() {
        return ((Boolean) ((nqw) this.u).getValue()).booleanValue();
    }

    @Override // defpackage.ozu
    public final boolean d() {
        return ((Boolean) ((nqw) this.t).getValue()).booleanValue();
    }

    @Override // defpackage.ozu
    public final float e(float f) {
        return this.h.e(f);
    }

    public final void f(pwh pwhVar, boolean z, boolean z2) {
        qwh qwhVar;
        qwh qwhVar2;
        qwh qwhVar3;
        List list = pwhVar.m;
        int i = pwhVar.p;
        rwh rwhVar = pwhVar.a;
        int i2 = pwhVar.b;
        this.o.e = list.size();
        Object obj = null;
        obj = null;
        lp3 lp3Var = this.d;
        p9b p9bVar = this.v;
        if (!z && this.b) {
            this.c = pwhVar;
            wpw wpwVarV = eo1.v();
            Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
            wpw wpwVarC = eo1.C(wpwVarV);
            try {
                if (p9bVar.n() && i2 == lp3Var.l() && rwhVar != null && (qwhVar3 = (qwh) w52.x(rwhVar.b)) != null && qwhVar3.a == lp3Var.k()) {
                    p9bVar.v();
                }
                Unit unit = Unit.a;
                return;
            } finally {
                eo1.H(wpwVarV, wpwVarC, function1E);
            }
        }
        if (z) {
            this.b = true;
        }
        this.g -= pwhVar.d;
        ((nqw) this.e).setValue(pwhVar);
        ((nqw) this.u).setValue(Boolean.valueOf(((rwhVar != null ? rwhVar.a : 0) == 0 && i2 == 0) ? false : true));
        ((nqw) this.t).setValue(Boolean.valueOf(pwhVar.c));
        if (z2) {
            lp3Var.getClass();
            if (i2 < 0.0f) {
                jmg.c("scrollOffset should be non-negative");
            }
            ((hqw) lp3Var.d).h(i2);
        } else {
            lp3Var.getClass();
            if (rwhVar != null && (qwhVar2 = (qwh) w52.x(rwhVar.b)) != null) {
                obj = qwhVar2.b;
            }
            lp3Var.e = obj;
            if (lp3Var.b || i > 0) {
                lp3Var.b = true;
                if (i2 < 0.0f) {
                    jmg.c("scrollOffset should be non-negative (" + i2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
                }
                lp3Var.A((rwhVar == null || (qwhVar = (qwh) w52.x(rwhVar.b)) == null) ? 0 : qwhVar.a, i2);
            }
            if (this.i) {
                go8 go8Var = this.a;
                cil cilVar = (cil) go8Var.e;
                int i3 = go8Var.a;
                boolean z3 = go8Var.b;
                if (i3 != -1 && !list.isEmpty() && i3 != go8.b(pwhVar, z3)) {
                    go8Var.a = -1;
                    Object[] objArr = cilVar.b;
                    int i4 = cilVar.d;
                    for (int i5 = 0; i5 < i4; i5++) {
                        ((yzh) objArr[i5]).cancel();
                    }
                    cilVar.i();
                }
                int i6 = go8Var.c;
                if (i6 != -1 && go8Var.d != 0.0f && i6 != i && !list.isEmpty()) {
                    int iB = go8.b(pwhVar, go8Var.d < 0.0f);
                    int i7 = go8Var.d < 0.0f ? ((qwh) CollectionsKt.d0(list)).a + 1 : ((qwh) CollectionsKt.U(list)).a - 1;
                    if (i7 >= 0 && i7 < i && iB != go8Var.a && iB >= 0) {
                        go8Var.a = iB;
                        cilVar.i();
                        cilVar.e(cilVar.d, this.p.D0(iB));
                    }
                }
                go8Var.c = i;
            }
        }
        if (z) {
            p9bVar.A(pwhVar.f, pwhVar.i, pwhVar.h);
        }
    }

    public final pwh g() {
        return (pwh) ((nqw) this.e).getValue();
    }

    public final void h(float f, pwh pwhVar) {
        if (this.i) {
            go8 go8Var = this.a;
            cil cilVar = (cil) go8Var.e;
            List list = pwhVar.m;
            List list2 = pwhVar.m;
            lbo lboVar = pwhVar.q;
            if (!list.isEmpty()) {
                int i = 0;
                boolean z = f < 0.0f;
                int iB = go8.b(pwhVar, z);
                int i2 = z ? ((qwh) CollectionsKt.d0(list2)).a + 1 : ((qwh) CollectionsKt.U(list2)).a - 1;
                if (i2 >= 0 && i2 < pwhVar.p) {
                    if (iB != go8Var.a && iB >= 0) {
                        if (go8Var.b != z) {
                            Object[] objArr = cilVar.b;
                            int i3 = cilVar.d;
                            for (int i4 = 0; i4 < i3; i4++) {
                                ((yzh) objArr[i4]).cancel();
                            }
                        }
                        go8Var.b = z;
                        go8Var.a = iB;
                        cilVar.i();
                        cilVar.e(cilVar.d, this.p.D0(iB));
                    }
                    if (z) {
                        qwh qwhVar = (qwh) CollectionsKt.d0(list2);
                        if (((wv7.C(qwhVar, lboVar) + ((int) (lboVar == lbo.Vertical ? qwhVar.s & 4294967295L : qwhVar.s >> 32))) + pwhVar.s) - pwhVar.o < (-f)) {
                            Object[] objArr2 = cilVar.b;
                            int i5 = cilVar.d;
                            while (i < i5) {
                                ((yzh) objArr2[i]).a();
                                i++;
                            }
                        }
                    } else if (pwhVar.n - wv7.C((qwh) CollectionsKt.U(list2), lboVar) < f) {
                        Object[] objArr3 = cilVar.b;
                        int i6 = cilVar.d;
                        while (i < i6) {
                            ((yzh) objArr3[i]).a();
                            i++;
                        }
                    }
                }
            }
            go8Var.d = f;
        }
    }
}
