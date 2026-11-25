package defpackage;

import com.qazaqtour.model.MapIdentifier;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fu8 implements ku8, uin, ifw {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fu8(jpi jpiVar, long j, r020.b bVar, MapIdentifier mapIdentifier) {
        this.b = (byte) 3;
        this.c = jpiVar;
        this.d = j;
        this.f = bVar;
        this.e = mapIdentifier;
    }

    @Override // defpackage.ku8
    public ScheduledFuture a(ox50 ox50Var) {
        byte b = this.b;
        byte b2 = 1;
        Object obj = this.e;
        long j = this.d;
        Object obj2 = this.f;
        ju8 ju8Var = (ju8) this.c;
        switch (b) {
            case 0:
                return ju8Var.c.schedule(new iu8(ju8Var, (Runnable) obj2, ox50Var, b2), j, (TimeUnit) obj);
            default:
                return ju8Var.c.schedule(new x63(ju8Var, (Callable) obj2, ox50Var, b2), j, (TimeUnit) obj);
        }
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        jpi jpiVar = (jpi) this.c;
        r020.b bVar = (r020.b) this.f;
        MapIdentifier mapIdentifier = (MapIdentifier) this.e;
        u020 u020VarU = jpiVar.s.d.U();
        Long mapRemoteId = mapIdentifier.getMapRemoteId();
        Long mapLocalId = mapIdentifier.getMapLocalId();
        a120 a120Var = (a120) u020VarU;
        a120Var.getClass();
        bVar.getClass();
        qewVar.b(yg8.t((r020) khg.x0(a120Var.a, true, false, new rg3(this.d, (Serializable) bVar, (Serializable) mapRemoteId, (Serializable) mapLocalId, (byte) 8))));
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        ihn ihnVar2;
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.f;
        Object obj3 = this.c;
        switch (b) {
            case 2:
                lvw lvwVar = (lvw) obj2;
                rg3 rg3Var = new rg3(obj3, (Object) ihnVar, obj, this.d, (byte) 4);
                xni xniVar = yni.b;
                ofy ofyVar = lvwVar.a;
                eaz eazVar = lvwVar.b;
                ruw ruwVar = new ruw("syncListsServerToDevice", lvwVar.c);
                lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
                phd.r("syncListsServerToDevice", ofyVar.o(), eazVar, ruwVar);
                try {
                    rg3Var.invoke(lvwVar2);
                    phd.k("syncListsServerToDevice", ofyVar.o(), eazVar, ruwVar);
                    return;
                } catch (Throwable th) {
                    phd.k("syncListsServerToDevice", ofyVar.o(), eazVar, lvwVar2.c);
                    throw th;
                }
            default:
                h220 h220Var = (h220) obj3;
                jpi jpiVar = (jpi) obj2;
                List list = (List) obj;
                List list2 = h220Var.b;
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list2) {
                    r020 r020Var = (r020) obj4;
                    List list3 = list;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it = list3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                long jLongValue = ((Number) it.next()).longValue();
                                Long itemRemoteId = r020Var.getItemRemoteId();
                                if (itemRemoteId != null && jLongValue == itemRemoteId.longValue()) {
                                }
                                break;
                            }
                        }
                    }
                    arrayList.add(obj4);
                }
                v78 v78Var = jpiVar.s;
                a120 a120Var = (a120) v78Var.d.U();
                bvt bvtVar = a120Var.a;
                x020 x020Var = new x020(a120Var, arrayList, (byte) 0);
                byte b2 = 1;
                ((Number) khg.x0(bvtVar, false, true, x020Var)).intValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj5 : list) {
                    if (h220Var.a(new eji(r020.b.Trail, Long.valueOf(((Number) obj5).longValue()), null)) == null) {
                        arrayList2.add(obj5);
                    }
                }
                long jLongValue2 = ((Number) khg.x0(((a120) v78Var.d.U()).a, true, false, new ny10(h220Var.a.getLocalId(), (byte) 7))).longValue() + 1;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                int i = 0;
                for (Object obj6 : arrayList2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    arrayList3.add(new r020(0L, null, h220Var.a.getLocalId(), r020.b.Trail, Long.valueOf(((Number) obj6).longValue()), null, jLongValue2 + ((long) i), false, false, null, null, 1920, null));
                    i = i2;
                }
                a120 a120Var2 = (a120) v78Var.d.U();
                a120Var2.getClass();
                khg.x0(a120Var2.a, false, true, new x020(a120Var2, arrayList3, b2));
                qin qinVar = new qin(new qin(jpiVar.g0(h220Var.a.getRemoteId(), this.d, false), new qni(new loi(jpiVar, b2), (byte) 20), (byte) 0), new qni(new y5i((byte) 18), (byte) 21), (byte) 1);
                h220 h220Var2 = h220.e;
                h220 h220Var3 = (h220) qinVar.e(h220Var2);
                if (h220Var3 != h220Var2) {
                    ihnVar2 = ihnVar;
                    ihnVar2.c(h220Var3);
                } else {
                    ihnVar2 = ihnVar;
                }
                ihnVar2.a();
                return;
        }
    }

    public /* synthetic */ fu8(ju8 ju8Var, Object obj, long j, TimeUnit timeUnit, byte b) {
        this.b = b;
        this.c = ju8Var;
        this.f = obj;
        this.d = j;
        this.e = timeUnit;
    }

    public /* synthetic */ fu8(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.b = b;
        this.c = obj;
        this.f = obj2;
        this.e = obj3;
        this.d = j;
    }
}
