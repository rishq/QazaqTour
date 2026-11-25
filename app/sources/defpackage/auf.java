package defpackage;

import ch.qos.logback.classic.Level;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class auf {
    public final zca a;
    public final yza b;

    public auf(zca zcaVar, yza yzaVar) {
        zcaVar.getClass();
        yzaVar.getClass();
        this.a = zcaVar;
        this.b = yzaVar;
    }

    public static khu g(qsf qsfVar) {
        Pair pair;
        ctf ctfVar = qsfVar.b;
        if (ctfVar != null) {
            if (ctfVar instanceof btf) {
                pair = new Pair(Long.valueOf(((btf) ctfVar).a), zxa.Trail);
            } else if (ctfVar instanceof atf) {
                pair = new Pair(Long.valueOf(((atf) ctfVar).a), zxa.CustomRoute);
            }
            long jLongValue = ((Number) pair.b).longValue();
            zxa zxaVar = (zxa) pair.c;
            String str = qsfVar.a;
            String apiValue = zxaVar.getApiValue();
            String string = qsfVar.c.toString();
            string.getClass();
            String str2 = qsfVar.d.format(DateTimeFormatter.ofPattern("HH:mm"));
            str2.getClass();
            String id = qsfVar.e.getId();
            id.getClass();
            return new khu(jLongValue, str, apiValue, string, str2, id, qsfVar.f);
        }
        k530.a();
        return null;
    }

    public static ArrayList h(xwa xwaVar) {
        Iterable iterable = xwaVar.a;
        if (iterable == null) {
            iterable = y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            wya wyaVar = ((uwa) it.next()).a;
            euf eufVar = wyaVar != null ? new euf(wyaVar.a, wyaVar.b, wyaVar.c, wyaVar.d) : null;
            if (eufVar != null) {
                arrayList.add(eufVar);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e9 A[Catch: all -> 0x00f2, TryCatch #0 {all -> 0x00f2, blocks: (B:31:0x009f, B:37:0x00ce, B:40:0x00d4, B:45:0x00e3, B:47:0x00e9, B:52:0x00f9, B:51:0x00f4, B:44:0x00db, B:36:0x00c6, B:33:0x00c0), top: B:61:0x009f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f4 A[Catch: all -> 0x00f2, TryCatch #0 {all -> 0x00f2, blocks: (B:31:0x009f, B:37:0x00ce, B:40:0x00d4, B:45:0x00e3, B:47:0x00e9, B:52:0x00f9, B:51:0x00f4, B:44:0x00db, B:36:0x00c6, B:33:0x00c0), top: B:61:0x009f, inners: #1 }] */
    public static hrf i(rwa rwaVar) {
        Object next;
        ctf btfVar;
        Object fctVar;
        Object fctVar2;
        ZoneId zoneIdSystemDefault;
        Integer num;
        int size;
        yxa yxaVar = zxa.Companion;
        String str = rwaVar.d;
        long j = rwaVar.c;
        yxaVar.getClass();
        str.getClass();
        Iterator<E> it = zxa.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((zxa) next).getApiValue(), str));
        zxa zxaVar = (zxa) next;
        int i = zxaVar == null ? -1 : ptf.a[zxaVar.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            btfVar = new btf(j);
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            btfVar = new atf(j);
        }
        ctf ctfVar = btfVar;
        Iterable iterable = rwaVar.j;
        if (iterable == null) {
            iterable = y9a.b;
        }
        Iterable<wya> iterable2 = iterable;
        ArrayList arrayList = new ArrayList(jz4.q(10, iterable2));
        for (wya wyaVar : iterable2) {
            arrayList.add(new euf(wyaVar.a, wyaVar.b, wyaVar.c, wyaVar.d));
        }
        wya wyaVar2 = rwaVar.e;
        euf eufVar = new euf(wyaVar2.a, wyaVar2.b, wyaVar2.c, wyaVar2.d);
        try {
            ect ectVar = gct.c;
            String str2 = rwaVar.a;
            str2.getClass();
            String str3 = rwaVar.b;
            LocalDate localDate = LocalDate.parse(rwaVar.f);
            localDate.getClass();
            LocalTime localTime = LocalTime.parse(rwaVar.g);
            localTime.getClass();
            String str4 = rwaVar.h;
            if (str4 != null) {
                try {
                    fctVar2 = ZoneId.of(str4);
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar2 = new fct(th);
                }
                if (fctVar2 instanceof fct) {
                    fctVar2 = null;
                }
                zoneIdSystemDefault = (ZoneId) fctVar2;
                if (zoneIdSystemDefault == null) {
                    zoneIdSystemDefault = ZoneId.systemDefault();
                    zoneIdSystemDefault.getClass();
                }
                ZoneId zoneId = zoneIdSystemDefault;
                String str5 = rwaVar.i;
                num = rwaVar.k;
                if (num != null) {
                    size = num.intValue();
                } else {
                    size = arrayList.size();
                }
                fctVar = new hrf(str2, str3, ctfVar, eufVar, localDate, localTime, zoneId, str5, arrayList, size);
            } else {
                zoneIdSystemDefault = ZoneId.systemDefault();
                zoneIdSystemDefault.getClass();
                ZoneId zoneId2 = zoneIdSystemDefault;
                String str6 = rwaVar.i;
                num = rwaVar.k;
                if (num != null) {
                    size = num.intValue();
                } else {
                    size = arrayList.size();
                }
                fctVar = new hrf(str2, str3, ctfVar, eufVar, localDate, localTime, zoneId2, str6, arrayList, size);
            }
        } catch (Throwable th2) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th2);
        }
        return (hrf) (fctVar instanceof fct ? null : fctVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, yk6 yk6Var) {
        qtf qtfVar;
        if (yk6Var instanceof qtf) {
            qtfVar = (qtf) yk6Var;
            int i = qtfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                qtfVar.j = i - Level.ALL_INT;
            } else {
                qtfVar = new qtf(this, yk6Var);
            }
        } else {
            qtfVar = new qtf(this, yk6Var);
        }
        Object obj = qtfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qtfVar.j;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        byte b = 0;
        rtf rtfVar = new rtf(this, str, continuation, b);
        stf stfVar = new stf(this, continuation, b);
        qtfVar.j = 1;
        Object objA = this.b.a(rtfVar, stfVar, qtfVar);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(qsf qsfVar, yk6 yk6Var) {
        ttf ttfVar;
        if (yk6Var instanceof ttf) {
            ttfVar = (ttf) yk6Var;
            int i = ttfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ttfVar.j = i - Level.ALL_INT;
            } else {
                ttfVar = new ttf(this, yk6Var);
            }
        } else {
            ttfVar = new ttf(this, yk6Var);
        }
        Object obj = ttfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ttfVar.j;
        byte b = 1;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        g60 g60Var = new g60(this, qsfVar, continuation, (byte) 26);
        stf stfVar = new stf(this, continuation, b);
        ttfVar.j = 1;
        Object objA = this.b.a(g60Var, stfVar, ttfVar);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, yk6 yk6Var) {
        utf utfVar;
        if (yk6Var instanceof utf) {
            utfVar = (utf) yk6Var;
            int i = utfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                utfVar.j = i - Level.ALL_INT;
            } else {
                utfVar = new utf(this, yk6Var);
            }
        } else {
            utfVar = new utf(this, yk6Var);
        }
        Object obj = utfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = utfVar.j;
        Continuation continuation = null;
        byte b = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        rtf rtfVar = new rtf(this, str, continuation, b);
        utfVar.j = 1;
        Object objC = this.b.c(rtfVar, utfVar);
        return objC == vo6Var ? vo6Var : objC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, yk6 yk6Var) {
        vtf vtfVar;
        if (yk6Var instanceof vtf) {
            vtfVar = (vtf) yk6Var;
            int i = vtfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vtfVar.j = i - Level.ALL_INT;
            } else {
                vtfVar = new vtf(this, yk6Var);
            }
        } else {
            vtfVar = new vtf(this, yk6Var);
        }
        Object obj = vtfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vtfVar.j;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        byte b = 2;
        rtf rtfVar = new rtf(this, str, continuation, b);
        stf stfVar = new stf(this, continuation, b);
        vtfVar.j = 1;
        Object objA = this.b.a(rtfVar, stfVar, vtfVar);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object e(long j, String str, Integer num, yk6 yk6Var) {
        wtf wtfVar;
        if (yk6Var instanceof wtf) {
            wtfVar = (wtf) yk6Var;
            int i = wtfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                wtfVar.j = i - Level.ALL_INT;
            } else {
                wtfVar = new wtf(this, yk6Var);
            }
        } else {
            wtfVar = new wtf(this, yk6Var);
        }
        wtf wtfVar2 = wtfVar;
        Object obj = wtfVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wtfVar2.j;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        xtf xtfVar = new xtf((byte) 0, j, this, str, num, null);
        stf stfVar = new stf(this, continuation, (byte) 3);
        wtfVar2.j = 1;
        Object objA = this.b.a(xtfVar, stfVar, wtfVar2);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, yk6 yk6Var) {
        ytf ytfVar;
        if (yk6Var instanceof ytf) {
            ytfVar = (ytf) yk6Var;
            int i = ytfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ytfVar.j = i - Level.ALL_INT;
            } else {
                ytfVar = new ytf(this, yk6Var);
            }
        } else {
            ytfVar = new ytf(this, yk6Var);
        }
        Object obj = ytfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ytfVar.j;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        rtf rtfVar = new rtf(this, str, continuation, (byte) 3);
        stf stfVar = new stf(this, continuation, (byte) 4);
        ytfVar.j = 1;
        Object objA = this.b.a(rtfVar, stfVar, ytfVar);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, qsf qsfVar, yk6 yk6Var) {
        ztf ztfVar;
        if (yk6Var instanceof ztf) {
            ztfVar = (ztf) yk6Var;
            int i = ztfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ztfVar.j = i - Level.ALL_INT;
            } else {
                ztfVar = new ztf(this, yk6Var);
            }
        } else {
            ztfVar = new ztf(this, yk6Var);
        }
        Object obj = ztfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ztfVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        Continuation continuation = null;
        x11 x11Var = new x11(this, str, qsfVar, continuation, (byte) 7);
        stf stfVar = new stf(this, continuation, (byte) 5);
        ztfVar.j = 1;
        Object objA = this.b.a(x11Var, stfVar, ztfVar);
        return objA == vo6Var ? vo6Var : objA;
    }
}
