package defpackage;

import com.qazaqtour.model.rpc.response.SyncStatusResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l63 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SyncStatusResponse c;
    public final /* synthetic */ xh d;

    public /* synthetic */ l63(SyncStatusResponse syncStatusResponse, xh xhVar, byte b) {
        this.b = b;
        this.c = syncStatusResponse;
        this.d = xhVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<Long> newIds;
        List<Long> updatedIds;
        List<Long> newIds2;
        List<Long> updatedIds2;
        byte b = this.b;
        final byte b2 = 1;
        final xh xhVar = this.d;
        SyncStatusResponse syncStatusResponse = this.c;
        Object[] objArr = 0;
        lvw lvwVar = (lvw) obj;
        switch (b) {
            case 0:
                lvwVar.getClass();
                List<Long> deletedIds = syncStatusResponse != null ? syncStatusResponse.getDeletedIds() : null;
                int size = deletedIds != null ? deletedIds.size() : 0;
                tnv.O0.getClass();
                lvwVar.g(Integer.valueOf(size), "user_photos_deleted");
                return (Boolean) new qin(new vf3(new tg5(xhVar, deletedIds, (byte) 9), (byte) 2), new pe(new m63(xhVar, lvwVar, (byte) 1), (byte) 23), (byte) 2).e(Boolean.FALSE);
            default:
                lvwVar.getClass();
                ArrayList arrayList = new ArrayList();
                if (syncStatusResponse != null && (updatedIds2 = syncStatusResponse.getUpdatedIds()) != null) {
                    arrayList.addAll(updatedIds2);
                }
                if (syncStatusResponse != null && (newIds2 = syncStatusResponse.getNewIds()) != null) {
                    arrayList.addAll(newIds2);
                }
                tnv.O0.getClass();
                lvwVar.g(Integer.valueOf((syncStatusResponse == null || (updatedIds = syncStatusResponse.getUpdatedIds()) == null) ? 0 : updatedIds.size()), "user_photos_updated");
                lvwVar.g(Integer.valueOf((syncStatusResponse == null || (newIds = syncStatusResponse.getNewIds()) == null) ? 0 : newIds.size()), "user_photos_new");
                tfj.i(((lvw) xhVar.g).d, ke00.a, d6e.h(arrayList.size(), "performRetrieve called for ", " items total"), null, 12);
                ugn ugnVarH = qgn.t(arrayList).h(50, 50);
                final Object[] objArr2 = objArr == true ? 1 : 0;
                return (Boolean) new qin(new qin(new qin(ugnVarH.s(new x3e() { // from class: ie00
                    @Override // defpackage.x3e
                    public final Object apply(Object obj2) {
                        byte b3 = objArr2;
                        xh xhVar2 = xhVar;
                        switch (b3) {
                            case 0:
                                List list = (List) obj2;
                                ke00.e((lvw) xhVar2.g, list.size());
                                return ((je00) xhVar2.h).n.b(list);
                            default:
                                Throwable th = (Throwable) obj2;
                                ke00.d((lvw) xhVar2.g, th);
                                ((je00) xhVar2.h).C(th);
                                return Boolean.FALSE;
                        }
                    }
                }, Integer.MAX_VALUE), new qfu((byte) 22), (byte) 0), new x3e() { // from class: ie00
                    @Override // defpackage.x3e
                    public final Object apply(Object obj2) {
                        byte b3 = b2;
                        xh xhVar2 = xhVar;
                        switch (b3) {
                            case 0:
                                List list = (List) obj2;
                                ke00.e((lvw) xhVar2.g, list.size());
                                return ((je00) xhVar2.h).n.b(list);
                            default:
                                Throwable th = (Throwable) obj2;
                                ke00.d((lvw) xhVar2.g, th);
                                ((je00) xhVar2.h).C(th);
                                return Boolean.FALSE;
                        }
                    }
                }, (byte) 2), new pe(new m63(xhVar, lvwVar, (byte) 0), (byte) 22), (byte) 2).e(Boolean.FALSE);
        }
    }
}
