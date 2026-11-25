package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ead extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Map i;
    public /* synthetic */ List j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ead(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        switch (this.h) {
            case 0:
                ead eadVar = new ead(i, (Continuation) obj3, (byte) 0);
                eadVar.j = (List) obj;
                eadVar.i = (Map) obj2;
                return eadVar.invokeSuspend(Unit.a);
            default:
                ead eadVar2 = new ead(i, (Continuation) obj3, (byte) 1);
                eadVar2.i = (Map) obj;
                eadVar2.j = (List) obj2;
                return eadVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        switch (this.h) {
            case 0:
                List<mko> list = this.j;
                Map map = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                list.getClass();
                map.getClass();
                ArrayList arrayList = new ArrayList();
                for (mko mkoVar : list) {
                    bho bhoVar = (bho) map.get(new iho(mkoVar.a));
                    w1t w1tVar = null;
                    if (bhoVar != null) {
                        sjo sjoVar = bhoVar.h;
                        pjo pjoVar = sjoVar instanceof pjo ? (pjo) sjoVar : null;
                        if (pjoVar != null) {
                            xio xioVarA = pjoVar.a();
                            String str = mkoVar.a;
                            double d = mkoVar.b;
                            djo ajoVar = mkoVar.c;
                            xioVarA.getClass();
                            ajoVar.getClass();
                            vio vioVar = vio.a;
                            boolean zEquals = xioVarA.equals(vioVar);
                            uio uioVar = uio.a;
                            sio sioVar = sio.a;
                            wio wioVar = wio.a;
                            if (zEquals) {
                                z = ajoVar instanceof bjo;
                            } else if (xioVarA instanceof tio) {
                                z = ajoVar instanceof zio;
                            } else if (xioVarA.equals(wioVar)) {
                                z = ajoVar instanceof cjo;
                            } else {
                                if (!xioVarA.equals(sioVar)) {
                                    if (xioVarA.equals(uioVar)) {
                                        z = ajoVar instanceof ajo;
                                    } else {
                                        k530.a();
                                    }
                                    return null;
                                }
                                z = ajoVar instanceof yio;
                            }
                            if (!z) {
                                ajoVar = null;
                            }
                            if (ajoVar == null) {
                                if (xioVarA.equals(vioVar)) {
                                    ajoVar = bjo.a;
                                } else if (xioVarA instanceof tio) {
                                    ajoVar = new zio(null);
                                } else if (xioVarA.equals(wioVar)) {
                                    ajoVar = new cjo(jaa.b);
                                } else if (xioVarA.equals(sioVar)) {
                                    ajoVar = new yio(null);
                                } else {
                                    if (!xioVarA.equals(uioVar)) {
                                        k530.a();
                                        return null;
                                    }
                                    ajoVar = new ajo(new cmf());
                                }
                            }
                            w1tVar = new w1t(str, bhoVar, pjoVar, d, ajoVar);
                        }
                    }
                    if (w1tVar != null) {
                        arrayList.add(w1tVar);
                    }
                }
                return arrayList;
            default:
                Map map2 = this.i;
                List list2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map2.size()));
                for (Map.Entry entry : map2.entrySet()) {
                    linkedHashMap.put(entry.getKey(), lr10.a((lr10) entry.getValue(), list2.contains(new Long(((Number) entry.getKey()).longValue()))));
                }
                return linkedHashMap;
        }
    }
}
