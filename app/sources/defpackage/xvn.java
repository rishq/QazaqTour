package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.deeplink.navtypes.LogbookEntryPoint;
import com.qazaqtour.infra.deeplink.navtypes.ResultEntryPoint;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xvn {
    public final hz0 a;
    public final dsn b;
    public final s0o c;
    public final fvn d;

    public xvn(hz0 hz0Var, dsn dsnVar, s0o s0oVar, fvn fvnVar) {
        hz0Var.getClass();
        dsnVar.getClass();
        s0oVar.getClass();
        this.a = hz0Var;
        this.b = dsnVar;
        this.c = s0oVar;
        this.d = fvnVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        nvn nvnVar;
        if (yk6Var instanceof nvn) {
            nvnVar = (nvn) yk6Var;
            int i = nvnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                nvnVar.j = i - Level.ALL_INT;
            } else {
                nvnVar = new nvn(this, yk6Var);
            }
        } else {
            nvnVar = new nvn(this, yk6Var);
        }
        Object objO = nvnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nvnVar.j;
        if (i2 == 0) {
            hzg.W(objO);
            nvnVar.j = 1;
            objO = ((jnn) this.b).o(nvnVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        csn csnVar = (csn) objO;
        if (csnVar instanceof bsn) {
            return new Long(((bsn) csnVar).a.size());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        ovn ovnVar;
        if (yk6Var instanceof ovn) {
            ovnVar = (ovn) yk6Var;
            int i = ovnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ovnVar.j = i - Level.ALL_INT;
            } else {
                ovnVar = new ovn(this, yk6Var);
            }
        } else {
            ovnVar = new ovn(this, yk6Var);
        }
        Object objH = ovnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ovnVar.j;
        if (i2 == 0) {
            hzg.W(objH);
            ovnVar.j = 1;
            objH = ((jnn) this.b).h(ovnVar);
            if (objH == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objH);
        }
        csn csnVar = (csn) objH;
        if (csnVar instanceof bsn) {
            return new Long(((bsn) csnVar).a.size());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object c(long j, long j2, long j3, id0 id0Var, yk6 yk6Var) {
        pvn pvnVar;
        id0 id0Var2;
        long j4;
        long j5;
        Object objJ;
        if (yk6Var instanceof pvn) {
            pvnVar = (pvn) yk6Var;
            int i = pvnVar.m;
            if ((i & Level.ALL_INT) != 0) {
                pvnVar.m = i - Level.ALL_INT;
            } else {
                pvnVar = new pvn(this, yk6Var);
            }
        } else {
            pvnVar = new pvn(this, yk6Var);
        }
        Object obj = pvnVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pvnVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            id0Var2 = id0Var;
            pvnVar.j = id0Var2;
            j4 = j2;
            pvnVar.h = j4;
            j5 = j3;
            pvnVar.i = j5;
            pvnVar.m = 1;
            objJ = ((jnn) this.b).j(j, pvnVar);
            if (objJ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j6 = pvnVar.i;
            long j7 = pvnVar.h;
            id0 id0Var3 = pvnVar.j;
            hzg.W(obj);
            objJ = obj;
            id0Var2 = id0Var3;
            j5 = j6;
            j4 = j7;
        }
        zjn zjnVar = (zjn) objJ;
        uun uunVarA = zjnVar != null ? zjnVar.a(j4) : null;
        uun uunVarA2 = zjnVar != null ? zjnVar.a(j5) : null;
        if (zjnVar == null || uunVarA == null || uunVarA2 == null) {
            return Unit.a;
        }
        long j8 = uunVarA.j;
        id0 id0Var4 = id0Var2;
        this.a.b(new znn(id0Var4, new Long(uunVarA2.j), uunVarA2.d, new Long(j8), uunVarA.d));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object d(long j, long j2, boolean z, wnn wnnVar, yk6 yk6Var) {
        qvn qvnVar;
        boolean z2;
        long j3;
        long j4;
        wnn wnnVar2;
        Object next;
        if (yk6Var instanceof qvn) {
            qvnVar = (qvn) yk6Var;
            int i = qvnVar.n;
            if ((i & Level.ALL_INT) != 0) {
                qvnVar.n = i - Level.ALL_INT;
            } else {
                qvnVar = new qvn(this, yk6Var);
            }
        } else {
            qvnVar = new qvn(this, yk6Var);
        }
        Object obj = qvnVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qvnVar.n;
        go0 go0Var = null;
        if (i2 == 0) {
            hzg.W(obj);
            qvnVar.k = wnnVar;
            qvnVar.h = j;
            qvnVar.i = j2;
            qvnVar.j = z;
            qvnVar.n = 1;
            Object objK = ((jnn) this.b).k(j, qvnVar);
            if (objK == vo6Var) {
                return vo6Var;
            }
            z2 = z;
            j3 = j2;
            j4 = j;
            wnnVar2 = wnnVar;
            obj = objK;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = qvnVar.j;
            j3 = qvnVar.i;
            j4 = qvnVar.h;
            wnnVar2 = qvnVar.k;
            hzg.W(obj);
        }
        zjn zjnVar = (zjn) obj;
        if (zjnVar == null) {
            return Unit.a;
        }
        Iterator it = zjnVar.d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((uun) next).a != j3);
        uun uunVar = (uun) next;
        if (uunVar == null) {
            return Unit.a;
        }
        int i3 = wnnVar2 == null ? -1 : mvn.a[wnnVar2.ordinal()];
        if (i3 != -1) {
            if (i3 == 1) {
                go0Var = go0.WrongIdentification;
            } else if (i3 == 2) {
                go0Var = go0.IncorrectDescription;
            } else if (i3 == 3) {
                go0Var = go0.IncorrectReferenceImage;
            } else {
                if (i3 != 4) {
                    k530.a();
                    return null;
                }
                go0Var = go0.Other;
            }
        }
        this.a.b(new bon(Boolean.valueOf(z2), go0Var, j4, new Long(uunVar.j), uunVar.d));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(LogbookEntryPoint logbookEntryPoint, yk6 yk6Var) {
        rvn rvnVar;
        eo0 eo0Var;
        hz0 hz0Var;
        eo0 eo0Var2;
        Long l;
        hz0 hz0Var2;
        if (yk6Var instanceof rvn) {
            rvnVar = (rvn) yk6Var;
            int i = rvnVar.m;
            if ((i & Level.ALL_INT) != 0) {
                rvnVar.m = i - Level.ALL_INT;
            } else {
                rvnVar = new rvn(this, yk6Var);
            }
        } else {
            rvnVar = new rvn(this, yk6Var);
        }
        Object obj = rvnVar.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = rvnVar.m;
        if (i2 != 0) {
            if (i2 == 1) {
                hz0 hz0Var3 = rvnVar.i;
                eo0 eo0Var3 = rvnVar.h;
                hzg.W(obj);
                hz0Var = hz0Var3;
                eo0Var = eo0Var3;
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l = rvnVar.j;
                hz0Var2 = rvnVar.i;
                eo0Var2 = rvnVar.h;
                hzg.W(obj);
            }
            hz0Var2.b(new eon(l, (Long) obj, eo0Var2, Boolean.valueOf(this.c.isConnected())));
            return Unit.a;
        }
        hzg.W(obj);
        int i3 = mvn.d[logbookEntryPoint.ordinal()];
        if (i3 == 1) {
            eo0Var = eo0.Profile;
        } else if (i3 == 2) {
            eo0Var = eo0.CameraState;
        } else {
            if (i3 != 3) {
                k530.a();
                return null;
            }
            eo0Var = eo0.ObservationIdResultsPage;
        }
        rvnVar.h = eo0Var;
        hz0 hz0Var4 = this.a;
        rvnVar.i = hz0Var4;
        rvnVar.m = 1;
        Object objA = a(rvnVar);
        if (objA != obj2) {
            hz0Var = hz0Var4;
            obj = objA;
        }
        return obj2;
        Long l2 = (Long) obj;
        rvnVar.h = eo0Var;
        rvnVar.i = hz0Var;
        rvnVar.j = l2;
        rvnVar.m = 2;
        Object objB = b(rvnVar);
        if (objB != obj2) {
            eo0Var2 = eo0Var;
            l = l2;
            obj = objB;
            hz0Var2 = hz0Var;
            hz0Var2.b(new eon(l, (Long) obj, eo0Var2, Boolean.valueOf(this.c.isConnected())));
            return Unit.a;
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(long j, long j2, yk6 yk6Var) {
        svn svnVar;
        if (yk6Var instanceof svn) {
            svnVar = (svn) yk6Var;
            int i = svnVar.k;
            if ((i & Level.ALL_INT) != 0) {
                svnVar.k = i - Level.ALL_INT;
            } else {
                svnVar = new svn(this, yk6Var);
            }
        } else {
            svnVar = new svn(this, yk6Var);
        }
        Object objJ = svnVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = svnVar.k;
        if (i2 == 0) {
            hzg.W(objJ);
            svnVar.h = j2;
            svnVar.k = 1;
            objJ = ((jnn) this.b).j(j, svnVar);
            if (objJ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = svnVar.h;
            hzg.W(objJ);
        }
        zjn zjnVar = (zjn) objJ;
        uun uunVarA = zjnVar != null ? zjnVar.a(j2) : null;
        this.a.b(new fon(uunVarA != null ? new Long(uunVarA.j) : null, uunVarA != null ? uunVarA.d : null));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(long j, long j2, ResultEntryPoint resultEntryPoint, yk6 yk6Var) {
        tvn tvnVar;
        eo0 eo0Var;
        eo0 eo0Var2;
        if (yk6Var instanceof tvn) {
            tvnVar = (tvn) yk6Var;
            int i = tvnVar.l;
            if ((i & Level.ALL_INT) != 0) {
                tvnVar.l = i - Level.ALL_INT;
            } else {
                tvnVar = new tvn(this, yk6Var);
            }
        } else {
            tvnVar = new tvn(this, yk6Var);
        }
        Object objJ = tvnVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tvnVar.l;
        if (i2 == 0) {
            hzg.W(objJ);
            int i3 = mvn.b[resultEntryPoint.ordinal()];
            if (i3 == 1) {
                eo0Var = eo0.CameraState;
            } else if (i3 == 2) {
                eo0Var = this.c.isConnected() ? eo0.LogbookPriorIdentification : eo0.LogbookPriorOfflineEntry;
            } else if (i3 == 3) {
                eo0Var = eo0.Profile;
            } else {
                if (i3 != 4) {
                    k530.a();
                    return null;
                }
                eo0Var = eo0.Unknown;
            }
            tvnVar.i = eo0Var;
            tvnVar.h = j2;
            tvnVar.l = 1;
            objJ = ((jnn) this.b).j(j, tvnVar);
            if (objJ == vo6Var) {
                return vo6Var;
            }
            eo0Var2 = eo0Var;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = tvnVar.h;
            eo0Var2 = tvnVar.i;
            hzg.W(objJ);
        }
        zjn zjnVar = (zjn) objJ;
        if (zjnVar == null) {
            return Unit.a;
        }
        uun uunVarA = zjnVar.a(j2);
        this.a.b(new hon(eo0Var2, new Long(uunVarA.j), uunVarA.d));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(long j, long j2, yk6 yk6Var) {
        uvn uvnVar;
        if (yk6Var instanceof uvn) {
            uvnVar = (uvn) yk6Var;
            int i = uvnVar.k;
            if ((i & Level.ALL_INT) != 0) {
                uvnVar.k = i - Level.ALL_INT;
            } else {
                uvnVar = new uvn(this, yk6Var);
            }
        } else {
            uvnVar = new uvn(this, yk6Var);
        }
        Object objJ = uvnVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = uvnVar.k;
        if (i2 == 0) {
            hzg.W(objJ);
            uvnVar.h = j2;
            uvnVar.k = 1;
            objJ = ((jnn) this.b).j(j, uvnVar);
            if (objJ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = uvnVar.h;
            hzg.W(objJ);
        }
        zjn zjnVar = (zjn) objJ;
        if (zjnVar == null) {
            return Unit.a;
        }
        uun uunVarA = zjnVar.a(j2);
        this.a.b(new ion(new Long(uunVarA.j), uunVarA.d));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(long j, long j2, yk6 yk6Var) {
        vvn vvnVar;
        if (yk6Var instanceof vvn) {
            vvnVar = (vvn) yk6Var;
            int i = vvnVar.k;
            if ((i & Level.ALL_INT) != 0) {
                vvnVar.k = i - Level.ALL_INT;
            } else {
                vvnVar = new vvn(this, yk6Var);
            }
        } else {
            vvnVar = new vvn(this, yk6Var);
        }
        Object objJ = vvnVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vvnVar.k;
        if (i2 == 0) {
            hzg.W(objJ);
            vvnVar.h = j2;
            vvnVar.k = 1;
            objJ = ((jnn) this.b).j(j, vvnVar);
            if (objJ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = vvnVar.h;
            hzg.W(objJ);
        }
        zjn zjnVar = (zjn) objJ;
        if (zjnVar == null) {
            return Unit.a;
        }
        uun uunVarA = zjnVar.a(j2);
        this.a.b(new gon(new Long(uunVarA.j), uunVarA.d));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(long j, long j2, yk6 yk6Var) {
        wvn wvnVar;
        String str;
        if (yk6Var instanceof wvn) {
            wvnVar = (wvn) yk6Var;
            int i = wvnVar.k;
            if ((i & Level.ALL_INT) != 0) {
                wvnVar.k = i - Level.ALL_INT;
            } else {
                wvnVar = new wvn(this, yk6Var);
            }
        } else {
            wvnVar = new wvn(this, yk6Var);
        }
        Object objJ = wvnVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wvnVar.k;
        if (i2 == 0) {
            hzg.W(objJ);
            wvnVar.h = j2;
            wvnVar.k = 1;
            objJ = ((jnn) this.b).j(j, wvnVar);
            if (objJ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = wvnVar.h;
            hzg.W(objJ);
        }
        zjn zjnVar = (zjn) objJ;
        uun uunVarA = zjnVar != null ? zjnVar.a(j2) : null;
        if (uunVarA != null && (str = uunVarA.d) != null) {
            this.a.b(new lon(str));
        }
        return Unit.a;
    }

    public final void k() {
        fvn fvnVar = this.d;
        this.a.b(new kon(Boolean.valueOf(!((Boolean) fvnVar.a.getValue(fvnVar, fvn.c[0])).booleanValue())));
    }
}
