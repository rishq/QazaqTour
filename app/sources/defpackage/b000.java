package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b000 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ b000(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        enl enlVar;
        byte b = this.b;
        String str = null;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) uhlVar.getValue();
                bool.getClass();
                return bool;
            case 1:
                nml nmlVar = (nml) uhlVar.getValue();
                if (nmlVar != null && (enlVar = nmlVar.c) != null) {
                    str = (String) enlVar.c.e;
                }
                return Boolean.valueOf(!Intrinsics.f(str, "trail_details/{trailRemoteId}"));
            case 2:
                uhlVar.setValue(null);
                return Unit.a;
            case 3:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 4:
                Boolean bool2 = (Boolean) uhlVar.getValue();
                bool2.getClass();
                return bool2;
            case 5:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 6:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 7:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 8:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 9:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 10:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 11:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 12:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 13:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 14:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 15:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 16:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 17:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 18:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 19:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            default:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
        }
    }
}
