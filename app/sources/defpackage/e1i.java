package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e1i implements ozu {
    public static final fzq y = uq50.Q(new oh5(16), new j0b(11));
    public final go8 a = j62.o();
    public boolean b;
    public s0i c;
    public boolean d;
    public final xs3 e;
    public final uhl f;
    public final lgl g;
    public float h;
    public boolean i;
    public final nq8 j;
    public final boolean k;
    public bvh l;
    public final c1i m;
    public final hx2 n;
    public final fzh o;
    public final il3 p;
    public final zzh q;
    public final j3h r;
    public final wzh s;
    public final uhl t;
    public final uhl u;
    public final uhl v;
    public final uhl w;
    public final p9b x;

    public e1i(int i, int i2) {
        xs3 xs3Var = new xs3();
        xs3Var.c = b.b(i);
        xs3Var.d = b.b(i2);
        xs3Var.f = new ozh(i, 30, 100);
        this.e = xs3Var;
        this.f = b.d(h1i.a, jy9.B);
        this.g = new lgl();
        this.j = new nq8(new gzh(this, (byte) 2));
        this.k = true;
        byte b = 0;
        this.m = new c1i(this, b);
        this.n = new hx2();
        this.o = new fzh();
        this.p = new il3((byte) 1);
        this.q = new zzh(new z0i(this, i, b));
        this.r = new j3h((Object) this, (byte) 1);
        this.s = new wzh();
        this.t = yg8.r();
        Boolean bool = Boolean.FALSE;
        vlf vlfVar = vlf.t;
        this.u = b.d(bool, vlfVar);
        this.v = b.d(bool, vlfVar);
        this.w = yg8.r();
        this.x = new p9b((byte) 17);
    }

    public static Object i(e1i e1iVar, int i, Continuation continuation) {
        e1iVar.getClass();
        Object objA = e1iVar.a(fil.Default, new go3(e1iVar, i, null, (byte) 8), continuation);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (r6.j.a(r7, r8, r0) == r1) goto L23;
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
            boolean r0 = r9 instanceof defpackage.d1i
            if (r0 == 0) goto L13
            r0 = r9
            d1i r0 = (defpackage.d1i) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            d1i r0 = new d1i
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
            uhl r9 = r6.f
            nqw r9 = (defpackage.nqw) r9
            java.lang.Object r9 = r9.getValue()
            s0i r2 = defpackage.h1i.a
            if (r9 != r2) goto L5d
            r0.h = r7
            r9 = r8
            lwx r9 = (defpackage.lwx) r9
            r0.i = r9
            r0.l = r5
            hx2 r9 = r6.n
            java.lang.Object r9 = r9.o(r0)
            if (r9 != r1) goto L5d
            goto L6b
        L5d:
            r0.h = r3
            r0.i = r3
            r0.l = r4
            nq8 r6 = r6.j
            java.lang.Object r6 = r6.a(r7, r8, r0)
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e1i.a(fil, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.ozu
    public final boolean b() {
        return this.j.b();
    }

    @Override // defpackage.ozu
    public final boolean c() {
        return ((Boolean) ((nqw) this.v).getValue()).booleanValue();
    }

    @Override // defpackage.ozu
    public final boolean d() {
        return ((Boolean) ((nqw) this.u).getValue()).booleanValue();
    }

    @Override // defpackage.ozu
    public final float e(float f) {
        return this.j.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, kotlin.Unit] */
    public final Object f(int i, int i2, Continuation continuation) {
        a1i a1iVar;
        if (continuation instanceof a1i) {
            a1iVar = (a1i) continuation;
            int i3 = a1iVar.j;
            if ((i3 & Level.ALL_INT) != 0) {
                a1iVar.j = i3 - Level.ALL_INT;
            } else {
                a1iVar = new a1i(this, continuation);
            }
        } else {
            a1iVar = new a1i(this, continuation);
        }
        Object obj = a1iVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = a1iVar.j;
        try {
            if (i4 == 0) {
                hzg.W(obj);
                this.i = true;
                b1i b1iVar = new b1i(this, i, i2, null);
                a1iVar.j = 1;
                if (a(fil.Default, b1iVar, a1iVar) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i4 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            this.i = false;
            this = Unit.a;
            return this;
        } catch (Throwable th) {
            this.i = false;
            throw th;
        }
    }

    public final void g(s0i s0iVar, boolean z, boolean z2) {
        List list = s0iVar.k;
        int i = s0iVar.b;
        t0i t0iVar = s0iVar.a;
        this.q.e = list.size();
        p9b p9bVar = this.x;
        xs3 xs3Var = this.e;
        if (!z && this.b) {
            this.c = s0iVar;
            wpw wpwVarV = eo1.v();
            Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
            wpw wpwVarC = eo1.C(wpwVarV);
            try {
                if (p9bVar.n() && t0iVar != null && t0iVar.a == xs3Var.d() && i == xs3Var.e()) {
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
        ((nqw) this.v).setValue(Boolean.valueOf(((t0iVar != null ? t0iVar.a : 0) == 0 && i == 0) ? false : true));
        ((nqw) this.u).setValue(Boolean.valueOf(s0iVar.c));
        this.h -= s0iVar.d;
        ((nqw) this.f).setValue(s0iVar);
        if (z2) {
            xs3Var.getClass();
            if (i < 0.0f) {
                jmg.c("scrollOffset should be non-negative");
            }
            ((hqw) xs3Var.d).h(i);
        } else {
            t0i t0iVar2 = (t0i) CollectionsKt.firstOrNull(list);
            t0i t0iVar3 = (t0i) CollectionsKt.f0(list);
            j61.z0(t0iVar2 != null ? t0iVar2.a : -1L, "firstVisibleItem:index");
            j61.z0(t0iVar3 != null ? t0iVar3.a : -1L, "lastVisibleItem:index");
            xs3Var.getClass();
            xs3Var.e = t0iVar != null ? t0iVar.k : null;
            if (xs3Var.b || s0iVar.n > 0) {
                xs3Var.b = true;
                if (i < 0.0f) {
                    jmg.c("scrollOffset should be non-negative");
                }
                xs3Var.h(t0iVar != null ? t0iVar.a : 0, i);
            }
            if (this.k) {
                this.a.d(this.r, s0iVar);
            }
        }
        if (z) {
            p9bVar.A(s0iVar.f, s0iVar.i, s0iVar.h);
        }
    }

    public final s0i h() {
        return (s0i) ((nqw) this.f).getValue();
    }

    public final void j(int i, int i2) {
        xs3 xs3Var = this.e;
        if (xs3Var.d() != i || xs3Var.e() != i2) {
            this.o.h();
        }
        xs3Var.h(i, i2);
        xs3Var.e = null;
        bvh bvhVar = this.l;
        if (bvhVar != null) {
            bvhVar.l();
        }
    }
}
