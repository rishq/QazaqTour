package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import com.alltrails.infra.map.data.offline.DatabaseOfflineTileCache;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b22 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ long i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b22(Object obj, long j, Serializable serializable, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.i = j;
        this.k = serializable;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                b22 b22Var = new b22((vhi) obj2, this.i, continuation, (byte) 0);
                b22Var.j = obj;
                return b22Var;
            case 1:
                return new b22(this.j, this.i, (Serializable) obj2, continuation, (byte) 1);
            case 2:
                return new b22(this.j, obj2, this.i, continuation, (byte) 2);
            case 3:
                return new b22(this.j, obj2, this.i, continuation, (byte) 3);
            case 4:
                b22 b22Var2 = new b22((ijc) obj2, this.i, continuation, (byte) 4);
                b22Var2.j = obj;
                return b22Var2;
            case 5:
                return new b22(this.j, this.i, (Serializable) obj2, continuation, (byte) 5);
            case 6:
                b22 b22Var3 = new b22((String) obj2, this.i, continuation, (byte) 6);
                b22Var3.j = obj;
                return b22Var3;
            case 7:
                b22 b22Var4 = new b22((zfk) obj2, this.i, continuation, (byte) 7);
                b22Var4.j = obj;
                return b22Var4;
            case 8:
                return new b22(this.j, this.i, (Serializable) obj2, continuation, (byte) 8);
            case 9:
                b22 b22Var5 = new b22((k4t) obj2, this.i, continuation, (byte) 9);
                b22Var5.j = obj;
                return b22Var5;
            case 10:
                return new b22(this.j, obj2, this.i, continuation, (byte) 10);
            case 11:
                b22 b22Var6 = new b22((lc10) obj2, this.i, continuation, (byte) 11);
                b22Var6.j = obj;
                return b22Var6;
            case 12:
                b22 b22Var7 = new b22((o120) obj2, this.i, continuation, (byte) 12);
                b22Var7.j = obj;
                return b22Var7;
            default:
                b22 b22Var8 = new b22((p320) obj2, this.i, continuation, HttpConstants.CR);
                b22Var8.j = obj;
                return b22Var8;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((b22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((b22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((b22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((b22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((b22) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((b22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((b22) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((b22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((b22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((b22) create((bw6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((b22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((b22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((b22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((b22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        Object fctVar;
        Object fctVar2;
        Instant instant;
        String str2;
        Object fctVar3;
        Object fctVar4;
        Object fctVar5;
        byte b = 3;
        ?? r6 = 0;
        ArrayList arrayList = null;
        a8h a8hVar = null;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vhi vhiVar = (vhi) this.k;
                lc8 lc8Var = (lc8) vhiVar.d;
                long j = this.i;
                a8h a8hVarB = lc8Var.b(j);
                if (a8hVarB == null || (str = a8hVarB.a.c) == null) {
                    return null;
                }
                try {
                    ect ectVar = gct.c;
                    fctVar = i010.a(((evg) ((ov9) vhiVar.l).c).L(str));
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null && (thB instanceof CancellationException)) {
                    throw thB;
                }
                Throwable thB2 = gct.b(fctVar);
                if (thB2 != null) {
                    tfj.h(((ofy) vhiVar.j).a(), "AreaRepositoryImpl", d6e.i(j, "Unable to read boundary for area "), thB2, null, null, 24);
                }
                if (fctVar instanceof fct) {
                    return null;
                }
                return fctVar;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                la5 la5Var = (la5) this.j;
                c06 c06Var = la5Var.j;
                long j2 = this.i;
                c06.b(c06Var, j2, null, 6);
                la5Var.i.b(new xh6((String) this.k, ar0.Comment, String.valueOf(j2), cr0.Feed));
                dl20 dl20Var = la5Var.d;
                dl20Var.getClass();
                ca5 ca5Var = new ca5(j2);
                qxa qxaVar = dl20Var.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(ca5Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) ca5Var, (Continuation) r6, (byte) 29), 3);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List list = (List) this.j;
                long j3 = this.i;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new ja8(j3, ((Number) it.next()).longValue()));
                }
                dc8 dc8Var = (dc8) ((anc) this.k).c;
                dc8Var.getClass();
                khg.x0(dc8Var.a, false, true, new rb8(dc8Var, arrayList2, (byte) 8));
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ArrayList arrayList3 = (ArrayList) this.j;
                long j4 = this.i;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(new pa8(j4, ((Number) it2.next()).longValue()));
                }
                dc8 dc8Var2 = ((hqe) this.k).a;
                dc8Var2.getClass();
                khg.x0(dc8Var2.a, false, true, new rb8(dc8Var2, arrayList4, (byte) 7));
                return Unit.a;
            case 4:
                ghl ghlVar = (ghl) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d0r d0rVar = new d0r(d6e.i(this.i, "list_completion_sheet_shown_"));
                Boolean bool = Boolean.TRUE;
                ghlVar.getClass();
                ghlVar.f(d0rVar, bool);
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                v78 v78Var = ((jpi) this.j).s;
                fy10 fy10VarA = v78Var.m.a(this.i);
                if (fy10VarA == null) {
                    return Unit.a;
                }
                fy10VarA.setPrivacyLevel((a) this.k);
                fy10VarA.setMarkedForSync(true);
                v78Var.m.e(fy10VarA);
                return Unit.a;
            case 6:
                ghl ghlVar2 = (ghl) this.j;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d0r d0rVar2 = pui.c;
                d0r d0rVarX = eo1.x((String) this.k);
                Long l = new Long(this.i);
                ghlVar2.getClass();
                ghlVar2.f(d0rVarX, l);
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zfk zfkVar = (zfk) this.k;
                long j5 = this.i;
                try {
                    ect ectVar3 = gct.c;
                    fctVar2 = (b40) zfkVar.a.f0(j5).d();
                    break;
                } catch (Throwable th2) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th2);
                }
                return gct.b(fctVar2) == null ? new zjk((b40) fctVar2) : yjk.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object obj2 = DatabaseOfflineTileCache.l;
                x32 x32Var = new x32(this.j, this.i, this.k, (byte) 12);
                synchronized (DatabaseOfflineTileCache.l) {
                    for (Object obj3 : DatabaseOfflineTileCache.m.entrySet()) {
                        obj3.getClass();
                        Map.Entry entry = (Map.Entry) obj3;
                        y.e("DbOTC", "Running action for DB at path " + entry.getKey());
                        Object value = entry.getValue();
                        value.getClass();
                        x32Var.invoke(value);
                    }
                }
                return Unit.a;
            case 9:
                bw6 bw6Var = (bw6) this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                long j6 = this.i;
                bw6Var.getClass();
                so5 so5Var = to5.Companion;
                String str3 = bw6Var.d;
                so5Var.getClass();
                to5 to5VarA = so5.a(str3);
                if (to5VarA == null) {
                    return null;
                }
                String attributeUid = to5VarA.getAttributeUid();
                double d = bw6Var.b;
                double d2 = bw6Var.c;
                String str4 = bw6Var.e;
                if (str4 != null) {
                    try {
                        instant = (Instant) DateTimeFormatter.ISO_DATE_TIME.parse(str4, new vty((byte) 2));
                    } catch (DateTimeParseException e) {
                        y.b("TimeUtil", "Error parsing date/time ".concat(str4), e);
                        instant = null;
                    }
                    break;
                } else {
                    instant = null;
                }
                return new tpa(attributeUid, d, d2, (Long) (instant != null ? Long.valueOf(instant.toEpochMilli()) : 0), (Long) null, spa.UserGroundReport, Long.valueOf(bw6Var.a), Long.valueOf(j6), bw6Var.f, bw6Var.g, (Long) null, (rpa) null, 6177);
            case 10:
                ov9 ov9Var = (ov9) this.k;
                lc8 lc8Var2 = (lc8) ov9Var.b;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e12 e12Var = (e12) this.j;
                d12 d12Var = d12.a;
                if (e12Var.equals(d12Var)) {
                    tfj.h(((ofy) ov9Var.f).a(), "RepositoryAreaDownload", "Started updated incorrectly - use updatePersistedAreaDownloadRequestStarted", null, null, null, 28);
                }
                a8h a8hVarB2 = lc8Var2.b(this.i);
                if (a8hVarB2 != null) {
                    fc8 fc8Var = a8hVarB2.a;
                    String strA = e12Var.a();
                    if (e12Var.equals(z02.a) || e12Var.equals(a12.a)) {
                        str2 = "";
                    } else {
                        if (!(e12Var instanceof b12) && !e12Var.equals(c12.a) && !e12Var.equals(d12Var)) {
                            k530.a();
                            return null;
                        }
                        str2 = fc8Var.e;
                    }
                    a8hVar = new a8h(fc8.a(fc8Var, null, str2, strA, 0, 431), a8hVarB2.b);
                }
                if (a8hVar != null) {
                    lc8Var2.c(a8hVar.a);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lc10 lc10Var = (lc10) this.k;
                ofy ofyVar = lc10Var.b;
                long j7 = this.i;
                try {
                    ect ectVar5 = gct.c;
                    fctVar3 = new Integer(((Number) khg.x0(lc10Var.a.a, false, true, new jc8(j7, (byte) 11))).intValue());
                    break;
                } catch (Throwable th3) {
                    ect ectVar6 = gct.c;
                    fctVar3 = new fct(th3);
                }
                Throwable thB3 = gct.b(fctVar3);
                if (thB3 != null && (thB3 instanceof CancellationException)) {
                    throw thB3;
                }
                if (!(fctVar3 instanceof fct)) {
                    int iIntValue = ((Number) fctVar3).intValue();
                    tfj.i(ofyVar.a(), "UnlinkSyncedMapConditionReportsUseCase", "Unlinked " + iIntValue + " condition reports from map " + j7, null, 12);
                }
                Throwable thB4 = gct.b(fctVar3);
                if (thB4 != null) {
                    tfj.k(ofyVar.a(), "UnlinkSyncedMapConditionReportsUseCase", "Failed to unlink condition reports from map", thB4, null, null, 24);
                }
                return new gct(fctVar3);
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                o120 o120Var = (o120) this.k;
                long j8 = this.i;
                try {
                    ect ectVar7 = gct.c;
                    fctVar4 = ((a120) o120Var.a).c(j8);
                    break;
                } catch (Throwable th4) {
                    ect ectVar8 = gct.c;
                    fctVar4 = new fct(th4);
                }
                Throwable thB5 = gct.b(fctVar4);
                if (thB5 != null && (thB5 instanceof CancellationException)) {
                    throw thB5;
                }
                Throwable thB6 = gct.b(fctVar4);
                if (thB6 == null) {
                    List list2 = (List) fctVar4;
                    arrayList = new ArrayList(jz4.q(10, list2));
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((r020) it3.next()).toDomainDefault());
                    }
                } else {
                    tfj.h(o120Var.b.a(), "UserListItemRepository", d6e.B("Could not get list item with list local ID: ", j220.c(j8), ServerSentEventKt.SPACE), thB6, null, null, 24);
                }
                return arrayList == null ? y9a.b : arrayList;
            default:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                p320 p320Var = (p320) this.k;
                long j9 = this.i;
                try {
                    ect ectVar9 = gct.c;
                    khg.x0(p320Var.d.a, false, true, new ny10(j9, b));
                    fctVar5 = Unit.a;
                    break;
                } catch (Throwable th5) {
                    ect ectVar10 = gct.c;
                    fctVar5 = new fct(th5);
                }
                return new gct(fctVar5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b22(Object obj, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.i = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b22(Object obj, Object obj2, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.i = j;
    }
}
