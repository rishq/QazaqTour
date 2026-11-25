package defpackage;

import android.net.ConnectivityManager;
import com.alltrails.infra.map.data.offline.usecase.NoConnectionException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n6s implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ q6s c;

    public /* synthetic */ n6s(q6s q6sVar, byte b) {
        this.b = b;
        this.c = q6sVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 2;
        q6s q6sVar = this.c;
        byte b3 = 1;
        switch (b) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                Set setEntrySet = map.entrySet();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : setEntrySet) {
                    if (((Number) ((Map.Entry) obj2).getValue()).intValue() == 0) {
                        arrayList.add(obj2);
                    } else {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (true) {
                    Object obj3 = null;
                    if (!it.hasNext()) {
                        y.a("ReconcilePendingOfflineMapDownloads", "downloadsToMarkAsError: " + arrayList3);
                        y.a("ReconcilePendingOfflineMapDownloads", "reconcilableDownloads: " + arrayList2);
                        return new bfw(new xe5(new xe5(((qty) ((ya30) q6sVar.b)).h(arrayList3), new w8c(b2), obj3, (byte) 0), new bwm((byte) 17), obj3, b3), new wco(new yyq(arrayList2, q6sVar, (byte) 10), (byte) 20), b3);
                    }
                    Object key = ((Map.Entry) it.next()).getKey();
                    s0k s0kVar = (s0k) (((s0k) key).f() != 3 ? key : null);
                    if (s0kVar != null) {
                        arrayList3.add(s0kVar);
                    }
                }
                break;
            case 1:
                List list = (List) obj;
                list.getClass();
                return new bfw(((k930) q6sVar.f).q(list), new wco(new w94(list, (byte) 9), (byte) 19), b3);
            default:
                Pair pair = (Pair) obj;
                pair.getClass();
                Map map2 = (Map) pair.b;
                List list2 = (List) pair.c;
                ConnectivityManager connectivityManager = (ConnectivityManager) q6sVar.i;
                connectivityManager.getClass();
                if (yg8.J(connectivityManager)) {
                    return new zd5(new rew(new pq5((un8) q6sVar.d, (byte) 4), b3), new wco(new voi((Object) list2, (Object) q6sVar, (Object) map2, (byte) 26), (byte) 18), b2);
                }
                throw NoConnectionException.b;
        }
    }
}
