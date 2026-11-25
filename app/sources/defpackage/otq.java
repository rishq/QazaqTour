package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class otq {
    public final uu4 a;
    public final o220 b;
    public final qx4 c;
    public final ir5 d;
    public final ofy e;
    public y1x f;
    public int g;
    public final oil h;

    public otq(uu4 uu4Var, o220 o220Var, qx4 qx4Var, ir5 ir5Var, ofy ofyVar) {
        uu4Var.getClass();
        o220Var.getClass();
        qx4Var.getClass();
        ofyVar.getClass();
        this.a = uu4Var;
        this.b = o220Var;
        this.c = qx4Var;
        this.d = ir5Var;
        this.e = ofyVar;
        this.h = uq50.f();
    }

    public static boolean c(j020 j020Var, long j, List list) {
        if (h0t.a(j020Var.a(), j)) {
            return true;
        }
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (h0t.a(((hw4) it.next()).a.a, j)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008d A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:28:0x0087, B:30:0x008d, B:35:0x0097, B:37:0x009b, B:40:0x00b1, B:42:0x00b7, B:48:0x00fc, B:50:0x0102, B:44:0x00ce, B:45:0x00f0), top: B:57:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:28:0x0087, B:30:0x008d, B:35:0x0097, B:37:0x009b, B:40:0x00b1, B:42:0x00b7, B:48:0x00fc, B:50:0x0102, B:44:0x00ce, B:45:0x00f0), top: B:57:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0101  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(long j, j020 j020Var, mr4 mr4Var, yk6 yk6Var) throws Throwable {
        mtq mtqVar;
        to6 to6Var;
        mil milVar;
        long j2;
        j020 j020Var2;
        mil milVar2;
        to6 to6Var2;
        long j3;
        j020 j020Var3;
        mil milVar3;
        mx4 mx4Var;
        lx4 lx4Var;
        ycd cedVar;
        y1x y1xVarO;
        List list;
        if (yk6Var instanceof mtq) {
            mtqVar = (mtq) yk6Var;
            int i = mtqVar.n;
            if ((i & Level.ALL_INT) != 0) {
                mtqVar.n = i - Level.ALL_INT;
            } else {
                mtqVar = new mtq(this, yk6Var);
            }
        } else {
            mtqVar = new mtq(this, yk6Var);
        }
        Object objD = mtqVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mtqVar.n;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(objD);
                mtqVar.i = j020Var;
                to6Var = mr4Var;
                mtqVar.j = to6Var;
                milVar = this.h;
                mtqVar.k = milVar;
                j2 = j;
                mtqVar.h = j2;
                mtqVar.n = 1;
                if (milVar.a(mtqVar) != vo6Var) {
                    j020Var2 = j020Var;
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j3 = mtqVar.h;
                milVar2 = mtqVar.k;
                to6 to6Var3 = mtqVar.j;
                j020Var3 = mtqVar.i;
                try {
                    hzg.W(objD);
                    milVar3 = milVar2;
                    to6Var2 = to6Var3;
                    try {
                        mx4Var = (mx4) objD;
                        if (mx4Var instanceof lx4) {
                            lx4Var = (lx4) mx4Var;
                        } else {
                            lx4Var = null;
                        }
                        if (lx4Var != null || (list = lx4Var.a) == null) {
                            cedVar = null;
                        } else {
                            boolean zC = c(j020Var3, j3, list);
                            boolean zA = h0t.a(j020Var3.a(), j3);
                            ir5 ir5Var = this.d;
                            ofy ofyVar = this.e;
                            if (zC && j020Var3.g()) {
                                tfj.i(ofyVar.a(), "PollForCollaborativeListUseCase", "User is collaborator on collaborative list, polling sync and collaborators for changes", null, 12);
                                cedVar = ir5Var.l(new ktq(this, j020Var3, j3, to6Var2, null));
                            } else if (zA) {
                                tfj.i(ofyVar.a(), "PollForCollaborativeListUseCase", "User is owner of list, but no collaborators, polling collaborators for changes", null, 12);
                                cedVar = new ced(ir5Var.l(new f4k((Object) this, (Object) j020Var3, continuation, (byte) 11)), new ltq(this, j020Var3, j3, to6Var2, null), (byte) 2);
                            } else {
                                tfj.i(ofyVar.a(), "PollForCollaborativeListUseCase", "User is not owner of list and there are no collaborators, not polling for changes", null, 12);
                                cedVar = null;
                            }
                        }
                        if (cedVar != null) {
                            y1xVarO = uq50.O(cedVar, to6Var2);
                        } else {
                            y1xVarO = null;
                        }
                        this.f = y1xVarO;
                        Unit unit = Unit.a;
                        milVar3.c(null);
                        return Unit.a;
                    } catch (Throwable th) {
                        th = th;
                        milVar2 = milVar3;
                        milVar2.c(null);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    milVar2.c(null);
                    throw th;
                }
            }
            j2 = mtqVar.h;
            mil milVar4 = mtqVar.k;
            to6 to6Var4 = mtqVar.j;
            j020Var2 = mtqVar.i;
            hzg.W(objD);
            milVar = milVar4;
            to6Var = to6Var4;
            qx4 qx4Var = this.c;
            long jB = j020Var2.b();
            mtqVar.i = j020Var2;
            mtqVar.j = to6Var;
            mtqVar.k = milVar;
            mtqVar.h = j2;
            mtqVar.n = 2;
            objD = qx4Var.d(jB, true, mtqVar);
            if (objD != vo6Var) {
                to6Var2 = to6Var;
                j3 = j2;
                j020Var3 = j020Var2;
                milVar3 = milVar;
                mx4Var = (mx4) objD;
                if (mx4Var instanceof lx4) {
                    lx4Var = (lx4) mx4Var;
                } else {
                    lx4Var = null;
                }
                if (lx4Var != null) {
                    cedVar = null;
                } else {
                    cedVar = null;
                }
                if (cedVar != null) {
                    y1xVarO = uq50.O(cedVar, to6Var2);
                } else {
                    y1xVarO = null;
                }
                this.f = y1xVarO;
                Unit unit2 = Unit.a;
                milVar3.c(null);
                return Unit.a;
            }
            return vo6Var;
        } catch (Throwable th3) {
            th = th3;
            milVar2 = milVar;
            milVar2.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        ntq ntqVar;
        oil oilVar;
        if (yk6Var instanceof ntq) {
            ntqVar = (ntq) yk6Var;
            int i = ntqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                ntqVar.k = i - Level.ALL_INT;
            } else {
                ntqVar = new ntq(this, yk6Var);
            }
        } else {
            ntqVar = new ntq(this, yk6Var);
        }
        Object obj = ntqVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ntqVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = this.h;
            ntqVar.h = oilVar2;
            ntqVar.k = 1;
            if (oilVar2.a(ntqVar) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = ntqVar.h;
            hzg.W(obj);
        }
        try {
            y1x y1xVar = this.f;
            if (y1xVar != null) {
                y1xVar.a(null);
                Unit unit = Unit.a;
            }
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }
}
