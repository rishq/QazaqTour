package defpackage;

import android.text.TextUtils;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vyp implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ vyp(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        boolean z = false;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 1:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 2:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 3:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 4:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 5:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 6:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 7:
                guh guhVar = (guh) uhlVar.getValue();
                if (guhVar != null) {
                    return guhVar;
                }
                jmg.d("Required value was null.");
                lr6.f();
                return null;
            case 8:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 9:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 10:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 11:
                cv5 cv5Var = RecordingDetailFragment.P;
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 12:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 13:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 14:
                if (((String) uhlVar.getValue()).length() > 0 && !TextUtils.isDigitsOnly((String) uhlVar.getValue())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 15:
                if (!StringsKt.T((String) uhlVar.getValue()) && TextUtils.isDigitsOnly((String) uhlVar.getValue())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 16:
                return new gts((String) uhlVar.getValue());
            case 17:
                String str = (String) uhlVar.getValue();
                nnx.Companion.getClass();
                List listA = knx.a();
                ArrayList arrayList = new ArrayList(jz4.q(10, listA));
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    arrayList.add(new vrs(iaj.l0((nnx) it.next())));
                }
                return new dts(str, arrayList);
            case 18:
                uhlVar.setValue(null);
                return Unit.a;
            case 19:
                uhlVar.setValue(null);
                return Unit.a;
            case 20:
                uhlVar.setValue(null);
                return Unit.a;
            case 21:
                uhlVar.setValue(null);
                return Unit.a;
            case 22:
                uhlVar.setValue(null);
                return Unit.a;
            case 23:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 24:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uhlVar.setValue(null);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                uhlVar.setValue(null);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            default:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
        }
    }
}
