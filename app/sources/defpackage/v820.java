package defpackage;

import java.time.LocalDate;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v820 extends bl20 implements a6x, hxa {
    public final /* synthetic */ b6x c;
    public final /* synthetic */ dl20 d;
    public final kmu e;
    public final zye f;
    public final qwe g;
    public final s0o h;
    public final n030 i;
    public final pdg j;
    public final b820 k;
    public final hz0 l;
    public final w1h m;
    public final aa9 n;
    public final long o;
    public final mb20 p;
    public final boolean q;
    public String r;
    public final e6x s;
    public final g1s t;
    public final bps u;
    public final e1s v;
    public final e6x w;
    public final g1s x;

    public v820(spu spuVar, kmu kmuVar, zye zyeVar, qwe qweVar, s0o s0oVar, n030 n030Var, pdg pdgVar, b820 b820Var, kx50 kx50Var, j4d j4dVar, hz0 hz0Var, w1h w1hVar, aa9 aa9Var) {
        zyeVar.getClass();
        qweVar.getClass();
        s0oVar.getClass();
        pdgVar.getClass();
        b820Var.getClass();
        j4dVar.getClass();
        hz0Var.getClass();
        w1hVar.getClass();
        b6x b6xVar = new b6x(w820.l);
        this.c = b6xVar;
        Continuation continuation = null;
        this.d = new dl20(null, 3);
        this.e = kmuVar;
        this.f = zyeVar;
        this.g = qweVar;
        this.h = s0oVar;
        this.i = n030Var;
        this.j = pdgVar;
        this.k = b820Var;
        this.l = hz0Var;
        this.m = w1hVar;
        this.n = aa9Var;
        zt9 zt9Var = spuVar.b;
        Long l = (Long) zt9Var.h("USER_REMOTE_ID");
        if (l == null) {
            k530.f("user remote ID must be set for user stats");
            throw null;
        }
        long jLongValue = l.longValue();
        this.o = jLongValue;
        y30 y30Var = z30.Companion;
        String str = (String) zt9Var.h("USER_UUID");
        y30Var.getClass();
        this.p = y30.a(str);
        this.q = w1hVar.a.k.r(jLongValue);
        this.r = (String) zt9Var.h("DEEP_LINK_ACHIEVEMENT");
        e6x e6xVarO = al6.O(Boolean.FALSE);
        this.s = e6xVarO;
        this.t = oo3.s(e6xVarO);
        o05 o05Var = new o05(j4dVar.b("achievements_loading_bg_color_android"));
        bps bpsVar = new bps();
        this.u = bpsVar;
        byte b = 0;
        char c = 2;
        e1s e1sVarT = oo3.T(ued.c(bpsVar, new s820(b, this, continuation)), a930.G(this), i5w.a(2));
        this.v = e1sVarT;
        byte b2 = 1;
        e1s e1sVarT2 = oo3.T(ued.c(bpsVar, new s820(b2, this, continuation)), a930.G(this), i5w.a(2));
        LocalDate localDateNow = LocalDate.now();
        localDateNow.getClass();
        e6x e6xVarO2 = al6.O(new tgr(be8.Year, localDateNow.getYear(), localDateNow.getMonthValue(), vgr.Distance));
        this.w = e6xVarO2;
        g1s g1sVarU = oo3.U(new yw10(e1sVarT, this, (byte) 6), a930.G(this), i5w.a(2), null);
        this.x = g1sVarU;
        while (true) {
            e6x e6xVar = b6xVar.c;
            Object value = e6xVar.getValue();
            ((w820) b6xVar.U4()).getClass();
            kmu kmuVar2 = this.e;
            w820 w820VarU4 = U4();
            kmuVar2.getClass();
            w820VarU4.getClass();
            e6x e6xVar2 = e6xVarO2;
            g1s g1sVar = g1sVarU;
            b6x b6xVar2 = b6xVar;
            if (e6xVar.k(value, w820.c(w820VarU4, o05Var, null, null, null, false, 0, null, null, null, null, 974))) {
                Continuation continuation2 = null;
                byte b3 = 0;
                byte b4 = 2;
                uq50.O(new ced(new ced(e1sVarT2, new n820(b3, this, continuation2), (byte) 2), new o820(b3, this, continuation2)), a930.G(this));
                byte b5 = 1;
                uq50.O(new ced(new ced(ut3.g0(e1sVarT, e6xVar2, g1sVar, p820.b), new n820(b4, this, continuation2), (byte) 2), new o820(b5, this, continuation2)), a930.G(this));
                uq50.O(new ced(e6xVar2, new n820(b5, this, continuation2), (byte) 2), a930.G(this));
                uq50.O(new ced(new nfd(e1sVarT, e1sVarT2, q820.b), new o820(b4, this, continuation2), (byte) 2), a930.G(this));
                uq50.O(new ced(new nfd(e1sVarT, e1sVarT2, r820.b), new n820((byte) 3, this, continuation2), (byte) 2), a930.G(this));
                uq50.O(new ced(kx50Var.l(), new n820((byte) 4, this, continuation2), (byte) 2), a930.G(this));
                return;
            }
            e6xVarO2 = e6xVar2;
            b6xVar = b6xVar2;
            g1sVarU = g1sVar;
            b = 0;
            c = 2;
            b2 = 1;
        }
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final w820 U4() {
        return (w820) this.c.U4();
    }

    public final void C6(long j) {
        dl20 dl20Var = this.d;
        dl20Var.getClass();
        j820 j820Var = new j820(j);
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(j820Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) j820Var, (Continuation) null, (byte) 29), 3);
    }

    public final void D6() {
        Object value;
        w820 w820VarU4;
        boolean zIsConnected = this.h.isConnected();
        b6x b6xVar = this.c;
        if (!zIsConnected) {
            b6xVar.I4(new g820(this, (byte) 0));
            return;
        }
        Boolean bool = Boolean.TRUE;
        e6x e6xVar = this.s;
        e6xVar.getClass();
        e6xVar.m(null, bool);
        b6xVar.getClass();
        e6x e6xVar2 = b6xVar.c;
        do {
            value = e6xVar2.getValue();
            ((w820) b6xVar.U4()).getClass();
            w820VarU4 = U4();
            this.e.getClass();
            w820VarU4.getClass();
        } while (!e6xVar2.k(value, w820.c(w820VarU4, null, sb.b, jnh.a, null, false, 0, null, null, null, null, 1017)));
        this.u.g();
    }

    public final void E6(int i) {
        if (((Boolean) this.t.b.getValue()).booleanValue()) {
            return;
        }
        ub ubVar = U4().c;
        if (!(ubVar instanceof tb)) {
            return;
        }
        int i2 = i;
        za zaVar = (za) ((tb) ubVar).b.b.get(i2);
        o05 o05Var = zaVar.d;
        boolean z = zaVar.f;
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        while (true) {
            Object value = e6xVar.getValue();
            ((w820) b6xVar.U4()).getClass();
            w820 w820VarU4 = U4();
            this.e.getClass();
            w820VarU4.getClass();
            b6x b6xVar2 = b6xVar;
            if (e6xVar.k(value, w820.c(w820VarU4, o05Var, null, null, null, z, i2, null, null, null, null, 974))) {
                ws10 ws10Var = this.m.a.k;
                long j = this.o;
                boolean zR = ws10Var.r(j);
                this.l.b(new t7x(zaVar.h, mt0.Achievements, Boolean.valueOf(zR), String.valueOf(j)));
                return;
            }
            i2 = i;
            b6xVar = b6xVar2;
        }
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.d.K2(function0);
    }
}
