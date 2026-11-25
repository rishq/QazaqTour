package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vkk extends wa30 {
    public final boolean l;
    public final tuy m;
    public final suy n;
    public tkk o;
    public skk p;
    public boolean q;
    public boolean r;
    public boolean s;

    public vkk(d53 d53Var, boolean z) {
        super(d53Var);
        this.l = z && d53Var.h();
        this.m = new tuy();
        this.n = new suy();
        avy avyVarF = d53Var.f();
        if (avyVarF == null) {
            this.o = new tkk(new ukk(d53Var.g()), tuy.p, tkk.e);
        } else {
            this.o = new tkk(avyVarF, null, null);
            this.s = true;
        }
    }

    @Override // defpackage.d53
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final skk a(ark arkVar, mq50 mq50Var, long j) {
        skk skkVar = new skk(arkVar, mq50Var, j);
        ln1.F(skkVar.e == null);
        d53 d53Var = this.k;
        skkVar.e = d53Var;
        if (!this.r) {
            this.p = skkVar;
            if (!this.q) {
                this.q = true;
                w(null, d53Var);
            }
            return skkVar;
        }
        Object obj = arkVar.a;
        if (this.o.d != null && obj.equals(tkk.e)) {
            obj = this.o.d;
        }
        skkVar.g(arkVar.a(obj));
        return skkVar;
    }

    public final boolean B(long j) {
        skk skkVar = this.p;
        int iB = this.o.b(skkVar.b.a);
        if (iB == -1) {
            return false;
        }
        tkk tkkVar = this.o;
        suy suyVar = this.n;
        tkkVar.f(iB, suyVar, false);
        long j2 = suyVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        skkVar.h = j;
        return true;
    }

    @Override // defpackage.d53
    public final void m(uqk uqkVar) {
        skk skkVar = (skk) uqkVar;
        if (skkVar.f != null) {
            d53 d53Var = skkVar.e;
            d53Var.getClass();
            d53Var.m(skkVar.f);
        }
        if (uqkVar == this.p) {
            this.p = null;
        }
    }

    @Override // defpackage.jl5, defpackage.d53
    public final void o() {
        this.r = false;
        this.q = false;
        super.o();
    }

    @Override // defpackage.d53
    public final void r(hqk hqkVar) {
        if (this.s) {
            tkk tkkVar = this.o;
            avy avyVar = tkkVar.b;
            this.o = new tkk(avyVar instanceof cvy ? new cvy(((cvy) avyVar).b, hqkVar) : new cvy(avyVar, hqkVar), tkkVar.c, tkkVar.d);
        } else {
            this.o = new tkk(new ukk(hqkVar), tuy.p, tkk.e);
        }
        this.k.r(hqkVar);
    }

    @Override // defpackage.wa30
    public final ark x(ark arkVar) {
        Object obj = arkVar.a;
        Object obj2 = this.o.d;
        if (obj2 != null && obj2.equals(obj)) {
            obj = tkk.e;
        }
        return arkVar.a(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.wa30
    public final void y(avy avyVar) {
        long j;
        tkk tkkVar;
        ark arkVarA;
        tkk tkkVar2;
        if (this.r) {
            tkk tkkVar3 = this.o;
            this.o = new tkk(avyVar, tkkVar3.c, tkkVar3.d);
            skk skkVar = this.p;
            if (skkVar != null) {
                B(skkVar.h);
            }
        } else {
            if (!avyVar.p()) {
                tuy tuyVar = this.m;
                avyVar.n(0, tuyVar);
                long j2 = tuyVar.k;
                Object obj = tuyVar.a;
                skk skkVar2 = this.p;
                suy suyVar = this.n;
                if (skkVar2 != null) {
                    long j3 = skkVar2.c;
                    this.o.g(skkVar2.b.a, suyVar);
                    long j4 = suyVar.e + j3;
                    this.o.m(0, tuyVar, 0L);
                    if (j4 != tuyVar.k) {
                        j = j4;
                    } else {
                        j = j2;
                    }
                } else {
                    j = j2;
                }
                Pair pairI = avyVar.i(tuyVar, suyVar, 0, j);
                Object obj2 = pairI.first;
                long jLongValue = ((Long) pairI.second).longValue();
                if (this.s) {
                    tkk tkkVar4 = this.o;
                    tkkVar = new tkk(avyVar, tkkVar4.c, tkkVar4.d);
                } else {
                    tkkVar = new tkk(avyVar, obj, obj2);
                }
                this.o = tkkVar;
                skk skkVar3 = this.p;
                if (skkVar3 != null && B(jLongValue)) {
                    ark arkVar = skkVar3.b;
                    Object obj3 = arkVar.a;
                    if (this.o.d != null && obj3.equals(tkk.e)) {
                        obj3 = this.o.d;
                    }
                    arkVarA = arkVar.a(obj3);
                }
                this.s = true;
                this.r = true;
                l(this.o);
                if (arkVarA != null) {
                    skk skkVar4 = this.p;
                    skkVar4.getClass();
                    skkVar4.g(arkVarA);
                }
            }
            if (this.s) {
                tkk tkkVar5 = this.o;
                tkkVar2 = new tkk(avyVar, tkkVar5.c, tkkVar5.d);
            } else {
                tkkVar2 = new tkk(avyVar, tuy.p, tkk.e);
            }
            this.o = tkkVar2;
        }
        arkVarA = null;
        this.s = true;
        this.r = true;
        l(this.o);
        if (arkVarA != null) {
            skk skkVar5 = this.p;
            skkVar5.getClass();
            skkVar5.g(arkVarA);
        }
    }

    @Override // defpackage.wa30
    public final void z() {
        if (this.l) {
            return;
        }
        this.q = true;
        w(null, this.k);
    }
}
