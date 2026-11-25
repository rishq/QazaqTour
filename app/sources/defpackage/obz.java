package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class obz implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pcz c;

    public /* synthetic */ obz(pcz pczVar, byte b) {
        this.b = b;
        this.c = pczVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        bf20 bf20Var;
        b40 map;
        bf20 bf20Var2;
        b40 map2;
        byte b = this.b;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        pcz pczVar = this.c;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                pczVar.E(b9m.WatchApp);
                break;
            case 1:
                abz abzVar = pczVar.R;
                to6 to6Var = pczVar.k;
                if (abzVar != null) {
                    ln1.f0(to6Var, null, null, new sey((Object) pczVar, (Object) abzVar, (Continuation) (objArr2 == true ? 1 : 0), (byte) 10), 3);
                }
                List<tbz> list = pczVar.h;
                if (list != null) {
                    for (tbz tbzVar : list) {
                        try {
                            ln1.f0(to6Var, null, null, new sey((Object) tbzVar, (Object) pczVar, (Continuation) (objArr == true ? 1 : 0), (byte) 11), 3);
                        } catch (Exception e) {
                            tfj.k(pczVar.t, "TrackRecorder", "Error updating TrackRecorderPointListener:" + tbzVar, e, null, null, 24);
                        }
                    }
                }
                break;
            default:
                d7s d7sVar = (d7s) obj;
                tcz tczVar = pczVar.x;
                String strValueOf = String.valueOf(pczVar.d.a.getLong("NAVIGATOR_SESSION_TIMESTAMP", -1L));
                long remoteId = 0;
                String strValueOf2 = String.valueOf((d7sVar == null || (bf20Var2 = d7sVar.f) == null || (map2 = bf20Var2.getMap()) == null) ? 0L : map2.getTrailId());
                if (d7sVar != null && (bf20Var = d7sVar.f) != null && (map = bf20Var.getMap()) != null) {
                    remoteId = map.getRemoteId();
                }
                String strValueOf3 = String.valueOf(remoteId);
                ggz ggzVar = pczVar.O;
                String analyticsValue = zi3.B(ggzVar != null ? ggzVar.getUid() : null).getAnalyticsValue();
                boolean zA = pczVar.e.a();
                boolean zC = pczVar.B.c();
                strValueOf.getClass();
                strValueOf2.getClass();
                strValueOf3.getClass();
                analyticsValue.getClass();
                tczVar.a.b(new upm(analyticsValue, zC, strValueOf3, strValueOf, Boolean.valueOf(zA), strValueOf2));
                break;
        }
        return Unit.a;
    }
}
