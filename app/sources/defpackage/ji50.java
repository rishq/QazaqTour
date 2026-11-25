package defpackage;

import android.os.RemoteException;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ji50 implements pg50 {
    public final /* synthetic */ byte a;
    public final o950 b;
    public final Object c;

    public ji50(o950 o950Var) {
        this.a = (byte) 0;
        this.c = new HashMap();
        this.b = o950Var;
    }

    @Override // defpackage.pg50
    public final qg50 a(String str, JSONObject jSONObject) {
        qg50 qg50Var;
        ck40 ck40VarA;
        switch (this.a) {
            case 0:
                synchronized (this) {
                    try {
                        qg50Var = (qg50) ((HashMap) this.c).get(str);
                        if (qg50Var == null) {
                            qg50Var = new qg50(this.b.b(str, jSONObject), new kh50(), str);
                            ((HashMap) this.c).put(str, qg50Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return qg50Var;
            default:
                if (((Boolean) qb40.d.c.a(xa40.D1)).booleanValue()) {
                    try {
                        ck40VarA = this.b.a(str);
                    } catch (RemoteException e) {
                        zvz.U("Coundn't create RTB adapter: ", e);
                    }
                    break;
                } else {
                    ConcurrentHashMap concurrentHashMap = ((aj50) this.c).a;
                    ck40VarA = concurrentHashMap.containsKey(str) ? (ck40) concurrentHashMap.get(str) : null;
                }
                if (ck40VarA == null) {
                    return null;
                }
                return new qg50(ck40VarA, new jh50(), str);
        }
    }

    public ji50(aj50 aj50Var, o950 o950Var) {
        this.a = (byte) 1;
        this.c = aj50Var;
        this.b = o950Var;
    }
}
