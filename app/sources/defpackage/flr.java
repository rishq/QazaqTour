package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class flr extends she {
    public static final flr H;
    public static final bdh I = new bdh(8);
    public List A;
    public vmr B;
    public List C;
    public cnr D;
    public List E;
    public byte F;
    public int G;
    public final as3 c;
    public int d;
    public int e;
    public int f;
    public int g;
    public List h;
    public List i;
    public List j;
    public int k;
    public List l;
    public int m;
    public List n;
    public List o;
    public int p;
    public List q;
    public List r;
    public List s;
    public List t;
    public List u;
    public List v;
    public int w;
    public int x;
    public pmr y;
    public int z;

    static {
        flr flrVar = new flr();
        H = flrVar;
        flrVar.q();
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public flr(defpackage.hs4 r22, defpackage.z5c r23) {
        /*
            Method dump skipped, instruction units count: 1612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.flr.<init>(hs4, z5c):void");
    }

    @Override // defpackage.r1l
    public final boolean a() {
        byte b = this.F;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.d & 2) != 2) {
            this.F = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.h.size(); i++) {
            if (!((umr) this.h.get(i)).a()) {
                this.F = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            if (!((pmr) this.i.get(i2)).a()) {
                this.F = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.n.size(); i3++) {
            if (!((pmr) this.n.get(i3)).a()) {
                this.F = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.q.size(); i4++) {
            if (!((jlr) this.q.get(i4)).a()) {
                this.F = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < this.r.size(); i5++) {
            if (!((xlr) this.r.get(i5)).a()) {
                this.F = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < this.s.size(); i6++) {
            if (!((emr) this.s.get(i6)).a()) {
                this.F = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.t.size(); i7++) {
            if (!((rmr) this.t.get(i7)).a()) {
                this.F = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.u.size(); i8++) {
            if (!((slr) this.u.get(i8)).a()) {
                this.F = (byte) 0;
                return false;
            }
        }
        if ((this.d & 16) == 16 && !this.y.a()) {
            this.F = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < this.A.size(); i9++) {
            if (!((clr) this.A.get(i9)).a()) {
                this.F = (byte) 0;
                return false;
            }
        }
        if ((this.d & 64) == 64 && !this.B.a()) {
            this.F = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.E.size(); i10++) {
            if (!((hlr) this.E.get(i10)).a()) {
                this.F = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.F = (byte) 1;
            return true;
        }
        this.F = (byte) 0;
        return false;
    }

    @Override // defpackage.r1l
    public final s4 b() {
        return H;
    }

    @Override // defpackage.s4
    public final int c() {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        int i = this.G;
        if (i != -1) {
            return i;
        }
        int iB = (this.d & 1) == 1 ? ps4.b(1, this.e) : 0;
        int i2 = 0;
        int iC = 0;
        while (true) {
            int size = this.j.size();
            list = this.j;
            if (i2 >= size) {
                break;
            }
            iC += ps4.c(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int iD = iB + iC;
        if (!list.isEmpty()) {
            iD = iD + 1 + ps4.c(iC);
        }
        this.k = iC;
        if ((this.d & 2) == 2) {
            iD += ps4.b(3, this.f);
        }
        if ((this.d & 4) == 4) {
            iD += ps4.b(4, this.g);
        }
        for (int i3 = 0; i3 < this.h.size(); i3++) {
            iD += ps4.d(5, (s4) this.h.get(i3));
        }
        for (int i4 = 0; i4 < this.i.size(); i4++) {
            iD += ps4.d(6, (s4) this.i.get(i4));
        }
        int i5 = 0;
        int iC2 = 0;
        while (true) {
            int size2 = this.l.size();
            list2 = this.l;
            if (i5 >= size2) {
                break;
            }
            iC2 += ps4.c(((Integer) list2.get(i5)).intValue());
            i5++;
        }
        int iD2 = iD + iC2;
        if (!list2.isEmpty()) {
            iD2 = iD2 + 1 + ps4.c(iC2);
        }
        this.m = iC2;
        for (int i6 = 0; i6 < this.q.size(); i6++) {
            iD2 += ps4.d(8, (s4) this.q.get(i6));
        }
        for (int i7 = 0; i7 < this.r.size(); i7++) {
            iD2 += ps4.d(9, (s4) this.r.get(i7));
        }
        for (int i8 = 0; i8 < this.s.size(); i8++) {
            iD2 += ps4.d(10, (s4) this.s.get(i8));
        }
        for (int i9 = 0; i9 < this.t.size(); i9++) {
            iD2 += ps4.d(11, (s4) this.t.get(i9));
        }
        for (int i10 = 0; i10 < this.u.size(); i10++) {
            iD2 += ps4.d(13, (s4) this.u.get(i10));
        }
        int i11 = 0;
        int iC3 = 0;
        while (true) {
            int size3 = this.v.size();
            list3 = this.v;
            if (i11 >= size3) {
                break;
            }
            iC3 += ps4.c(((Integer) list3.get(i11)).intValue());
            i11++;
        }
        int iD3 = iD2 + iC3;
        if (!list3.isEmpty()) {
            iD3 = iD3 + 2 + ps4.c(iC3);
        }
        this.w = iC3;
        if ((this.d & 8) == 8) {
            iD3 += ps4.b(17, this.x);
        }
        if ((this.d & 16) == 16) {
            iD3 += ps4.d(18, this.y);
        }
        if ((this.d & 32) == 32) {
            iD3 += ps4.b(19, this.z);
        }
        for (int i12 = 0; i12 < this.n.size(); i12++) {
            iD3 += ps4.d(20, (s4) this.n.get(i12));
        }
        int i13 = 0;
        int iC4 = 0;
        while (true) {
            int size4 = this.o.size();
            list4 = this.o;
            if (i13 >= size4) {
                break;
            }
            iC4 += ps4.c(((Integer) list4.get(i13)).intValue());
            i13++;
        }
        int iD4 = iD3 + iC4;
        if (!list4.isEmpty()) {
            iD4 = iD4 + 2 + ps4.c(iC4);
        }
        this.p = iC4;
        for (int i14 = 0; i14 < this.A.size(); i14++) {
            iD4 += ps4.d(25, (s4) this.A.get(i14));
        }
        if ((this.d & 64) == 64) {
            iD4 += ps4.d(30, this.B);
        }
        int i15 = 0;
        int iC5 = 0;
        while (true) {
            int size5 = this.C.size();
            list5 = this.C;
            if (i15 >= size5) {
                break;
            }
            iC5 += ps4.c(((Integer) list5.get(i15)).intValue());
            i15++;
        }
        int size6 = (list5.size() * 2) + iD4 + iC5;
        if ((this.d & 128) == 128) {
            size6 += ps4.d(32, this.D);
        }
        for (int i16 = 0; i16 < this.E.size(); i16++) {
            size6 += ps4.d(33, (s4) this.E.get(i16));
        }
        int size7 = this.c.size() + j() + size6;
        this.G = size7;
        return size7;
    }

    @Override // defpackage.s4
    public final mhe e() {
        dlr dlrVarJ = dlr.j();
        dlrVarJ.k(this);
        return dlrVarJ;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        k930 k930Var = new k930(this);
        if ((this.d & 1) == 1) {
            ps4Var.o(1, this.e);
        }
        if (this.j.size() > 0) {
            ps4Var.x(18);
            ps4Var.x(this.k);
        }
        for (int i = 0; i < this.j.size(); i++) {
            ps4Var.p(((Integer) this.j.get(i)).intValue());
        }
        if ((this.d & 2) == 2) {
            ps4Var.o(3, this.f);
        }
        if ((this.d & 4) == 4) {
            ps4Var.o(4, this.g);
        }
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            ps4Var.q(5, (s4) this.h.get(i2));
        }
        for (int i3 = 0; i3 < this.i.size(); i3++) {
            ps4Var.q(6, (s4) this.i.get(i3));
        }
        if (this.l.size() > 0) {
            ps4Var.x(58);
            ps4Var.x(this.m);
        }
        for (int i4 = 0; i4 < this.l.size(); i4++) {
            ps4Var.p(((Integer) this.l.get(i4)).intValue());
        }
        for (int i5 = 0; i5 < this.q.size(); i5++) {
            ps4Var.q(8, (s4) this.q.get(i5));
        }
        for (int i6 = 0; i6 < this.r.size(); i6++) {
            ps4Var.q(9, (s4) this.r.get(i6));
        }
        for (int i7 = 0; i7 < this.s.size(); i7++) {
            ps4Var.q(10, (s4) this.s.get(i7));
        }
        for (int i8 = 0; i8 < this.t.size(); i8++) {
            ps4Var.q(11, (s4) this.t.get(i8));
        }
        for (int i9 = 0; i9 < this.u.size(); i9++) {
            ps4Var.q(13, (s4) this.u.get(i9));
        }
        if (this.v.size() > 0) {
            ps4Var.x(130);
            ps4Var.x(this.w);
        }
        for (int i10 = 0; i10 < this.v.size(); i10++) {
            ps4Var.p(((Integer) this.v.get(i10)).intValue());
        }
        if ((this.d & 8) == 8) {
            ps4Var.o(17, this.x);
        }
        if ((this.d & 16) == 16) {
            ps4Var.q(18, this.y);
        }
        if ((this.d & 32) == 32) {
            ps4Var.o(19, this.z);
        }
        for (int i11 = 0; i11 < this.n.size(); i11++) {
            ps4Var.q(20, (s4) this.n.get(i11));
        }
        if (this.o.size() > 0) {
            ps4Var.x(170);
            ps4Var.x(this.p);
        }
        for (int i12 = 0; i12 < this.o.size(); i12++) {
            ps4Var.p(((Integer) this.o.get(i12)).intValue());
        }
        for (int i13 = 0; i13 < this.A.size(); i13++) {
            ps4Var.q(25, (s4) this.A.get(i13));
        }
        if ((this.d & 64) == 64) {
            ps4Var.q(30, this.B);
        }
        for (int i14 = 0; i14 < this.C.size(); i14++) {
            ps4Var.o(31, ((Integer) this.C.get(i14)).intValue());
        }
        if ((this.d & 128) == 128) {
            ps4Var.q(32, this.D);
        }
        for (int i15 = 0; i15 < this.E.size(); i15++) {
            ps4Var.q(33, (s4) this.E.get(i15));
        }
        k930Var.A(19000, ps4Var);
        ps4Var.t(this.c);
    }

    public final boolean p() {
        return (this.d & 8) == 8;
    }

    public final void q() {
        this.e = 6;
        this.f = 0;
        this.g = 0;
        List list = Collections.EMPTY_LIST;
        this.h = list;
        this.i = list;
        this.j = list;
        this.l = list;
        this.n = list;
        this.o = list;
        this.q = list;
        this.r = list;
        this.s = list;
        this.t = list;
        this.u = list;
        this.v = list;
        this.x = 0;
        this.y = pmr.v;
        this.z = 0;
        this.A = list;
        this.B = vmr.h;
        this.C = list;
        this.D = cnr.f;
        this.E = list;
    }

    public flr() {
        this.k = -1;
        this.m = -1;
        this.p = -1;
        this.w = -1;
        this.F = (byte) -1;
        this.G = -1;
        this.c = as3.b;
    }

    public flr(dlr dlrVar) {
        super(dlrVar);
        this.k = -1;
        this.m = -1;
        this.p = -1;
        this.w = -1;
        this.F = (byte) -1;
        this.G = -1;
        this.c = dlrVar.b;
    }
}
