package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dmf implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ dmf(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 1:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 2:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 3:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 4:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 5:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 6:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 7:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 8:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 9:
                return new gwh((Function1) uhlVar.getValue());
            case 10:
                return (jzh) ((Function0) uhlVar.getValue()).invoke();
            case 11:
                return Boolean.valueOf(!((eli) uhlVar.getValue()).d.isEmpty());
            case 12:
                return Boolean.valueOf(((eli) uhlVar.getValue()).f);
            case 13:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 14:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 15:
                uhlVar.setValue(f7w.Hidden);
                return Unit.a;
            case 16:
                uhlVar.setValue(null);
                return Unit.a;
            case 17:
                return (dok) uhlVar.getValue();
            case 18:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 19:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 20:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 21:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 22:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 23:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 24:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                uhlVar.setValue(null);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                uhlVar.setValue(null);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            default:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
        }
    }
}
