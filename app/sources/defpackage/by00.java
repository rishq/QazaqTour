package defpackage;

import android.os.SystemClock;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException;
import java.time.Instant;
import java.time.Month;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class by00 {
    public static final long g;
    public static final long h;
    public final aw00 a;
    public final yza b;
    public final rz00 c;
    public final loe d;
    public final g4y e;
    public final ofy f;

    static {
        vu9 vu9Var = wu9.c;
        g = bb20.G0(2, cv9.SECONDS);
        h = bb20.G0(5, cv9.MINUTES);
    }

    public by00(aw00 aw00Var, yza yzaVar, rz00 rz00Var, loe loeVar, g4y g4yVar, ofy ofyVar) {
        aw00Var.getClass();
        yzaVar.getClass();
        g4yVar.getClass();
        ofyVar.getClass();
        this.a = aw00Var;
        this.b = yzaVar;
        this.c = rz00Var;
        this.d = loeVar;
        this.e = g4yVar;
        this.f = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x0189 A[PHI: r12
  0x0189: PHI (r12v18 long) = (r12v16 long), (r12v19 long) binds: [B:76:0x0176, B:82:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x020c  */
    /* JADX WARN: Code duplicated, block: B:95:0x022a A[RETURN] */
    public final Object a(String str, guy guyVar, List list, List list2, String str2, yk6 yk6Var) {
        yx00 yx00Var;
        String displayName;
        String str3;
        Integer numValueOf;
        long jElapsedRealtime;
        Object objB;
        String str4;
        String str5;
        Object obj;
        Object obj2;
        long j;
        long jElapsedRealtime2;
        if (yk6Var instanceof yx00) {
            yx00Var = (yx00) yk6Var;
            int i = yx00Var.k;
            if ((i & Level.ALL_INT) != 0) {
                yx00Var.k = i - Level.ALL_INT;
            } else {
                yx00Var = new yx00(this, yk6Var);
            }
        } else {
            yx00Var = new yx00(this, yk6Var);
        }
        Object objD = yx00Var.i;
        Object obj3 = vo6.COROUTINE_SUSPENDED;
        int i2 = yx00Var.k;
        ofy ofyVar = this.f;
        g4y g4yVar = this.e;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                jElapsedRealtime = yx00Var.h;
                hzg.W(objD);
                objB = ((gct) objD).b;
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = yx00Var.h;
                hzg.W(objD);
            }
            obj2 = (qz00) objD;
            jElapsedRealtime = j;
            if (obj2 == null) {
                tfj.k(ofyVar.a(), "TripPlannerRepository", "Trip planner create returned no task id", null, b(0, jElapsedRealtime, null), null, 20);
                obj2 = gz00.a;
            }
            ((duy) g4yVar).getClass();
            jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (obj2 instanceof pz00) {
                return obj2;
            }
            pz00 pz00Var = (pz00) obj2;
            Long lValueOf = Long.valueOf(jElapsedRealtime2);
            String str6 = pz00Var.a;
            String str7 = pz00Var.b;
            String str8 = pz00Var.c;
            String str9 = pz00Var.d;
            List list3 = pz00Var.e;
            List list4 = pz00Var.f;
            str6.getClass();
            list4.getClass();
            return new pz00(str6, str7, str8, str9, list3, list4, lValueOf);
        }
        hzg.W(objD);
        if (guyVar != null) {
            if (guyVar instanceof fuy) {
                fuy fuyVar = (fuy) guyVar;
                displayName = fuyVar.a + " to " + fuyVar.b;
            } else {
                if (!(guyVar instanceof euy)) {
                    k530.a();
                    return null;
                }
                Month month = ((euy) guyVar).a;
                if (month != null) {
                    displayName = month.getDisplayName(TextStyle.FULL, Locale.getDefault());
                } else {
                    str3 = null;
                }
            }
            str3 = displayName;
        } else {
            str3 = null;
        }
        if (guyVar == null) {
            numValueOf = null;
        } else if (guyVar instanceof fuy) {
            fuy fuyVar2 = (fuy) guyVar;
            numValueOf = Integer.valueOf((int) (ChronoUnit.DAYS.between(fuyVar2.a, fuyVar2.b) + 1));
        } else {
            if (!(guyVar instanceof euy)) {
                k530.a();
                return null;
            }
            int i3 = ((euy) guyVar).b;
            Integer numValueOf2 = Integer.valueOf(i3);
            if (i3 > 0) {
                numValueOf = numValueOf2;
            } else {
                numValueOf = null;
            }
        }
        List list5 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list5));
        Iterator it = list5.iterator();
        while (true) {
            int i4 = 3;
            if (!it.hasNext()) {
                List list6 = list2;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list6));
                Iterator it2 = list6.iterator();
                while (it2.hasNext()) {
                    int i5 = cy00.b[((zw00) it2.next()).ordinal()];
                    if (i5 == 1) {
                        str4 = "dog_friendly";
                    } else if (i5 == 2) {
                        str4 = "kid_friendly";
                    } else if (i5 == i4) {
                        str4 = "popular_trails";
                    } else if (i5 == 4) {
                        str4 = "hidden_gems";
                    } else {
                        if (i5 != 5) {
                            k530.a();
                            return null;
                        }
                        str4 = "epic_views";
                    }
                    arrayList2.add(str4);
                    i4 = 3;
                }
                ex00 ex00Var = new ex00(new xx00(str, str3, numValueOf, arrayList, arrayList2, str2));
                ((duy) g4yVar).getClass();
                jElapsedRealtime = SystemClock.elapsedRealtime();
                f4k f4kVar = new f4k((Object) this, (Object) ex00Var, continuation, (byte) 23);
                yx00Var.h = jElapsedRealtime;
                yx00Var.k = 1;
                objB = this.b.b(f4kVar, yx00Var);
                if (objB != obj3) {
                    break;
                }
                return obj3;
            }
            int i6 = cy00.a[((yw00) it.next()).ordinal()];
            if (i6 == 1) {
                str5 = "easy";
            } else if (i6 == 2) {
                str5 = "moderate";
            } else {
                if (i6 != 3) {
                    k530.a();
                    return null;
                }
                str5 = "hard";
            }
            arrayList.add(str5);
        }
        Throwable thB = gct.b(objB);
        if (thB == null) {
            String str10 = ((hx00) objB).a;
            if (str10 != null) {
                yx00Var.h = jElapsedRealtime;
                yx00Var.k = 2;
                objD = d(jElapsedRealtime, yx00Var, str10);
                if (objD != obj3) {
                    j = jElapsedRealtime;
                    obj2 = (qz00) objD;
                    jElapsedRealtime = j;
                    if (obj2 == null) {
                        tfj.k(ofyVar.a(), "TripPlannerRepository", "Trip planner create returned no task id", null, b(0, jElapsedRealtime, null), null, 20);
                        obj2 = gz00.a;
                    }
                }
                return obj3;
            }
            tfj.k(ofyVar.a(), "TripPlannerRepository", "Trip planner create returned no task id", null, b(0, jElapsedRealtime, null), null, 20);
            obj2 = gz00.a;
        } else {
            bqj bqjVarB = b(0, jElapsedRealtime, null);
            if ((thB instanceof ExecuteNetworkCall$ResponseFailureException) && ((ExecuteNetworkCall$ResponseFailureException) thB).b == 429) {
                tfj.h(ofyVar.a(), "TripPlannerRepository", "Trip planner generation was rate limited", null, bqjVarB, null, 20);
                obj = iz00.a;
            } else {
                tfj.k(ofyVar.a(), "TripPlannerRepository", "Trip planner generation request failed", thB, bqjVarB, null, 16);
                obj = hz00.a;
            }
            obj2 = obj;
        }
        ((duy) g4yVar).getClass();
        jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (obj2 instanceof pz00) {
            return obj2;
        }
        pz00 pz00Var2 = (pz00) obj2;
        Long lValueOf2 = Long.valueOf(jElapsedRealtime2);
        String str11 = pz00Var2.a;
        String str12 = pz00Var2.b;
        String str13 = pz00Var2.c;
        String str14 = pz00Var2.d;
        List list7 = pz00Var2.e;
        List list8 = pz00Var2.f;
        str11.getClass();
        list8.getClass();
        return new pz00(str11, str12, str13, str14, list7, list8, lValueOf2);
    }

    public final bqj b(int i, long j, String str) {
        bqj bqjVar = new bqj();
        ((duy) this.e).getClass();
        bqjVar.put("elapsedMs", Long.valueOf(SystemClock.elapsedRealtime() - j));
        bqjVar.put("pollAttempts", Integer.valueOf(i));
        if (str != null) {
            bqjVar.put("taskId", str);
        }
        return bqjVar.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(yk6 yk6Var) {
        zx00 zx00Var;
        Object objB;
        Object fctVar;
        if (yk6Var instanceof zx00) {
            zx00Var = (zx00) yk6Var;
            int i = zx00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                zx00Var.j = i - Level.ALL_INT;
            } else {
                zx00Var = new zx00(this, yk6Var);
            }
        } else {
            zx00Var = new zx00(this, yk6Var);
        }
        Object obj = zx00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zx00Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            hp2 hp2Var = new hp2((Object) this, continuation, (byte) 21);
            zx00Var.j = 1;
            objB = this.b.b(hp2Var, zx00Var);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (objB instanceof fct) {
            return objB;
        }
        tx00 tx00Var = (tx00) objB;
        tx00Var.getClass();
        List<sx00> list = tx00Var.a;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (sx00 sx00Var : list) {
            String str = sx00Var.a;
            String str2 = sx00Var.b;
            String str3 = sx00Var.c;
            try {
                ect ectVar2 = gct.c;
                fctVar = Instant.parse(str3);
            } catch (Throwable th) {
                ect ectVar3 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            arrayList.add(new cu00(str, str2, (Instant) fctVar));
        }
        int i3 = 0;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((cu00) it.next()).c == null && (i3 = i3 + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        if (i3 > 0) {
            tfj.h(this.d.a.a(), "TripAssistantHistoryItemMapper", "Trip planner history contained timestamps that could not be parsed", null, sjk.e(new Pair("unparseableCount", Integer.valueOf(i3)), new Pair("itemCount", Integer.valueOf(arrayList.size()))), null, 20);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object d(long j, yk6 yk6Var, String str) {
        ay00 ay00Var;
        long j2;
        cls clsVar;
        String str2;
        if (yk6Var instanceof ay00) {
            ay00Var = (ay00) yk6Var;
            int i = ay00Var.m;
            if ((i & Level.ALL_INT) != 0) {
                ay00Var.m = i - Level.ALL_INT;
            } else {
                ay00Var = new ay00(this, yk6Var);
            }
        } else {
            ay00Var = new ay00(this, yk6Var);
        }
        ay00 ay00Var2 = ay00Var;
        Object objA0 = ay00Var2.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ay00Var2.m;
        if (i2 == 0) {
            hzg.W(objA0);
            cls clsVar2 = new cls();
            q1 q1Var = new q1((byte) 20, j, clsVar2, this, str, null);
            ay00Var2.h = str;
            ay00Var2.i = clsVar2;
            ay00Var2.j = j;
            ay00Var2.m = 1;
            objA0 = isi.a0(h, q1Var, ay00Var2);
            if (objA0 == vo6Var) {
                return vo6Var;
            }
            j2 = j;
            clsVar = clsVar2;
            str2 = str;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = ay00Var2.j;
            clsVar = ay00Var2.i;
            str2 = ay00Var2.h;
            hzg.W(objA0);
        }
        qz00 qz00Var = (qz00) objA0;
        if (qz00Var == null) {
            tfj.k(this.f.a(), "TripPlannerRepository", "Trip planner generation timed out", null, b(clsVar.b, j2, str2), null, 20);
        }
        return qz00Var == null ? lz00.a : qz00Var;
    }
}
