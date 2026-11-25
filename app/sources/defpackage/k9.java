package defpackage;

import com.alltrails.byot.ui.CustomRouteEditorActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k9 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ k9(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 1:
                uhlVar.setValue(f7w.Hidden);
                return Unit.a;
            case 2:
                uhlVar.setValue(f7w.Hidden);
                return Unit.a;
            case 3:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 4:
                uhlVar.setValue(null);
                return Unit.a;
            case 5:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 6:
                guh guhVar = (guh) uhlVar.getValue();
                if (guhVar != null) {
                    return guhVar;
                }
                jmg.d("Required value was null.");
                lr6.f();
                return null;
            case 7:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 8:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 9:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 10:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 11:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 12:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 13:
                guh guhVar2 = (guh) uhlVar.getValue();
                if (guhVar2 != null) {
                    return guhVar2;
                }
                jmg.d("Required value was null.");
                lr6.f();
                return null;
            case 14:
                if (uhlVar != null) {
                    return (List) uhlVar.getValue();
                }
                return null;
            case 15:
                uhlVar.setValue(null);
                return Unit.a;
            case 16:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 17:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 18:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 19:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 20:
                uhlVar.setValue(isg.c0(CollectionsKt.R(1, (tfg) uhlVar.getValue())));
                return Unit.a;
            case 21:
                Boolean bool = Boolean.TRUE;
                uhlVar.setValue(bool);
                return bool;
            case 22:
                Boolean bool2 = (Boolean) uhlVar.getValue();
                bool2.booleanValue();
                return bool2;
            case 23:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 24:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                int i = CustomRouteEditorActivity.z;
                uhlVar.setValue(null);
                return Unit.a;
            default:
                Boolean bool3 = (Boolean) uhlVar.getValue();
                bool3.booleanValue();
                return bool3;
        }
    }
}
