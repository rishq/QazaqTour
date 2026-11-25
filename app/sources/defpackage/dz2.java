package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dz2 {
    public final /* synthetic */ byte a;
    public final j6b b;

    public dz2(j6b j6bVar, byte b) {
        this.a = b;
        j6bVar.getClass();
        switch (b) {
            case 1:
                this.b = j6bVar;
                break;
            case 2:
                this.b = j6bVar;
                break;
            case 3:
                this.b = j6bVar;
                break;
            case 4:
                this.b = j6bVar;
                break;
            case 5:
                this.b = j6bVar;
                break;
            case 6:
                this.b = j6bVar;
                break;
            default:
                this.b = j6bVar;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x0123  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    public Object a(yk6 yk6Var) {
        whi whiVar;
        y8m y8mVar;
        n2q n2qVar;
        yyv yyvVar;
        yh20 yh20Var;
        byte b = this.a;
        j6b j6bVar = this.b;
        switch (b) {
            case 2:
                if (yk6Var instanceof whi) {
                    whiVar = (whi) yk6Var;
                    int i = whiVar.j;
                    if ((i & Level.ALL_INT) != 0) {
                        whiVar.j = i - Level.ALL_INT;
                    } else {
                        whiVar = new whi(this, yk6Var);
                    }
                } else {
                    whiVar = new whi(this, yk6Var);
                }
                Object objF = whiVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = whiVar.j;
                if (i2 == 0) {
                    hzg.W(objF);
                    phi phiVar = phi.h;
                    whiVar.j = 1;
                    objF = j6bVar.f(phiVar, whiVar);
                    if (objF == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(objF);
                }
                return Boolean.valueOf(objF == ohi.TREATMENT);
            case 3:
                if (yk6Var instanceof y8m) {
                    y8mVar = (y8m) yk6Var;
                    int i3 = y8mVar.j;
                    if ((i3 & Level.ALL_INT) != 0) {
                        y8mVar.j = i3 - Level.ALL_INT;
                    } else {
                        y8mVar = new y8m(this, yk6Var);
                    }
                } else {
                    y8mVar = new y8m(this, yk6Var);
                }
                Object objF2 = y8mVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = y8mVar.j;
                if (i4 == 0) {
                    hzg.W(objF2);
                    x8m x8mVar = x8m.h;
                    y8mVar.j = 1;
                    objF2 = j6bVar.f(x8mVar, y8mVar);
                    if (objF2 == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(objF2);
                }
                return Boolean.valueOf(objF2 == z8m.TREATMENT);
            case 4:
                if (yk6Var instanceof n2q) {
                    n2qVar = (n2q) yk6Var;
                    int i5 = n2qVar.j;
                    if ((i5 & Level.ALL_INT) != 0) {
                        n2qVar.j = i5 - Level.ALL_INT;
                    } else {
                        n2qVar = new n2q(this, yk6Var);
                    }
                } else {
                    n2qVar = new n2q(this, yk6Var);
                }
                Object objF3 = n2qVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = n2qVar.j;
                if (i6 == 0) {
                    hzg.W(objF3);
                    l2q l2qVar = l2q.h;
                    n2qVar.j = 1;
                    objF3 = j6bVar.f(l2qVar, n2qVar);
                    if (objF3 == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(objF3);
                }
                return Boolean.valueOf(objF3 == o2q.TREATMENT);
            case 5:
                if (yk6Var instanceof yyv) {
                    yyvVar = (yyv) yk6Var;
                    int i7 = yyvVar.j;
                    if ((i7 & Level.ALL_INT) != 0) {
                        yyvVar.j = i7 - Level.ALL_INT;
                    } else {
                        yyvVar = new yyv(this, yk6Var);
                    }
                } else {
                    yyvVar = new yyv(this, yk6Var);
                }
                Object objF4 = yyvVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = yyvVar.j;
                if (i8 == 0) {
                    hzg.W(objF4);
                    xyv xyvVar = xyv.h;
                    yyvVar.j = 1;
                    objF4 = j6bVar.f(xyvVar, yyvVar);
                    if (objF4 == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(objF4);
                }
                return Boolean.valueOf(objF4 == zyv.TREATMENT);
            default:
                if (yk6Var instanceof yh20) {
                    yh20Var = (yh20) yk6Var;
                    int i9 = yh20Var.j;
                    if ((i9 & Level.ALL_INT) != 0) {
                        yh20Var.j = i9 - Level.ALL_INT;
                    } else {
                        yh20Var = new yh20(this, yk6Var);
                    }
                } else {
                    yh20Var = new yh20(this, yk6Var);
                }
                Object objF5 = yh20Var.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = yh20Var.j;
                if (i10 == 0) {
                    hzg.W(objF5);
                    xh20 xh20Var = xh20.h;
                    yh20Var.j = 1;
                    objF5 = j6bVar.f(xh20Var, yh20Var);
                    if (objF5 == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(objF5);
                }
                return Boolean.valueOf(objF5 == zh20.TREATMENT);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(List list, yk6 yk6Var) {
        xrd xrdVar;
        Iterator it;
        if (yk6Var instanceof xrd) {
            xrdVar = (xrd) yk6Var;
            int i = xrdVar.k;
            if ((i & Level.ALL_INT) != 0) {
                xrdVar.k = i - Level.ALL_INT;
            } else {
                xrdVar = new xrd(this, yk6Var);
            }
        } else {
            xrdVar = new xrd(this, yk6Var);
        }
        Object obj = xrdVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xrdVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            it = list.iterator();
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = xrdVar.h;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            tso tsoVar = (tso) it.next();
            fnv fnvVar = new fnv(tsoVar.a, tsoVar.b);
            xrdVar.h = it;
            xrdVar.k = 1;
            if (this.b.j(fnvVar, xrdVar) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }
}
