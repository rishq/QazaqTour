package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b020 extends bl20 implements v0k {
    public static final caz E;
    public final e6x A;
    public final g1s B;
    public final g1s C;
    public final LinkedHashSet D;
    public final skd c;
    public final s9 d;
    public final o220 e;
    public final sx5 f;
    public final hw5 g;
    public final s2i h;
    public final vhi i;
    public final vge j;
    public final ijc k;
    public final hys l;
    public final g830 m;
    public final ofy n;
    public final ry10 o;
    public final rhi p;
    public final io6 q;
    public final e6x r;
    public final g1s s;
    public final sm3 t;
    public final eh4 u;
    public y1x v;
    public y1x w;
    public y1x x;
    public y1x y;
    public y1x z;

    static {
        daz dazVar = eaz.V0;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(e3o.t);
        linkedHashSet.add(evg.u);
        linkedHashSet.add(w2l.t);
        linkedHashSet.add(fb20.r);
        linkedHashSet.add(s2l.u);
        dazVar.getClass();
        E = new caz("UserListDetailsViewModel", linkedHashSet);
    }

    public b020(skd skdVar, s9 s9Var, o220 o220Var, sx5 sx5Var, hw5 hw5Var, s2i s2iVar, vhi vhiVar, vge vgeVar, ijc ijcVar, hys hysVar, g830 g830Var, ofy ofyVar, ry10 ry10Var, rhi rhiVar, io6 io6Var) {
        s9Var.getClass();
        o220Var.getClass();
        s2iVar.getClass();
        g830Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.c = skdVar;
        this.d = s9Var;
        this.e = o220Var;
        this.f = sx5Var;
        this.g = hw5Var;
        this.h = s2iVar;
        this.i = vhiVar;
        this.j = vgeVar;
        this.k = ijcVar;
        this.l = hysVar;
        this.m = g830Var;
        this.n = ofyVar;
        this.o = ry10Var;
        this.p = rhiVar;
        this.q = io6Var;
        e6x e6xVarO = al6.O(new d020(null, null, false));
        this.r = e6xVarO;
        g1s g1sVarS = oo3.s(e6xVarO);
        this.s = g1sVarS;
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.t = sm3VarI;
        this.u = j740.S(sm3VarI);
        e6x e6xVarO2 = al6.O(Boolean.FALSE);
        this.A = e6xVarO2;
        this.B = oo3.s(e6xVarO2);
        this.C = oo3.U(j740.v(new nfd((g1s) vhiVar.k, j740.v(new yw10(g1sVarS, this, (byte) 4)), new m01(3, null, (byte) 2))), a930.G(this), i5w.a, isg.H(new nhi[0]));
        this.D = new LinkedHashSet();
    }

    public static e020 E6(f020 f020Var) {
        if (f020Var instanceof e020) {
            return (e020) f020Var;
        }
        return null;
    }

    public static String F6(c220 c220Var) {
        if (c220Var instanceof b220) {
            return ((b220) c220Var).d.c;
        }
        if (c220Var instanceof z120) {
            return ((z120) c220Var).f.b;
        }
        if (c220Var instanceof a220) {
            return ((a220) c220Var).e.b;
        }
        if (Intrinsics.f(c220Var, y120.a)) {
            return "";
        }
        k530.a();
        return null;
    }

    public static long H6(c220 c220Var) {
        if (c220Var instanceof b220) {
            return ((b220) c220Var).b;
        }
        if (c220Var instanceof z120) {
            return ((z120) c220Var).b;
        }
        if (c220Var instanceof a220) {
            return ((a220) c220Var).b;
        }
        if (Intrinsics.f(c220Var, y120.a)) {
            int i = xty.b;
            return 0L;
        }
        k530.a();
        return 0L;
    }

    public final void B6() {
        ln1.f0(a930.G(this), this.q, null, new nz10(this, null, (byte) 0), 2);
    }

    public final void C6() {
        g1s g1sVar = this.s;
        e020 e020VarE6 = E6((f020) g1sVar.b.getValue());
        sji sjiVarB = ((f020) g1sVar.b.getValue()).b();
        ln1.f0(a930.G(this), null, null, new x61(this, sjiVarB != null ? sjiVarB.e : null, sjiVarB != null ? sjiVarB.d : null, e020VarE6, sjiVarB, (Continuation) null), 3);
    }

    public final ycd D6() {
        return this.u;
    }

    public final g1s G6() {
        return this.s;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f8 A[Catch: all -> 0x011b, TryCatch #2 {all -> 0x011b, blocks: (B:20:0x005f, B:22:0x009c, B:24:0x00a5, B:27:0x00b4, B:32:0x00c2, B:34:0x00ca, B:36:0x00da, B:38:0x00de, B:46:0x00f0, B:48:0x00f8, B:49:0x00fa, B:53:0x0104, B:57:0x010d, B:26:0x00af), top: B:101:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:52:0x0102  */
    /* JADX WARN: Code duplicated, block: B:55:0x0108  */
    /* JADX WARN: Code duplicated, block: B:56:0x010b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0149  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object I6(sji sjiVar, yk6 yk6Var) throws Exception {
        qz10 qz10Var;
        Object objZ;
        e6x e6xVar;
        Object value;
        Object fctVar;
        y0k y0kVar;
        boolean z;
        y0k y0kVar2;
        boolean z2;
        c020 c020Var;
        boolean z3;
        boolean z4;
        sji sjiVar2 = sjiVar;
        if (yk6Var instanceof qz10) {
            qz10Var = (qz10) yk6Var;
            int i = qz10Var.k;
            if ((i & Level.ALL_INT) != 0) {
                qz10Var.k = i - Level.ALL_INT;
            } else {
                qz10Var = new qz10(this, yk6Var);
            }
        } else {
            qz10Var = new qz10(this, yk6Var);
        }
        Object obj = qz10Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qz10Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            mr4 mr4VarG = a930.G(this);
            qz10Var.h = sjiVar2;
            qz10Var.k = 1;
            objZ = this.c.z(sjiVar2, mr4VarG, qz10Var);
            if (objZ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sjiVar2 = qz10Var.h;
            hzg.W(obj);
            objZ = ((gct) obj).b;
        }
        Object obj2 = objZ;
        sji sjiVar3 = sjiVar2;
        do {
            e6xVar = this.r;
            value = e6xVar.getValue();
            f020 f020Var = (f020) value;
            ect ectVar = gct.c;
            if (obj2 instanceof fct) {
                fctVar = obj2;
            } else {
                try {
                    n1j n1jVar = (n1j) obj2;
                    k89 k89Var = n1jVar.a;
                    h0t h0tVar = new h0t(k89Var.d);
                    boolean z5 = k89Var.e;
                    boolean z6 = sjiVar3.a;
                    Long l = sjiVar3.b;
                    j220 j220Var = sjiVar3.d;
                    l220 l220Var = sjiVar3.e;
                    String str = sjiVar3.g;
                    String str2 = sjiVar3.h;
                    str.getClass();
                    str2.getClass();
                    sji sjiVar4 = new sji(z6, l, h0tVar, j220Var, l220Var, z5, str, str2);
                    l220 l220Var2 = sjiVar3.e;
                    cpy cpyVarF = (l220Var2 == null || !l220.c(l220Var2.a)) ? dpy.f(n1jVar.a.a) : new bpy(R.string.favorites);
                    String str3 = n1jVar.a.b;
                    if (StringsKt.T(str3)) {
                        str3 = null;
                    }
                    apy apyVar = str3 != null ? new apy(str3) : null;
                    List listP6 = P6(n1jVar.b, gz10.RecentlyAdded);
                    y0k y0kVarA = f020Var.a();
                    if (sjiVar3.a) {
                        l220 l220Var3 = sjiVar3.e;
                        if (l220Var3 != null) {
                            y0kVar = y0kVarA;
                            if (l220.c(l220Var3.a)) {
                            }
                            gz10 gz10Var = gz10.RecentlyAdded;
                            if ((3976 & 16) != 0) {
                                listP6 = y9a.b;
                            }
                            List list = listP6;
                            if ((3976 & 32) != 0) {
                                y0kVar2 = null;
                            } else {
                                y0kVar2 = y0kVar;
                            }
                            if ((3976 & 64) != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            fctVar = new e020(sjiVar4, cpyVarF, apyVar, gz10Var, list, y0kVar2, z2, false, null, false, null, false);
                        } else {
                            y0kVar = y0kVarA;
                        }
                        z = true;
                        gz10 gz10Var2 = gz10.RecentlyAdded;
                        if ((3976 & 16) != 0) {
                            listP6 = y9a.b;
                        }
                        List list2 = listP6;
                        if ((3976 & 32) != 0) {
                            y0kVar2 = null;
                        } else {
                            y0kVar2 = y0kVar;
                        }
                        if ((3976 & 64) != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        fctVar = new e020(sjiVar4, cpyVarF, apyVar, gz10Var2, list2, y0kVar2, z2, false, null, false, null, false);
                    } else {
                        y0kVar = y0kVarA;
                    }
                    z = false;
                    gz10 gz10Var3 = gz10.RecentlyAdded;
                    if ((3976 & 16) != 0) {
                        listP6 = y9a.b;
                    }
                    List list3 = listP6;
                    if ((3976 & 32) != 0) {
                        y0kVar2 = null;
                    } else {
                        y0kVar2 = y0kVar;
                    }
                    if ((3976 & 64) != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    fctVar = new e020(sjiVar4, cpyVarF, apyVar, gz10Var3, list3, y0kVar2, z2, false, null, false, null, false);
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
            }
            y0k y0kVarA2 = f020Var.a();
            if (sjiVar3.a) {
                l220 l220Var4 = sjiVar3.e;
                if (l220Var4 != null) {
                    z3 = true;
                    if (l220.c(l220Var4.a)) {
                    }
                    c020Var = new c020(sjiVar3, y0kVarA2, z4);
                    if (fctVar instanceof fct) {
                        fctVar = c020Var;
                    }
                } else {
                    z3 = true;
                }
                z4 = z3;
                c020Var = new c020(sjiVar3, y0kVarA2, z4);
                if (fctVar instanceof fct) {
                    fctVar = c020Var;
                }
            } else {
                z3 = true;
            }
            z4 = false;
            c020Var = new c020(sjiVar3, y0kVarA2, z4);
            if (fctVar instanceof fct) {
                fctVar = c020Var;
            }
        } while (!e6xVar.k(value, (f020) fctVar));
        Q6();
        S6();
        e020 e020VarE6 = E6((f020) this.s.b.getValue());
        if (e020VarE6 != null) {
            List list4 = e020VarE6.e;
            ry10 ry10Var = this.o;
            ry10Var.getClass();
            ofy ofyVar = ry10Var.b;
            sji sjiVar5 = e020VarE6.a;
            caz cazVar = ry10.c;
            ofyVar.f(cazVar);
            try {
                new laz(ofyVar, cazVar).a(new tz0(new koi(Long.valueOf(list4.size()), ry10.a(sjiVar5), ry10.c(sjiVar5), ry10Var.d(sjiVar5), ry10Var.e(sjiVar5))));
                ofyVar.c(cazVar);
                if (list4.isEmpty()) {
                    ofyVar.f(cazVar);
                    try {
                        new laz(ofyVar, cazVar).a(new tz0(new qen(yn0.List, ao0.NoContent, null, 9)));
                        ofyVar.c(cazVar);
                    } catch (Exception e) {
                        ofyVar.e(cazVar);
                        throw e;
                    }
                }
            } catch (Exception e2) {
                ofyVar.e(cazVar);
                throw e2;
            }
        }
        R6();
        return Unit.a;
    }

    public final void J6(nhi nhiVar, int i, y3e y3eVar) {
        l220 l220Var;
        sji sjiVarB = ((f020) this.s.b.getValue()).b();
        if (sjiVarB == null || (l220Var = sjiVarB.e) == null) {
            return;
        }
        y3eVar.invoke(l220Var, nhiVar, Integer.valueOf(i));
    }

    public final void K6() {
        j220 j220Var;
        b020 b020Var;
        g1s g1sVar = this.s;
        sji sjiVarB = ((f020) g1sVar.b.getValue()).b();
        if (sjiVarB == null || (j220Var = sjiVarB.d) == null) {
            b020Var = this;
        } else {
            b020Var = this;
            ln1.f0(a930.G(this), null, null, new ji1((Object) b020Var, j220Var.a, (Object) sjiVarB, (Continuation) null, (byte) 28), 3);
        }
        b020Var.B6();
        sji sjiVarB2 = ((f020) g1sVar.b.getValue()).b();
        if (sjiVarB2 == null || E6((f020) g1sVar.b.getValue()) == null) {
            return;
        }
        mr4 mr4VarG = a930.G(b020Var);
        b020 b020Var2 = b020Var;
        tc00 tc00Var = new tc00(b020Var2, (byte) 18);
        skd skdVar = b020Var2.c;
        skdVar.getClass();
        y1x y1xVar = (y1x) skdVar.e;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        skdVar.e = ln1.f0(mr4VarG, null, null, new a01((Object) tc00Var, (Object) skdVar, (Object) sjiVarB2, (Object) mr4VarG, (Continuation) null, (byte) 20), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object L6(boolean z, yk6 yk6Var) {
        sz10 sz10Var;
        l220 l220Var;
        boolean z2;
        Object objU;
        boolean z3;
        e6x e6xVar;
        Object value;
        Object objC;
        if (yk6Var instanceof sz10) {
            sz10Var = (sz10) yk6Var;
            int i = sz10Var.k;
            if ((i & Level.ALL_INT) != 0) {
                sz10Var.k = i - Level.ALL_INT;
            } else {
                sz10Var = new sz10(this, yk6Var);
            }
        } else {
            sz10Var = new sz10(this, yk6Var);
        }
        Object obj = sz10Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sz10Var.k;
        e6x e6xVar2 = this.A;
        if (i2 == 0) {
            hzg.W(obj);
            if (((Boolean) e6xVar2.getValue()).booleanValue()) {
                return Unit.a;
            }
            sji sjiVarB = ((f020) this.s.b.getValue()).b();
            if (sjiVarB == null || (l220Var = sjiVarB.e) == null) {
                return Unit.a;
            }
            long j = l220Var.a;
            z2 = z;
            sz10Var.h = z2;
            sz10Var.k = 1;
            objU = this.k.u(j, sz10Var);
            if (objU == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z4 = sz10Var.h;
            hzg.W(obj);
            objU = obj;
            z2 = z4;
        }
        Boolean bool = (Boolean) objU;
        if (bool == null) {
            z3 = z2;
        } else {
            z3 = bool.booleanValue() ? false : true;
        }
        if (!((Boolean) e6xVar2.getValue()).booleanValue()) {
            do {
                e6xVar = this.r;
                value = e6xVar.getValue();
                objC = (f020) value;
                if (objC instanceof e020) {
                    objC = e020.c((e020) objC, null, null, null, null, null, z3, null, false, null, false, 3967);
                }
            } while (!e6xVar.k(value, objC));
            Boolean bool2 = Boolean.TRUE;
            e6xVar2.getClass();
            e6xVar2.m(null, bool2);
        }
        return Unit.a;
    }

    public final void M6(sji sjiVar) {
        Object value;
        l220 l220Var;
        boolean z = sjiVar.a;
        this.D.clear();
        vhi vhiVar = this.i;
        vhiVar.getClass();
        byte b = 0;
        vhiVar.g = isg.H(new nhi[0]);
        vhiVar.h = jaa.b;
        e6x e6xVar = (e6x) vhiVar.i;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, isg.H(new nhi[0])));
        Continuation continuation = null;
        ((e6x) vhiVar.j).m(null, gii.a);
        vhiVar.f = null;
        ((e6x) this.j.d).l(null);
        Boolean bool = Boolean.FALSE;
        e6x e6xVar2 = this.A;
        e6xVar2.getClass();
        e6xVar2.m(null, bool);
        byte b2 = 1;
        d020 d020Var = new d020(sjiVar, ((f020) this.s.b.getValue()).a(), z && ((l220Var = sjiVar.e) == null || !l220.c(l220Var.a)));
        e6x e6xVar3 = this.r;
        e6xVar3.getClass();
        e6xVar3.m(null, d020Var);
        R6();
        Q6();
        y1x y1xVar = this.z;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        if (z) {
            this.z = ln1.f0(a930.G(this), null, null, new pz10(this, sjiVar, continuation, b), 3);
        }
        ln1.f0(a930.G(this), null, null, new pz10(this, sjiVar, continuation, b2), 3);
    }

    public final void N6(boolean z) {
        e6x e6xVar;
        Object value;
        Object objC;
        l220 l220Var;
        do {
            e6xVar = this.r;
            value = e6xVar.getValue();
            objC = (f020) value;
            if (objC instanceof e020) {
                objC = e020.c((e020) objC, null, null, null, null, null, z, null, false, null, false, 3967);
            }
        } while (!e6xVar.k(value, objC));
        Boolean bool = Boolean.TRUE;
        e6x e6xVar2 = this.A;
        e6xVar2.getClass();
        e6xVar2.m(null, bool);
        sji sjiVarB = ((f020) this.s.b.getValue()).b();
        if (sjiVarB == null || (l220Var = sjiVarB.e) == null) {
            return;
        }
        ln1.f0(a930.G(this), null, null, new dcz((byte) 2, l220Var.a, this, null, z), 3);
    }

    public final void O6(long j, boolean z) {
        ws10 ws10Var = this.d.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        ln1.f0(a930.G(this), this.q, null, new tz10(this, j, jP, z, null), 2);
    }

    public final List P6(List list, gz10 gz10Var) {
        int i = mz10.a[gz10Var.ordinal()];
        if (i == 1) {
            return CollectionsKt.B0(list, new lsw(this, (byte) 21));
        }
        if (i == 2) {
            return CollectionsKt.B0(list, new lsw(this, (byte) 20));
        }
        if (i == 3) {
            return CollectionsKt.B0(list, new ne6(new lsw((byte) 19), this));
        }
        k530.a();
        return null;
    }

    public final void Q6() {
        y1x y1xVar = this.x;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        e020 e020VarE6 = E6((f020) this.s.b.getValue());
        if (e020VarE6 == null) {
            return;
        }
        List<c220> list = e020VarE6.e;
        ArrayList arrayList = new ArrayList();
        for (c220 c220Var : list) {
            b220 b220Var = c220Var instanceof b220 ? (b220) c220Var : null;
            v30 v30Var = b220Var != null ? new v30(b220Var.d.a) : null;
            if (v30Var != null) {
                arrayList.add(v30Var);
            }
        }
        Set setQ0 = CollectionsKt.Q0(arrayList);
        Set set = !setQ0.isEmpty() ? setQ0 : null;
        if (set == null) {
            this.x = ln1.f0(a930.G(this), null, null, new nz10(this, continuation, (byte) 1), 3);
            return;
        }
        ws10 ws10Var = this.d.a.k;
        ws10Var.getClass();
        this.x = ln1.f0(a930.G(this), this.q, null, new b85((Object) this, ws10Var.p(), (Object) set, (Continuation) null, (byte) 8), 2);
    }

    public final void R6() {
        c6x c6xVar;
        y1x y1xVar = this.v;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        e020 e020VarE6 = E6((f020) this.s.b.getValue());
        if (e020VarE6 == null) {
            return;
        }
        List<c220> list = e020VarE6.e;
        ArrayList arrayList = new ArrayList();
        for (c220 c220Var : list) {
            if (c220Var instanceof b220) {
                c6xVar = ((b220) c220Var).d.j;
            } else if (c220Var instanceof z120) {
                c6xVar = ((z120) c220Var).f.h;
            } else if (c220Var instanceof a220) {
                c6xVar = ((a220) c220Var).e.g;
            } else {
                if (!Intrinsics.f(c220Var, y120.a)) {
                    k530.a();
                    return;
                }
                c6xVar = null;
            }
            if (c6xVar != null) {
                arrayList.add(c6xVar);
            }
        }
        if (e020VarE6.d != gz10.DownloadedItemsFirst || arrayList.isEmpty()) {
            return;
        }
        this.v = ln1.f0(a930.G(this), null, null, new qs00((Object) arrayList, (Object) this, continuation, (byte) 21), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    public final void S6() {
        ?? arrayList;
        List list;
        y1x y1xVar = this.w;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        e020 e020VarE6 = E6((f020) this.s.b.getValue());
        if (e020VarE6 == null || (list = e020VarE6.e) == null) {
            arrayList = 0;
        } else {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof b220) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == 0) {
            arrayList = y9a.b;
        }
        if (!arrayList.isEmpty()) {
            this.w = ln1.f0(a930.G(this), null, null, new qs00((Object) arrayList, (Object) this, continuation, (byte) 22), 3);
            return;
        }
        jaa jaaVar = jaa.b;
        vhi vhiVar = this.i;
        vhiVar.getClass();
        jaaVar.getClass();
        vhiVar.h = jaaVar;
        vhiVar.l();
    }

    @Override // defpackage.v0k
    public final void X2(String str, String str2) {
        e6x e6xVar;
        Object value;
        str.getClass();
        str2.getClass();
        do {
            e6xVar = this.r;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, d8j.D((f020) value, new w0k(str, str2, null))));
    }

    @Override // defpackage.v0k
    public final void w4(String str) {
        e6x e6xVar;
        Object value;
        if (str != null) {
            do {
                e6xVar = this.r;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, d8j.D((f020) value, new x0k(str))));
        }
    }
}
