package defpackage;

import io.embrace.android.embracesdk.spans.ErrorCode;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d8a implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ f8a c;
    public final /* synthetic */ eaz d;

    public /* synthetic */ d8a(f8a f8aVar, eaz eazVar, byte b) {
        this.b = b;
        this.c = f8aVar;
        this.d = eazVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ErrorCode errorCode;
        byte b = this.b;
        eaz eazVar = this.d;
        f8a f8aVar = this.c;
        switch (b) {
            case 0:
                v7a v7aVar = (v7a) obj;
                v7aVar.getClass();
                j740.V(v7aVar, null, null, 3);
                String id = eazVar.getId();
                id.getClass();
                ((LinkedHashMap) ((ne20) f8aVar.f).d).remove(id);
                tfj.i(f8aVar.e, "EmbracePerformanceLogger", d6e.B("(", eazVar.getId(), ") End"), null, 12);
                break;
            default:
                gsv gsvVar = gsv.s;
                v7a v7aVar2 = (v7a) obj;
                v7aVar2.getClass();
                if (gsvVar == s6a.Failure) {
                    errorCode = ErrorCode.FAILURE;
                } else {
                    errorCode = gsvVar == s6a.UserAbandon ? ErrorCode.USER_ABANDON : ErrorCode.UNKNOWN;
                }
                j740.V(v7aVar2, errorCode, null, 2);
                String id2 = eazVar.getId();
                id2.getClass();
                ((LinkedHashMap) ((ne20) f8aVar.f).d).remove(id2);
                tfj.i(f8aVar.e, "EmbracePerformanceLogger", d6e.B("(", eazVar.getId(), ") Cancelled: Default"), null, 12);
                break;
        }
        return Unit.a;
    }
}
