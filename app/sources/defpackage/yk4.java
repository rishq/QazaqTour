package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.time.DayOfWeek;
import java.time.Month;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yk4 implements hi00 {
    public final /* synthetic */ byte a;
    public final Object b;

    public yk4(dc8 dc8Var, dc8 dc8Var2, byte b) {
        this.a = b;
        dc8Var.getClass();
        dc8Var2.getClass();
        switch (b) {
            case 1:
                this.b = dc8Var2;
                break;
            case 2:
                this.b = dc8Var2;
                break;
            default:
                this.b = dc8Var2;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    @Override // defpackage.hi00
    public final Object b(long j, Continuation continuation) {
        htq htqVar;
        byte b = this.a;
        Object obj = this.b;
        vl00 vl00Var = null;
        listSplit$default = null;
        List listSplit$default = null;
        switch (b) {
            case 0:
                List<ua8> list = (List) khg.x0(((dc8) obj).a, true, false, new ub8(j, (byte) 7));
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                for (ua8 ua8Var : list) {
                    long j2 = ua8Var.b;
                    String str = ua8Var.c;
                    str.getClass();
                    Long l = ua8Var.d;
                    arrayList.add(new wk4(j2, str, l != null ? new r30(l.longValue()) : null));
                }
                return new xk4(arrayList);
            case 1:
                List<xa8> list2 = (List) khg.x0(((dc8) obj).a, true, false, new ub8(j, (byte) 19));
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                for (xa8 xa8Var : list2) {
                    long j3 = xa8Var.b;
                    String str2 = xa8Var.d;
                    str2.getClass();
                    String str3 = xa8Var.c;
                    str3.getClass();
                    arrayList2.add(new z3p(j3, str2, str3));
                }
                return new a4p(arrayList2);
            case 2:
                dc8 dc8Var = (dc8) obj;
                j8h j8hVar = (j8h) khg.x0(dc8Var.a, true, true, new nb8(j, dc8Var, (byte) 2));
                if (j8hVar != null) {
                    List list3 = j8hVar.c;
                    cb8 cb8Var = j8hVar.a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj2 : list3) {
                        Integer numValueOf = Integer.valueOf(((eb8) obj2).b);
                        Object arrayList3 = linkedHashMap.get(numValueOf);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            linkedHashMap.put(numValueOf, arrayList3);
                        }
                        ((List) arrayList3).add(obj2);
                    }
                    TreeMap treeMap = new TreeMap(linkedHashMap);
                    ArrayList arrayList4 = new ArrayList(treeMap.size());
                    for (Map.Entry entry : treeMap.entrySet()) {
                        Integer num = (Integer) entry.getKey();
                        List list4 = (List) entry.getValue();
                        num.getClass();
                        DayOfWeek dayOfWeekOf = DayOfWeek.of(num.intValue());
                        dayOfWeekOf.getClass();
                        list4.getClass();
                        List<eb8> listB0 = CollectionsKt.B0(list4, new lsw(HttpConstants.CR));
                        ArrayList arrayList5 = new ArrayList(jz4.q(10, listB0));
                        for (eb8 eb8Var : listB0) {
                            arrayList5.add(new rl00(eb8Var.d, eb8Var.c, eb8Var.e));
                        }
                        arrayList4.add(new ql00(dayOfWeekOf, arrayList5));
                    }
                    List<fb8> listB1 = CollectionsKt.B0(j8hVar.d, new lsw((byte) 12));
                    ArrayList arrayList6 = new ArrayList(jz4.q(10, listB1));
                    for (fb8 fb8Var : listB1) {
                        Month monthOf = Month.of(fb8Var.b);
                        monthOf.getClass();
                        arrayList6.add(new sl00(monthOf, fb8Var.c, fb8Var.d));
                    }
                    db8 db8Var = (db8) CollectionsKt.firstOrNull(j8hVar.b);
                    String str4 = db8Var != null ? db8Var.b : null;
                    if (str4 != null) {
                        if (StringsKt.T(str4)) {
                            str4 = null;
                        }
                        if (str4 != null) {
                            listSplit$default = StringsKt__StringsKt.split$default(str4, new String[]{"\u0001"}, false, 0, 6, null);
                        }
                    }
                    if (listSplit$default == null) {
                        listSplit$default = y9a.b;
                    }
                    vl00Var = new vl00(listSplit$default, new pl00(cb8Var.b, new ul00(cb8Var.c, cb8Var.d), arrayList4), new tl00(cb8Var.e, new ul00(cb8Var.f, cb8Var.g), arrayList6), cb8Var.h);
                }
                return new zl00(vl00Var);
            default:
                if (continuation instanceof htq) {
                    htqVar = (htq) continuation;
                    int i = htqVar.j;
                    if ((i & Level.ALL_INT) != 0) {
                        htqVar.j = i - Level.ALL_INT;
                    } else {
                        htqVar = new htq(this, (yk6) continuation);
                    }
                } else {
                    htqVar = new htq(this, (yk6) continuation);
                }
                Object objK0 = htqVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = htqVar.j;
                Continuation continuation2 = null;
                if (i2 == 0) {
                    hzg.W(objK0);
                    htqVar.j = 1;
                    hmq hmqVar = (hmq) ((wpq) obj);
                    objK0 = ln1.K0(hmqVar.k, new q1(hmqVar, j, continuation2, (byte) 11), htqVar);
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
                tpq tpqVar = (tpq) objK0;
                if (tpqVar != null) {
                    if (tpqVar instanceof rpq) {
                        rpq rpqVar = (rpq) tpqVar;
                        return new gtq(rpqVar.a, rpqVar.b);
                    }
                    if (tpqVar instanceof spq) {
                        return new gtq(y9a.b, null);
                    }
                }
                k530.a();
                return null;
        }
    }

    public yk4(wpq wpqVar, dc8 dc8Var) {
        this.a = (byte) 3;
        wpqVar.getClass();
        dc8Var.getClass();
        this.b = wpqVar;
    }
}
