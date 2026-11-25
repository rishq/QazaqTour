package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i3m {
    public final e6x a;
    public final g1s b;
    public final hz0 c;
    public final yre d;
    public final wpq e;
    public final pcz f;
    public final s9 g;
    public final s0o h;
    public final sqe i;

    public i3m(e6x e6xVar, g1s g1sVar, hz0 hz0Var, yre yreVar, wpq wpqVar, pcz pczVar, s9 s9Var, s0o s0oVar, sqe sqeVar) {
        hz0Var.getClass();
        yreVar.getClass();
        wpqVar.getClass();
        pczVar.getClass();
        s9Var.getClass();
        s0oVar.getClass();
        sqeVar.getClass();
        this.a = e6xVar;
        this.b = g1sVar;
        this.c = hz0Var;
        this.d = yreVar;
        this.e = wpqVar;
        this.f = pczVar;
        this.g = s9Var;
        this.h = s0oVar;
        this.i = sqeVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        x2m x2mVar;
        hz0 hz0Var;
        cm0 cm0Var;
        Long l;
        cm0 cm0Var2;
        s6u s6uVar;
        if (yk6Var instanceof x2m) {
            x2mVar = (x2m) yk6Var;
            int i = x2mVar.m;
            if ((i & Level.ALL_INT) != 0) {
                x2mVar.m = i - Level.ALL_INT;
            } else {
                x2mVar = new x2m(this, yk6Var);
            }
        } else {
            x2mVar = new x2m(this, yk6Var);
        }
        Object obj = x2mVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x2mVar.m;
        e6x e6xVar = this.a;
        if (i2 == 0) {
            hzg.W(obj);
            cm0 cm0Var3 = cm0.NavigatorScreen;
            w8b w8bVar = new w8b(e6xVar, (byte) 3);
            x2mVar.h = cm0Var3;
            hz0Var = this.c;
            x2mVar.i = hz0Var;
            x2mVar.m = 1;
            Object objO = cn3.O(w8bVar, x2mVar);
            if (objO != vo6Var) {
                cm0Var = cm0Var3;
                obj = objO;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hz0Var = (hz0) x2mVar.i;
            cm0Var = x2mVar.h;
            hzg.W(obj);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hz0Var = x2mVar.j;
            l = (Long) x2mVar.i;
            cm0Var2 = x2mVar.h;
            hzg.W(obj);
        }
        if (obj instanceof s6u) {
            s6uVar = (s6u) obj;
        } else {
            s6uVar = null;
        }
        hz0Var.b(new a7m(s6uVar != null ? new Long(s6uVar.a) : null, cm0Var2, l));
        return Unit.a;
        u6u u6uVar = obj instanceof u6u ? (u6u) obj : null;
        Long l2 = u6uVar != null ? new Long(u6uVar.a) : null;
        w8b w8bVar2 = new w8b(e6xVar, (byte) 3);
        x2mVar.h = cm0Var;
        x2mVar.i = l2;
        x2mVar.j = hz0Var;
        x2mVar.m = 2;
        Object objO2 = cn3.O(w8bVar2, x2mVar);
        if (objO2 != vo6Var) {
            l = l2;
            obj = objO2;
            cm0Var2 = cm0Var;
            if (obj instanceof s6u) {
                s6uVar = (s6u) obj;
            } else {
                s6uVar = null;
            }
            hz0Var.b(new a7m(s6uVar != null ? new Long(s6uVar.a) : null, cm0Var2, l));
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Long l, yk6 yk6Var) {
        y2m y2mVar;
        if (yk6Var instanceof y2m) {
            y2mVar = (y2m) yk6Var;
            int i = y2mVar.k;
            if ((i & Level.ALL_INT) != 0) {
                y2mVar.k = i - Level.ALL_INT;
            } else {
                y2mVar = new y2m(this, yk6Var);
            }
        } else {
            y2mVar = new y2m(this, yk6Var);
        }
        Object objM = y2mVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y2mVar.k;
        if (i2 == 0) {
            hzg.W(objM);
            w8b w8bVar = new w8b(this.a, (byte) 3);
            y2mVar.h = l;
            y2mVar.k = 1;
            objM = cn3.M(w8bVar, y2mVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l = y2mVar.h;
            hzg.W(objM);
        }
        v6u v6uVar = (v6u) objM;
        boolean zF = Intrinsics.f(v6uVar, t6u.d);
        boolean z = !zF;
        ci0 ci0Var = !zF ? ci0.NavigatorMapWithTrail : ci0.NavigatorMapWithoutTrail;
        ws10 ws10Var = this.g.a.k;
        ws10Var.getClass();
        Long l2 = (v6uVar.c && ws10Var.r(l != null ? l.longValue() : 0L)) ? new Long(v6uVar.a) : null;
        u6u u6uVar = v6uVar instanceof u6u ? (u6u) v6uVar : null;
        this.c.b(new p57(l2, ci0Var, Boolean.valueOf(z), l2 == null ? u6uVar != null ? new Long(u6uVar.a) : null : null, 84));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object c(int i, yk6 yk6Var) {
        z2m z2mVar;
        hz0 hz0Var;
        byte b;
        long j;
        Long l;
        hz0 hz0Var2;
        s6u s6uVar;
        if (yk6Var instanceof z2m) {
            z2mVar = (z2m) yk6Var;
            int i2 = z2mVar.n;
            if ((i2 & Level.ALL_INT) != 0) {
                z2mVar.n = i2 - Level.ALL_INT;
            } else {
                z2mVar = new z2m(this, yk6Var);
            }
        } else {
            z2mVar = new z2m(this, yk6Var);
        }
        Object objO = z2mVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = z2mVar.n;
        e6x e6xVar = this.a;
        if (i3 == 0) {
            hzg.W(objO);
            long j2 = i;
            w8b w8bVar = new w8b(e6xVar, (byte) 3);
            hz0 hz0Var3 = this.c;
            z2mVar.j = hz0Var3;
            z2mVar.h = i;
            z2mVar.i = j2;
            z2mVar.n = 1;
            objO = cn3.O(w8bVar, z2mVar);
            if (objO != vo6Var) {
                hz0Var = hz0Var3;
                b = i;
                j = j2;
            }
            return vo6Var;
        }
        if (i3 == 1) {
            j = z2mVar.i;
            byte b2 = z2mVar.h;
            hz0Var = (hz0) z2mVar.j;
            hzg.W(objO);
            b = b2;
        } else {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = z2mVar.i;
            hz0Var2 = z2mVar.k;
            l = (Long) z2mVar.j;
            hzg.W(objO);
        }
        if (objO instanceof s6u) {
            s6uVar = (s6u) objO;
        } else {
            s6uVar = null;
        }
        hz0Var2.b(new z6m(new Long(j), s6uVar != null ? new Long(s6uVar.a) : null, l));
        return Unit.a;
        u6u u6uVar = objO instanceof u6u ? (u6u) objO : null;
        Long l2 = u6uVar != null ? new Long(u6uVar.a) : null;
        w8b w8bVar2 = new w8b(e6xVar, (byte) 3);
        z2mVar.j = l2;
        z2mVar.k = hz0Var;
        z2mVar.h = b;
        z2mVar.i = j;
        z2mVar.n = 2;
        Object objO2 = cn3.O(w8bVar2, z2mVar);
        if (objO2 != vo6Var) {
            l = l2;
            objO = objO2;
            hz0Var2 = hz0Var;
            if (objO instanceof s6u) {
                s6uVar = (s6u) objO;
            } else {
                s6uVar = null;
            }
            hz0Var2.b(new z6m(new Long(j), s6uVar != null ? new Long(s6uVar.a) : null, l));
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x0104  */
    /* JADX WARN: Code duplicated, block: B:63:0x0107  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0110  */
    /* JADX WARN: Code duplicated, block: B:69:0x0113  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0156  */
    /* JADX WARN: Code duplicated, block: B:84:0x015b  */
    /* JADX WARN: Code duplicated, block: B:85:0x015e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161  */
    /* JADX WARN: Code duplicated, block: B:88:0x016b  */
    /* JADX WARN: Code duplicated, block: B:90:0x016f  */
    /* JADX WARN: Code duplicated, block: B:91:0x017c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0180  */
    /* JADX WARN: Code duplicated, block: B:95:0x0184  */
    /* JADX WARN: Code duplicated, block: B:96:0x0188  */
    /* JADX WARN: Code duplicated, block: B:98:0x018b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(mm0 mm0Var, yk6 yk6Var) {
        a3m a3mVar;
        mm0 mm0Var2;
        v6u v6uVar;
        mm0 mm0Var3;
        v6u v6uVar2;
        Double d;
        u6u u6uVar;
        Integer num;
        Object objB;
        v6u v6uVar3;
        Double d2;
        u6u u6uVar2;
        v6u v6uVar4;
        pqe pqeVar;
        b40.c cVar;
        mm0 mm0Var4;
        Integer num2;
        upq upqVar;
        List list;
        u6u u6uVar3;
        Long l;
        Long l2;
        Long l3;
        if (yk6Var instanceof a3m) {
            a3mVar = (a3m) yk6Var;
            int i = a3mVar.n;
            if ((i & Level.ALL_INT) != 0) {
                a3mVar.n = i - Level.ALL_INT;
            } else {
                a3mVar = new a3m(this, yk6Var);
            }
        } else {
            a3mVar = new a3m(this, yk6Var);
        }
        Object objM = a3mVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a3mVar.n;
        int i3 = 2;
        Object[] objArr = 0;
        if (i2 == 0) {
            hzg.W(objM);
            w8b w8bVar = new w8b(this.a, (byte) 3);
            mm0Var2 = mm0Var;
            a3mVar.h = mm0Var2;
            a3mVar.n = 1;
            objM = cn3.M(w8bVar, a3mVar);
            if (objM != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            mm0Var2 = a3mVar.h;
            hzg.W(objM);
        } else {
            if (i2 == 2) {
                v6uVar2 = a3mVar.i;
                mm0Var3 = a3mVar.h;
                hzg.W(objM);
                d2 = (Double) objM;
                if (d2 != null) {
                    v6u v6uVar5 = v6uVar2;
                    d = new Double(q6c.t(d2.doubleValue()));
                    v6uVar = v6uVar5;
                } else {
                    v6uVar = v6uVar2;
                    d = null;
                }
                if (v6uVar instanceof u6u) {
                    u6uVar = (u6u) v6uVar;
                } else {
                    u6uVar = null;
                }
                if (u6uVar == null) {
                    num = null;
                    if (v6uVar instanceof u6u) {
                        u6uVar2 = (u6u) v6uVar;
                    } else {
                        u6uVar2 = null;
                    }
                    if (u6uVar2 == null) {
                    }
                    v6uVar4 = v6uVar;
                    pqeVar = null;
                    Double d3 = d;
                    mm0 mm0Var5 = mm0Var3;
                    long j = v6uVar4.a;
                    ol0 ol0Var = v6uVar4.b;
                    if (ol0Var != null) {
                    }
                    if (v6uVar4 instanceof u6u) {
                        u6uVar3 = (u6u) v6uVar4;
                    } else {
                        u6uVar3 = null;
                    }
                    if (u6uVar3 != null) {
                        l = new Long(u6uVar3.a);
                    } else {
                        l = null;
                    }
                    if (num != null) {
                        l2 = new Long(num.intValue());
                    } else {
                        l2 = null;
                    }
                    if (pqeVar != null) {
                    }
                    if (pqeVar != null) {
                        l3 = pqeVar.b;
                    } else {
                        l3 = null;
                    }
                    this.c.b(new vcm(d3, l3, mm0Var5, Boolean.valueOf(z), new Long(j), ol0Var, pqeVar != null ? pqeVar.c : null, l2, Boolean.valueOf(z), l));
                    return Unit.a;
                }
                long j2 = u6uVar.a;
                a3mVar.h = mm0Var3;
                a3mVar.i = v6uVar;
                a3mVar.j = d;
                a3mVar.k = null;
                a3mVar.n = 3;
                objB = ((hmq) this.e).b(j2, a3mVar);
                if (objB != vo6Var) {
                    v6uVar3 = v6uVar;
                    objM = objB;
                    if (objM instanceof upq) {
                        upqVar = (upq) objM;
                    } else {
                        upqVar = null;
                    }
                    if (upqVar != null) {
                        num = null;
                    } else {
                        num = null;
                    }
                    v6uVar = v6uVar3;
                    if (v6uVar instanceof u6u) {
                        u6uVar2 = (u6u) v6uVar;
                    } else {
                        u6uVar2 = null;
                    }
                    if (u6uVar2 == null) {
                    }
                    v6uVar4 = v6uVar;
                    pqeVar = null;
                    Double d4 = d;
                    mm0 mm0Var6 = mm0Var3;
                    long j3 = v6uVar4.a;
                    ol0 ol0Var2 = v6uVar4.b;
                    if (ol0Var2 != null) {
                    }
                    if (v6uVar4 instanceof u6u) {
                        u6uVar3 = (u6u) v6uVar4;
                    } else {
                        u6uVar3 = null;
                    }
                    if (u6uVar3 != null) {
                        l = new Long(u6uVar3.a);
                    } else {
                        l = null;
                    }
                    if (num != null) {
                        l2 = new Long(num.intValue());
                    } else {
                        l2 = null;
                    }
                    if (pqeVar != null) {
                    }
                    if (pqeVar != null) {
                        l3 = pqeVar.b;
                    } else {
                        l3 = null;
                    }
                    this.c.b(new vcm(d4, l3, mm0Var6, Boolean.valueOf(z), new Long(j3), ol0Var2, pqeVar != null ? pqeVar.c : null, l2, Boolean.valueOf(z), l));
                    return Unit.a;
                }
                return vo6Var;
            }
            if (i2 == 3) {
                d = a3mVar.j;
                v6uVar3 = a3mVar.i;
                mm0Var3 = a3mVar.h;
                hzg.W(objM);
                if (objM instanceof upq) {
                    upqVar = (upq) objM;
                } else {
                    upqVar = null;
                }
                if (upqVar != null || (list = upqVar.a) == null) {
                    num = null;
                } else {
                    num = new Integer(list.size());
                }
                v6uVar = v6uVar3;
                if (v6uVar instanceof u6u) {
                    u6uVar2 = (u6u) v6uVar;
                } else {
                    u6uVar2 = null;
                }
                if (u6uVar2 == null && (cVar = u6uVar2.d) != null) {
                    long jM35unboximpl = cVar.m35unboximpl();
                    v30 v30Var = new v30(u6uVar2.a);
                    a3mVar.h = mm0Var3;
                    a3mVar.i = v6uVar;
                    a3mVar.j = d;
                    a3mVar.k = num;
                    a3mVar.n = 4;
                    sqe sqeVar = this.i;
                    Object objK0 = ln1.K0(sqeVar.b, new qqe(sqeVar, jM35unboximpl, v30Var, null), a3mVar);
                    if (objK0 != vo6Var) {
                        v6uVar4 = v6uVar;
                        objM = objK0;
                        mm0Var4 = mm0Var3;
                        num2 = num;
                    }
                    return vo6Var;
                }
                v6uVar4 = v6uVar;
                pqeVar = null;
                Double d5 = d;
                mm0 mm0Var7 = mm0Var3;
                long j4 = v6uVar4.a;
                ol0 ol0Var3 = v6uVar4.b;
                boolean z = ol0Var3 != null;
                if (v6uVar4 instanceof u6u) {
                    u6uVar3 = (u6u) v6uVar4;
                } else {
                    u6uVar3 = null;
                }
                if (u6uVar3 != null) {
                    l = new Long(u6uVar3.a);
                } else {
                    l = null;
                }
                if (num != null) {
                    l2 = new Long(num.intValue());
                } else {
                    l2 = null;
                }
                boolean z2 = pqeVar != null ? pqeVar.a : false;
                if (pqeVar != null) {
                    l3 = pqeVar.b;
                } else {
                    l3 = null;
                }
                this.c.b(new vcm(d5, l3, mm0Var7, Boolean.valueOf(z2), new Long(j4), ol0Var3, pqeVar != null ? pqeVar.c : null, l2, Boolean.valueOf(z), l));
                return Unit.a;
            }
            if (i2 != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            num2 = a3mVar.k;
            d = a3mVar.j;
            v6uVar4 = a3mVar.i;
            mm0Var4 = a3mVar.h;
            hzg.W(objM);
        }
        pqeVar = (pqe) objM;
        mm0Var3 = mm0Var4;
        num = num2;
        Double d6 = d;
        mm0 mm0Var8 = mm0Var3;
        long j5 = v6uVar4.a;
        ol0 ol0Var4 = v6uVar4.b;
        if (ol0Var4 != null) {
        }
        if (v6uVar4 instanceof u6u) {
            u6uVar3 = (u6u) v6uVar4;
        } else {
            u6uVar3 = null;
        }
        if (u6uVar3 != null) {
            l = new Long(u6uVar3.a);
        } else {
            l = null;
        }
        if (num != null) {
            l2 = new Long(num.intValue());
        } else {
            l2 = null;
        }
        if (pqeVar != null) {
        }
        if (pqeVar != null) {
            l3 = pqeVar.b;
        } else {
            l3 = null;
        }
        this.c.b(new vcm(d6, l3, mm0Var8, Boolean.valueOf(z2), new Long(j5), ol0Var4, pqeVar != null ? pqeVar.c : null, l2, Boolean.valueOf(z), l));
        return Unit.a;
        v6uVar = (v6u) objM;
        if (v6uVar != null && ((v6uVar instanceof r6u) || (v6uVar instanceof s6u) || (v6uVar instanceof u6u))) {
            nm9 nm9Var = new nm9(i3, objArr == true ? 1 : 0, (byte) 22);
            a3mVar.h = mm0Var2;
            a3mVar.i = v6uVar;
            a3mVar.n = 2;
            Object objP = cn3.P(this.b, nm9Var, a3mVar);
            if (objP != vo6Var) {
                mm0 mm0Var9 = mm0Var2;
                v6uVar2 = v6uVar;
                objM = objP;
                mm0Var3 = mm0Var9;
                d2 = (Double) objM;
                if (d2 != null) {
                    v6u v6uVar6 = v6uVar2;
                    d = new Double(q6c.t(d2.doubleValue()));
                    v6uVar = v6uVar6;
                } else {
                    v6uVar = v6uVar2;
                    d = null;
                }
                if (v6uVar instanceof u6u) {
                    u6uVar = (u6u) v6uVar;
                } else {
                    u6uVar = null;
                }
                if (u6uVar == null) {
                    num = null;
                    if (v6uVar instanceof u6u) {
                        u6uVar2 = (u6u) v6uVar;
                    } else {
                        u6uVar2 = null;
                    }
                    if (u6uVar2 == null) {
                    }
                    v6uVar4 = v6uVar;
                    pqeVar = null;
                    Double d7 = d;
                    mm0 mm0Var10 = mm0Var3;
                    long j6 = v6uVar4.a;
                    ol0 ol0Var5 = v6uVar4.b;
                    if (ol0Var5 != null) {
                    }
                    if (v6uVar4 instanceof u6u) {
                        u6uVar3 = (u6u) v6uVar4;
                    } else {
                        u6uVar3 = null;
                    }
                    if (u6uVar3 != null) {
                        l = new Long(u6uVar3.a);
                    } else {
                        l = null;
                    }
                    if (num != null) {
                        l2 = new Long(num.intValue());
                    } else {
                        l2 = null;
                    }
                    if (pqeVar != null) {
                    }
                    if (pqeVar != null) {
                        l3 = pqeVar.b;
                    } else {
                        l3 = null;
                    }
                    this.c.b(new vcm(d7, l3, mm0Var10, Boolean.valueOf(z2), new Long(j6), ol0Var5, pqeVar != null ? pqeVar.c : null, l2, Boolean.valueOf(z), l));
                    return Unit.a;
                }
                long j7 = u6uVar.a;
                a3mVar.h = mm0Var3;
                a3mVar.i = v6uVar;
                a3mVar.j = d;
                a3mVar.k = null;
                a3mVar.n = 3;
                objB = ((hmq) this.e).b(j7, a3mVar);
                if (objB != vo6Var) {
                    v6uVar3 = v6uVar;
                    objM = objB;
                    if (objM instanceof upq) {
                        upqVar = (upq) objM;
                    } else {
                        upqVar = null;
                    }
                    if (upqVar != null) {
                        num = null;
                    } else {
                        num = null;
                    }
                    v6uVar = v6uVar3;
                    if (v6uVar instanceof u6u) {
                        u6uVar2 = (u6u) v6uVar;
                    } else {
                        u6uVar2 = null;
                    }
                    if (u6uVar2 == null) {
                    }
                    v6uVar4 = v6uVar;
                    pqeVar = null;
                    Double d8 = d;
                    mm0 mm0Var11 = mm0Var3;
                    long j8 = v6uVar4.a;
                    ol0 ol0Var6 = v6uVar4.b;
                    if (ol0Var6 != null) {
                    }
                    if (v6uVar4 instanceof u6u) {
                        u6uVar3 = (u6u) v6uVar4;
                    } else {
                        u6uVar3 = null;
                    }
                    if (u6uVar3 != null) {
                        l = new Long(u6uVar3.a);
                    } else {
                        l = null;
                    }
                    if (num != null) {
                        l2 = new Long(num.intValue());
                    } else {
                        l2 = null;
                    }
                    if (pqeVar != null) {
                    }
                    if (pqeVar != null) {
                        l3 = pqeVar.b;
                    } else {
                        l3 = null;
                    }
                    this.c.b(new vcm(d8, l3, mm0Var11, Boolean.valueOf(z2), new Long(j8), ol0Var6, pqeVar != null ? pqeVar.c : null, l2, Boolean.valueOf(z), l));
                    return Unit.a;
                }
            }
        } else {
            mm0Var3 = mm0Var2;
            d = null;
            if (v6uVar instanceof u6u) {
                u6uVar = (u6u) v6uVar;
            } else {
                u6uVar = null;
            }
            if (u6uVar == null) {
                num = null;
                if (v6uVar instanceof u6u) {
                    u6uVar2 = (u6u) v6uVar;
                } else {
                    u6uVar2 = null;
                }
                if (u6uVar2 == null) {
                }
                v6uVar4 = v6uVar;
                pqeVar = null;
                Double d9 = d;
                mm0 mm0Var12 = mm0Var3;
                long j9 = v6uVar4.a;
                ol0 ol0Var7 = v6uVar4.b;
                if (ol0Var7 != null) {
                }
                if (v6uVar4 instanceof u6u) {
                    u6uVar3 = (u6u) v6uVar4;
                } else {
                    u6uVar3 = null;
                }
                if (u6uVar3 != null) {
                    l = new Long(u6uVar3.a);
                } else {
                    l = null;
                }
                if (num != null) {
                    l2 = new Long(num.intValue());
                } else {
                    l2 = null;
                }
                if (pqeVar != null) {
                }
                if (pqeVar != null) {
                    l3 = pqeVar.b;
                } else {
                    l3 = null;
                }
                this.c.b(new vcm(d9, l3, mm0Var12, Boolean.valueOf(z2), new Long(j9), ol0Var7, pqeVar != null ? pqeVar.c : null, l2, Boolean.valueOf(z), l));
                return Unit.a;
            }
            long j10 = u6uVar.a;
            a3mVar.h = mm0Var3;
            a3mVar.i = v6uVar;
            a3mVar.j = d;
            a3mVar.k = null;
            a3mVar.n = 3;
            objB = ((hmq) this.e).b(j10, a3mVar);
            if (objB != vo6Var) {
                v6uVar3 = v6uVar;
                objM = objB;
                if (objM instanceof upq) {
                    upqVar = (upq) objM;
                } else {
                    upqVar = null;
                }
                if (upqVar != null) {
                    num = null;
                } else {
                    num = null;
                }
                v6uVar = v6uVar3;
                if (v6uVar instanceof u6u) {
                    u6uVar2 = (u6u) v6uVar;
                } else {
                    u6uVar2 = null;
                }
                if (u6uVar2 == null) {
                }
                v6uVar4 = v6uVar;
                pqeVar = null;
                Double d10 = d;
                mm0 mm0Var13 = mm0Var3;
                long j11 = v6uVar4.a;
                ol0 ol0Var8 = v6uVar4.b;
                if (ol0Var8 != null) {
                }
                if (v6uVar4 instanceof u6u) {
                    u6uVar3 = (u6u) v6uVar4;
                } else {
                    u6uVar3 = null;
                }
                if (u6uVar3 != null) {
                    l = new Long(u6uVar3.a);
                } else {
                    l = null;
                }
                if (num != null) {
                    l2 = new Long(num.intValue());
                } else {
                    l2 = null;
                }
                if (pqeVar != null) {
                }
                if (pqeVar != null) {
                    l3 = pqeVar.b;
                } else {
                    l3 = null;
                }
                this.c.b(new vcm(d10, l3, mm0Var13, Boolean.valueOf(z2), new Long(j11), ol0Var8, pqeVar != null ? pqeVar.c : null, l2, Boolean.valueOf(z), l));
                return Unit.a;
            }
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(boolean z, yk6 yk6Var) {
        b3m b3mVar;
        String strValueOf;
        String strValueOf2;
        if (yk6Var instanceof b3m) {
            b3mVar = (b3m) yk6Var;
            int i = b3mVar.k;
            if ((i & Level.ALL_INT) != 0) {
                b3mVar.k = i - Level.ALL_INT;
            } else {
                b3mVar = new b3m(this, yk6Var);
            }
        } else {
            b3mVar = new b3m(this, yk6Var);
        }
        Object objO = b3mVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b3mVar.k;
        if (i2 == 0) {
            hzg.W(objO);
            w8b w8bVar = new w8b(this.a, (byte) 3);
            b3mVar.h = z;
            b3mVar.k = 1;
            objO = cn3.O(w8bVar, b3mVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = b3mVar.h;
            hzg.W(objO);
        }
        boolean z2 = z;
        v6u v6uVar = (v6u) objO;
        pcz pczVar = this.f;
        ggz ggzVar = pczVar.O;
        ed0 ed0VarB = zi3.B(ggzVar != null ? ggzVar.getUid() : null);
        Long lF = pczVar.f();
        long jLongValue = lF != null ? lF.longValue() : 0L;
        String str = (v6uVar == null || (strValueOf2 = String.valueOf(v6uVar.a)) == null) ? "0" : strValueOf2;
        u6u u6uVar = v6uVar instanceof u6u ? (u6u) v6uVar : null;
        this.c.b(new nfm(ed0VarB, jLongValue, str, z2, (u6uVar == null || (strValueOf = String.valueOf(u6uVar.a)) == null) ? "0" : strValueOf));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(yk6 yk6Var) {
        c3m c3mVar;
        hz0 hz0Var;
        Long l;
        s6u s6uVar;
        if (yk6Var instanceof c3m) {
            c3mVar = (c3m) yk6Var;
            int i = c3mVar.l;
            if ((i & Level.ALL_INT) != 0) {
                c3mVar.l = i - Level.ALL_INT;
            } else {
                c3mVar = new c3m(this, yk6Var);
            }
        } else {
            c3mVar = new c3m(this, yk6Var);
        }
        Object objO = c3mVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c3mVar.l;
        e6x e6xVar = this.a;
        if (i2 == 0) {
            hzg.W(objO);
            w8b w8bVar = new w8b(e6xVar, (byte) 3);
            hz0Var = this.c;
            c3mVar.h = hz0Var;
            c3mVar.l = 1;
            objO = cn3.O(w8bVar, c3mVar);
            if (objO != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hz0Var = (hz0) c3mVar.h;
            hzg.W(objO);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hz0Var = c3mVar.i;
            l = (Long) c3mVar.h;
            hzg.W(objO);
        }
        if (objO instanceof s6u) {
            s6uVar = (s6u) objO;
        } else {
            s6uVar = null;
        }
        hz0Var.b(new n6n(s6uVar != null ? new Long(s6uVar.a) : null, l));
        return Unit.a;
        u6u u6uVar = objO instanceof u6u ? (u6u) objO : null;
        Long l2 = u6uVar != null ? new Long(u6uVar.a) : null;
        w8b w8bVar2 = new w8b(e6xVar, (byte) 3);
        c3mVar.h = l2;
        c3mVar.i = hz0Var;
        c3mVar.l = 2;
        Object objO2 = cn3.O(w8bVar2, c3mVar);
        if (objO2 != vo6Var) {
            l = l2;
            objO = objO2;
            if (objO instanceof s6u) {
                s6uVar = (s6u) objO;
            } else {
                s6uVar = null;
            }
            hz0Var.b(new n6n(s6uVar != null ? new Long(s6uVar.a) : null, l));
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(yk6 yk6Var) {
        d3m d3mVar;
        hz0 hz0Var;
        Long l;
        s6u s6uVar;
        if (yk6Var instanceof d3m) {
            d3mVar = (d3m) yk6Var;
            int i = d3mVar.l;
            if ((i & Level.ALL_INT) != 0) {
                d3mVar.l = i - Level.ALL_INT;
            } else {
                d3mVar = new d3m(this, yk6Var);
            }
        } else {
            d3mVar = new d3m(this, yk6Var);
        }
        Object objO = d3mVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = d3mVar.l;
        e6x e6xVar = this.a;
        if (i2 == 0) {
            hzg.W(objO);
            w8b w8bVar = new w8b(e6xVar, (byte) 3);
            hz0Var = this.c;
            d3mVar.h = hz0Var;
            d3mVar.l = 1;
            objO = cn3.O(w8bVar, d3mVar);
            if (objO != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hz0Var = (hz0) d3mVar.h;
            hzg.W(objO);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hz0Var = d3mVar.i;
            l = (Long) d3mVar.h;
            hzg.W(objO);
        }
        if (objO instanceof s6u) {
            s6uVar = (s6u) objO;
        } else {
            s6uVar = null;
        }
        hz0Var.b(new o6n(s6uVar != null ? new Long(s6uVar.a) : null, l));
        return Unit.a;
        u6u u6uVar = objO instanceof u6u ? (u6u) objO : null;
        Long l2 = u6uVar != null ? new Long(u6uVar.a) : null;
        w8b w8bVar2 = new w8b(e6xVar, (byte) 3);
        d3mVar.h = l2;
        d3mVar.i = hz0Var;
        d3mVar.l = 2;
        Object objO2 = cn3.O(w8bVar2, d3mVar);
        if (objO2 != vo6Var) {
            l = l2;
            objO = objO2;
            if (objO instanceof s6u) {
                s6uVar = (s6u) objO;
            } else {
                s6uVar = null;
            }
            hz0Var.b(new o6n(s6uVar != null ? new Long(s6uVar.a) : null, l));
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(yk6 yk6Var) {
        e3m e3mVar;
        hz0 hz0Var;
        Long l;
        s6u s6uVar;
        if (yk6Var instanceof e3m) {
            e3mVar = (e3m) yk6Var;
            int i = e3mVar.l;
            if ((i & Level.ALL_INT) != 0) {
                e3mVar.l = i - Level.ALL_INT;
            } else {
                e3mVar = new e3m(this, yk6Var);
            }
        } else {
            e3mVar = new e3m(this, yk6Var);
        }
        Object objO = e3mVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = e3mVar.l;
        e6x e6xVar = this.a;
        if (i2 == 0) {
            hzg.W(objO);
            w8b w8bVar = new w8b(e6xVar, (byte) 3);
            hz0Var = this.c;
            e3mVar.h = hz0Var;
            e3mVar.l = 1;
            objO = cn3.O(w8bVar, e3mVar);
            if (objO != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hz0Var = (hz0) e3mVar.h;
            hzg.W(objO);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hz0Var = e3mVar.i;
            l = (Long) e3mVar.h;
            hzg.W(objO);
        }
        if (objO instanceof s6u) {
            s6uVar = (s6u) objO;
        } else {
            s6uVar = null;
        }
        hz0Var.b(new p6n(s6uVar != null ? new Long(s6uVar.a) : null, l));
        return Unit.a;
        u6u u6uVar = objO instanceof u6u ? (u6u) objO : null;
        Long l2 = u6uVar != null ? new Long(u6uVar.a) : null;
        w8b w8bVar2 = new w8b(e6xVar, (byte) 3);
        e3mVar.h = l2;
        e3mVar.i = hz0Var;
        e3mVar.l = 2;
        Object objO2 = cn3.O(w8bVar2, e3mVar);
        if (objO2 != vo6Var) {
            l = l2;
            objO = objO2;
            if (objO instanceof s6u) {
                s6uVar = (s6u) objO;
            } else {
                s6uVar = null;
            }
            hz0Var.b(new p6n(s6uVar != null ? new Long(s6uVar.a) : null, l));
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:41:0x0106  */
    /* JADX WARN: Code duplicated, block: B:56:0x016d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0172  */
    /* JADX WARN: Code duplicated, block: B:62:0x0186  */
    /* JADX WARN: Code duplicated, block: B:64:0x0189  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:85:0x0203  */
    /* JADX WARN: Code duplicated, block: B:87:0x0207  */
    /* JADX WARN: Code duplicated, block: B:88:0x020c  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0123, code lost:
    
        if (r1 == r3) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.Long r33, defpackage.cm0 r34, b40.c r35, defpackage.v30 r36, defpackage.yk6 r37) {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i3m.i(java.lang.Long, cm0, b40$c, v30, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(yk6 yk6Var) {
        g3m g3mVar;
        hz0 hz0Var;
        if (yk6Var instanceof g3m) {
            g3mVar = (g3m) yk6Var;
            int i = g3mVar.k;
            if ((i & Level.ALL_INT) != 0) {
                g3mVar.k = i - Level.ALL_INT;
            } else {
                g3mVar = new g3m(this, yk6Var);
            }
        } else {
            g3mVar = new g3m(this, yk6Var);
        }
        Object objO = g3mVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g3mVar.k;
        if (i2 == 0) {
            hzg.W(objO);
            w8b w8bVar = new w8b(this.a, (byte) 3);
            hz0Var = this.c;
            g3mVar.h = hz0Var;
            g3mVar.k = 1;
            objO = cn3.O(w8bVar, g3mVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hz0Var = g3mVar.h;
            hzg.W(objO);
        }
        u6u u6uVar = objO instanceof u6u ? (u6u) objO : null;
        hz0Var.b(new fpz(ch0.Unknown, eh0.Navigator, u6uVar != null ? u6uVar.a : 0L));
        return Unit.a;
    }
}
