package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fmu {
    public final ybp a;
    public final vhi b;
    public final ya30 c;
    public final rle d;
    public final ti00 e;
    public final slw f;
    public final io6 g;
    public final ofy h;

    public fmu(ybp ybpVar, vhi vhiVar, ya30 ya30Var, rle rleVar, ti00 ti00Var, slw slwVar, io6 io6Var, ofy ofyVar) {
        ybpVar.getClass();
        ya30Var.getClass();
        rleVar.getClass();
        ti00Var.getClass();
        slwVar.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.a = ybpVar;
        this.b = vhiVar;
        this.c = ya30Var;
        this.d = rleVar;
        this.e = ti00Var;
        this.f = slwVar;
        this.g = io6Var;
        this.h = ofyVar;
    }

    public static vie a(s0k s0kVar) {
        return ofj.E(new vie(s0kVar.f, s0kVar.g, (n3l) null), new vie(s0kVar.h, s0kVar.i, (n3l) null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, yk6 yk6Var) {
        zlu zluVar;
        if (yk6Var instanceof zlu) {
            zluVar = (zlu) yk6Var;
            int i = zluVar.j;
            if ((i & Level.ALL_INT) != 0) {
                zluVar.j = i - Level.ALL_INT;
            } else {
                zluVar = new zlu(this, yk6Var);
            }
        } else {
            zluVar = new zlu(this, yk6Var);
        }
        Object objK0 = zluVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zluVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            zluVar.j = 1;
            qty qtyVar = (qty) this.c;
            qtyVar.getClass();
            pi9 pi9Var = pi9.a;
            objK0 = ln1.K0(yn8.b, new oty(qtyVar, j, null), zluVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        c1k c1kVar = (c1k) objK0;
        if (c1kVar != null) {
            return new Long(c1kVar.b);
        }
        return null;
    }

    public final ycd c() {
        Continuation continuation = null;
        byte b = 3;
        return p45.G(new xdd(ut3.g0(new d1o(j740.v(new cgu(new g5t(this, continuation, (byte) 17))), this, (byte) 27), this.a.e(), this.b.c(), new amu(this, null)), new dwk(b, continuation, b), (byte) 1), this.g);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(s0k s0kVar, Map map, Map map2, yk6 yk6Var) {
        dmu dmuVar;
        l22 l22Var;
        vie vieVar;
        e60 e60Var;
        vie vieVar2;
        if (yk6Var instanceof dmu) {
            dmuVar = (dmu) yk6Var;
            int i = dmuVar.l;
            if ((i & Level.ALL_INT) != 0) {
                dmuVar.l = i - Level.ALL_INT;
            } else {
                dmuVar = new dmu(this, yk6Var);
            }
        } else {
            dmuVar = new dmu(this, yk6Var);
        }
        Object obj = dmuVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = dmuVar.l;
        if (i2 != 0) {
            if (i2 == 1) {
                e60Var = (e60) dmuVar.i;
                vieVar2 = dmuVar.h;
                hzg.W(obj);
                return new glu(e60Var, (Long) obj, vieVar2);
            }
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l22Var = (l22) dmuVar.i;
            vieVar = dmuVar.h;
            hzg.W(obj);
            return new elu(l22Var, (Long) obj, vieVar);
        }
        hzg.W(obj);
        vie vieVarA = a(s0kVar);
        long j = s0kVar.b;
        e60 e60Var2 = (e60) map.get(new q6p(j));
        if (e60Var2 != null) {
            long jM30constructorimpl = b40.c.m30constructorimpl(e60Var2.b.a);
            dmuVar.h = vieVarA;
            dmuVar.i = e60Var2;
            dmuVar.l = 1;
            Object objB = b(jM30constructorimpl, dmuVar);
            if (objB != obj2) {
                obj = objB;
                e60Var = e60Var2;
                vieVar2 = vieVarA;
                return new glu(e60Var, (Long) obj, vieVar2);
            }
        } else {
            l22 l22Var2 = (l22) map2.get(new Long(j));
            if (l22Var2 == null) {
                return null;
            }
            long jM30constructorimpl2 = b40.c.m30constructorimpl(l22Var2.a.a);
            dmuVar.h = vieVarA;
            dmuVar.i = l22Var2;
            dmuVar.l = 2;
            Object objB2 = b(jM30constructorimpl2, dmuVar);
            if (objB2 != obj2) {
                obj = objB2;
                l22Var = l22Var2;
                vieVar = vieVarA;
                return new elu(l22Var, (Long) obj, vieVar);
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00de  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(b40 b40Var, vie vieVar, yk6 yk6Var) {
        emu emuVar;
        b40 b40Var2;
        vie vieVar2;
        Object objB;
        b40 b40Var3;
        vie vieVar3;
        Long l;
        t60 t60VarO;
        Object objD;
        t60 t60Var;
        Long l2;
        vie vieVar4;
        b40 b40Var4;
        if (yk6Var instanceof emu) {
            emuVar = (emu) yk6Var;
            int i = emuVar.n;
            if ((i & Level.ALL_INT) != 0) {
                emuVar.n = i - Level.ALL_INT;
            } else {
                emuVar = new emu(this, yk6Var);
            }
        } else {
            emuVar = new emu(this, yk6Var);
        }
        Object obj = emuVar.l;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = emuVar.n;
        if (i2 == 0) {
            hzg.W(obj);
            long jM30constructorimpl = b40.c.m30constructorimpl(b40Var.getLocalId());
            b40Var2 = b40Var;
            emuVar.h = b40Var2;
            vieVar2 = vieVar;
            emuVar.i = vieVar2;
            emuVar.n = 1;
            objB = b(jM30constructorimpl, emuVar);
            if (objB != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            vieVar2 = emuVar.i;
            b40 b40Var5 = emuVar.h;
            hzg.W(obj);
            objB = obj;
            b40Var2 = b40Var5;
        } else {
            if (i2 == 2) {
                l = emuVar.j;
                vieVar3 = emuVar.i;
                b40Var3 = emuVar.h;
                hzg.W(obj);
                t60VarO = aij.O((xkz) obj);
                if (t60VarO != null) {
                    long j = t60VarO.f.b;
                    emuVar.h = b40Var3;
                    emuVar.i = vieVar3;
                    emuVar.j = l;
                    emuVar.k = t60VarO;
                    emuVar.n = 3;
                    objD = ((cmw) this.f).d(j, emuVar);
                    if (objD != obj2) {
                        t60Var = t60VarO;
                        l2 = l;
                        vieVar4 = vieVar3;
                        b40Var4 = b40Var3;
                        obj = objD;
                    }
                    return obj2;
                }
                return null;
            }
            if (i2 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t60 t60Var2 = emuVar.k;
            Long l3 = emuVar.j;
            vieVar4 = emuVar.i;
            b40Var4 = emuVar.h;
            hzg.W(obj);
            t60Var = t60Var2;
            l2 = l3;
        }
        return ((Boolean) obj).booleanValue() ? new hlu(t60Var, l2, vieVar4) : new ilu(t60Var, b40.c.m30constructorimpl(b40Var4.getLocalId()), b40.a.m23constructorimpl(b40Var4.getRemoteId()), l2, vieVar4);
        Long l4 = (Long) objB;
        if (b40Var2.getTrailId() > 0 && b40Var2.getUser() == null) {
            yh00 yh00Var = new yh00(b40Var2.getTrailId(), null, ii00.b, di00.c, 10);
            emuVar.h = b40Var2;
            emuVar.i = vieVar2;
            emuVar.j = l4;
            emuVar.n = 2;
            Object objB2 = this.e.b(yh00Var, emuVar);
            if (objB2 != obj2) {
                b40Var3 = b40Var2;
                obj = objB2;
                vieVar3 = vieVar2;
                l = l4;
                t60VarO = aij.O((xkz) obj);
                if (t60VarO != null) {
                    long j2 = t60VarO.f.b;
                    emuVar.h = b40Var3;
                    emuVar.i = vieVar3;
                    emuVar.j = l;
                    emuVar.k = t60VarO;
                    emuVar.n = 3;
                    objD = ((cmw) this.f).d(j2, emuVar);
                    if (objD != obj2) {
                        t60Var = t60VarO;
                        l2 = l;
                        vieVar4 = vieVar3;
                        b40Var4 = b40Var3;
                        obj = objD;
                        if (((Boolean) obj).booleanValue()) {
                        }
                    }
                }
            }
            return obj2;
        }
        if (b40Var2.getName() != null) {
            return b40Var2.isCustomRoute() ? new flu(b40Var2, l4, vieVar2) : new jlu(b40Var2, l4, vieVar2);
        }
        return null;
    }
}
