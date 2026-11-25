package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hmq implements wpq {
    public static final long l;
    public static final /* synthetic */ int m = 0;
    public final vfa a;
    public final oea b;
    public final ufa c;
    public final yza d;
    public final dc8 e;
    public final ygt f;
    public final jft g;
    public final sht h;
    public final s0o i;
    public final dl j;
    public final io6 k;

    static {
        vu9 vu9Var = wu9.c;
        l = wu9.q(bb20.G0(90, cv9.DAYS), cv9.SECONDS);
    }

    public hmq(vfa vfaVar, oea oeaVar, ufa ufaVar, yza yzaVar, dc8 dc8Var, ygt ygtVar, jft jftVar, sht shtVar, s0o s0oVar, dl dlVar, io6 io6Var) {
        vfaVar.getClass();
        oeaVar.getClass();
        ufaVar.getClass();
        yzaVar.getClass();
        dc8Var.getClass();
        ygtVar.getClass();
        jftVar.getClass();
        shtVar.getClass();
        s0oVar.getClass();
        io6Var.getClass();
        this.a = vfaVar;
        this.b = oeaVar;
        this.c = ufaVar;
        this.d = yzaVar;
        this.e = dc8Var;
        this.f = ygtVar;
        this.g = jftVar;
        this.h = shtVar;
        this.i = s0oVar;
        this.j = dlVar;
        this.k = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        amq amqVar;
        Object next;
        if (yk6Var instanceof amq) {
            amqVar = (amq) yk6Var;
            int i = amqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                amqVar.k = i - Level.ALL_INT;
            } else {
                amqVar = new amq(this, yk6Var);
            }
        } else {
            amqVar = new amq(this, yk6Var);
        }
        Object objZ0 = amqVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = amqVar.k;
        if (i2 == 0) {
            hzg.W(objZ0);
            amqVar.h = j;
            amqVar.k = 1;
            dc8 dc8Var = this.e;
            dc8Var.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("\n                SELECT * FROM table_trail_pois_last_fetched_time\n                WHERE canonical_trail_id IN (");
            p45.l(1, sb);
            sb.append(")");
            sb.append("\n");
            sb.append("            ");
            objZ0 = khg.z0(dc8Var.a, true, true, new sb8(sb.toString(), new long[]{j}, (byte) 3), amqVar);
            if (objZ0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = amqVar.h;
            hzg.W(objZ0);
        }
        Iterator it = ((Iterable) objZ0).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((nra) next).b != j);
        nra nraVar = (nra) next;
        if (nraVar != null) {
            return new Long(nraVar.c);
        }
        return null;
    }

    public final Object b(long j, yk6 yk6Var) {
        return ln1.K0(this.k, new z32((Object) this, j, (Continuation) null, (byte) 6), yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, yk6 yk6Var) {
        bmq bmqVar;
        if (yk6Var instanceof bmq) {
            bmqVar = (bmq) yk6Var;
            int i = bmqVar.j;
            if ((i & Level.ALL_INT) != 0) {
                bmqVar.j = i - Level.ALL_INT;
            } else {
                bmqVar = new bmq(this, yk6Var);
            }
        } else {
            bmqVar = new bmq(this, yk6Var);
        }
        Object objZ0 = bmqVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bmqVar.j;
        if (i2 == 0) {
            hzg.W(objZ0);
            bmqVar.j = 1;
            objZ0 = khg.z0(this.e.a, true, false, new ub8(j, (byte) 18), bmqVar);
            if (objZ0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objZ0);
        }
        mra mraVar = (mra) objZ0;
        if (mraVar == null) {
            return null;
        }
        lra lraVar = mraVar.b;
        return new pmq(lraVar.a, lraVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094 A[LOOP:0: B:23:0x008e->B:25:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b8 -> B:30:0x00b9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable d(long r12, defpackage.yk6 r14) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hmq.d(long, yk6):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(long j, tpq tpqVar, yk6 yk6Var) {
        dmq dmqVar;
        Object objA;
        tpq tpqVar2;
        if (yk6Var instanceof dmq) {
            dmqVar = (dmq) yk6Var;
            int i = dmqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                dmqVar.k = i - Level.ALL_INT;
            } else {
                dmqVar = new dmq(this, yk6Var);
            }
        } else {
            dmqVar = new dmq(this, yk6Var);
        }
        dmq dmqVar2 = dmqVar;
        Object obj = dmqVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dmqVar2.k;
        if (i2 == 0) {
            hzg.W(obj);
            Continuation continuation = null;
            zlq zlqVar = new zlq(this, j, continuation, (byte) 1);
            q1 q1Var = new q1(this, j, continuation, (byte) 12);
            dmqVar2.h = tpqVar;
            dmqVar2.k = 1;
            objA = this.d.a(zlqVar, q1Var, dmqVar2);
            if (objA == vo6Var) {
                return vo6Var;
            }
            tpqVar2 = tpqVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tpq tpqVar3 = dmqVar2.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
            tpqVar2 = tpqVar3;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            return thB instanceof NetworkDisconnectedException ? tpqVar2 : new qpq(thB);
        }
        Pair pair = (Pair) objA;
        return new upq((List) pair.b, (pmq) pair.c);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:43:0x0102 A[LOOP:0: B:39:0x00e7->B:43:0x0102, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(long j, yk6 yk6Var) {
        emq emqVar;
        g8h g8hVar;
        ArrayList arrayList;
        het hetVarA;
        bot botVar;
        if (yk6Var instanceof emq) {
            emqVar = (emq) yk6Var;
            int i = emqVar.l;
            if ((i & Level.ALL_INT) != 0) {
                emqVar.l = i - Level.ALL_INT;
            } else {
                emqVar = new emq(this, yk6Var);
            }
        } else {
            emqVar = new emq(this, yk6Var);
        }
        Object objZ0 = emqVar.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = emqVar.l;
        if (i2 == 0) {
            hzg.W(objZ0);
            if (this.i.isConnected()) {
                emqVar.h = j;
                emqVar.l = 1;
                Object objG = g(j, emqVar);
                if (objG != obj) {
                    return objG;
                }
            } else {
                emqVar.h = j;
                emqVar.l = 2;
                dc8 dc8Var = this.e;
                dc8Var.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("\n                SELECT * FROM table_poi\n                WHERE canonical_poi_id IN (");
                p45.l(1, sb);
                sb.append(")");
                sb.append("\n");
                sb.append("            ");
                objZ0 = khg.z0(dc8Var.a, true, true, new qb8(sb.toString(), new long[]{j}, dc8Var, (byte) 0), emqVar);
                if (objZ0 != obj) {
                }
            }
            return obj;
        }
        if (i2 == 1) {
            hzg.W(objZ0);
            return objZ0;
        }
        if (i2 == 2) {
            j = emqVar.h;
            hzg.W(objZ0);
        } else {
            if (i2 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g8hVar = emqVar.i;
            hzg.W(objZ0);
        }
        List<h8h> list = (List) objZ0;
        arrayList = new ArrayList(jz4.q(10, list));
        for (h8h h8hVar : list) {
            this.h.getClass();
            hetVarA = sht.a(h8hVar, null);
            botVar = hetVarA.b;
            if (botVar != null) {
                k530.f("Related review must have a remote ID");
                return null;
            }
            arrayList.add(new wzs(botVar.a, hetVarA.c));
        }
        return new slq(uhj.R(g8hVar, arrayList));
        g8h g8hVar2 = (g8h) CollectionsKt.firstOrNull((List) objZ0);
        if (g8hVar2 == null) {
            return qlq.a;
        }
        List list2 = g8hVar2.c;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            phd.g(((m8h) it.next()).b, arrayList2);
        }
        emqVar.i = g8hVar2;
        emqVar.h = j;
        emqVar.l = 3;
        Object objJ = this.f.j(arrayList2, emqVar);
        if (objJ != obj) {
            objZ0 = objJ;
            g8hVar = g8hVar2;
            List<h8h> list3 = (List) objZ0;
            arrayList = new ArrayList(jz4.q(10, list3));
            while (r15.hasNext()) {
                this.h.getClass();
                hetVarA = sht.a(h8hVar, null);
                botVar = hetVarA.b;
                if (botVar != null) {
                    k530.f("Related review must have a remote ID");
                    return null;
                }
                arrayList.add(new wzs(botVar.a, hetVarA.c));
            }
            return new slq(uhj.R(g8hVar, arrayList));
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(long j, yk6 yk6Var) {
        fmq fmqVar;
        Object objA;
        if (yk6Var instanceof fmq) {
            fmqVar = (fmq) yk6Var;
            int i = fmqVar.j;
            if ((i & Level.ALL_INT) != 0) {
                fmqVar.j = i - Level.ALL_INT;
            } else {
                fmqVar = new fmq(this, yk6Var);
            }
        } else {
            fmqVar = new fmq(this, yk6Var);
        }
        Object obj = fmqVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fmqVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            Continuation continuation = null;
            zlq zlqVar = new zlq(this, j, continuation, (byte) 2);
            gmq gmqVar = new gmq(this, continuation, (byte) 0);
            fmqVar.j = 1;
            objA = this.d.a(zlqVar, gmqVar, fmqVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new slq((ilq) objA);
        }
        return thB instanceof NetworkDisconnectedException ? plq.a : new olq(thB);
    }
}
