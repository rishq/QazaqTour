package defpackage;

import android.text.TextUtils;
import com.qazaqtour.model.rpc.Meta;
import com.qazaqtour.model.rpc.response.SyncStatusResponse;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jqt implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kqt c;
    public final /* synthetic */ lvw d;
    public final /* synthetic */ ihn e;

    public /* synthetic */ jqt(kqt kqtVar, lvw lvwVar, ihn ihnVar, long j) {
        this.b = (byte) 2;
        this.c = kqtVar;
        this.d = lvwVar;
        this.e = ihnVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ihn ihnVar = this.e;
        lvw lvwVar = this.d;
        kqt kqtVar = this.c;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                th.getClass();
                kqtVar.n(lvwVar, th);
                kqtVar.A(th);
                ihnVar.b(th);
                break;
            case 1:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                kqtVar.n(lvwVar, th2);
                kqtVar.A(th2);
                ihnVar.b(th2);
                break;
            default:
                kvw kvwVar = lvwVar.d;
                SyncStatusResponse syncStatusResponse = (SyncStatusResponse) obj;
                syncStatusResponse.getClass();
                iqt iqtVar = kqtVar.m;
                try {
                    int i = 0;
                    if (!(syncStatusResponse == SyncStatusResponse.NONE)) {
                        kqtVar.r = true;
                        HashSet hashSet = new HashSet();
                        iqtVar.a.Z();
                        if (syncStatusResponse.getDeletedIds() != null) {
                            Iterator<Long> it = syncStatusResponse.getDeletedIds().iterator();
                            int i2 = 0;
                            while (it.hasNext()) {
                                long jLongValue = it.next().longValue();
                                try {
                                    ast astVar = iqtVar.a;
                                    astVar.getClass();
                                    jq6.n0(oo3.S(h.b, new xrt(astVar, jLongValue, null)).m().y(whn.b));
                                    i2++;
                                } catch (Exception unused) {
                                    mqt.g.getClass();
                                    tfj.k(kvwVar, lqt.b, "Error processing deleted list Id " + jLongValue, null, null, null, 28);
                                }
                            }
                            i = i2;
                        }
                        List<Long> newIds = syncStatusResponse.getNewIds();
                        if (newIds != null) {
                            hashSet.addAll(newIds);
                        }
                        List<Long> updatedIds = syncStatusResponse.getUpdatedIds();
                        if (updatedIds != null) {
                            hashSet.addAll(updatedIds);
                        }
                        ArrayList arrayList = new ArrayList();
                        cn1.k0(qgn.t(hashSet).h(25, 25), new fmt(kqtVar), null, new qks(arrayList, kqtVar, lvwVar, (byte) 5), 2);
                        kqtVar.a(lvwVar, i, arrayList.size(), hashSet.size());
                        iqtVar.a.W();
                        Meta meta = syncStatusResponse.getMeta();
                        if (kqtVar.r && meta != null && !TextUtils.isEmpty(meta.getTimestamp())) {
                            ihnVar.c(Long.valueOf(hyg.e(meta.getTimestamp()).b.getTimeInMillis()));
                        }
                    }
                    ihnVar.a();
                } catch (Exception e) {
                    mqt.g.getClass();
                    tfj.k(kvwVar, lqt.b, "Error processing sync status response", e, null, null, 24);
                    ihnVar.b(e);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ jqt(kqt kqtVar, lvw lvwVar, ihn ihnVar, byte b) {
        this.b = b;
        this.c = kqtVar;
        this.d = lvwVar;
        this.e = ihnVar;
    }
}
