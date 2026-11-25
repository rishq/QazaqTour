package defpackage;

import com.alltrails.growth.plus.upsell.ui.dialog.PurchaseErrorDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zik implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ zik(Function0 function0, byte b) {
        this.b = b;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                ((j39) obj).getClass();
                return (mug) function0.invoke();
            case 1:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.C(((Number) function0.invoke()).floatValue());
                return Unit.a;
            case 2:
                rdt rdtVar2 = (rdt) obj;
                rdtVar2.getClass();
                rdtVar2.C((-((Number) function0.invoke()).floatValue()) * 0.5f);
                return Unit.a;
            case 3:
                function0.invoke();
                return Unit.a;
            case 4:
                ((cih) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 5:
                ((k72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 6:
                ((i72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 7:
                ((Integer) obj).intValue();
                function0.invoke();
                return Unit.a;
            case 8:
                ((gj9) obj).getClass();
                return new etj(function0, (byte) 1);
            case 9:
                ((gj9) obj).getClass();
                return new etj(function0, (byte) 2);
            case 10:
                PurchaseErrorDialogFragment purchaseErrorDialogFragment = (PurchaseErrorDialogFragment) obj;
                purchaseErrorDialogFragment.getClass();
                purchaseErrorDialogFragment.t = function0;
                return Unit.a;
            case 11:
                ((cih) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 12:
                ((Boolean) obj).booleanValue();
                function0.invoke();
                return Unit.a;
            case 13:
                ((ofu) obj).getClass();
                return function0.invoke();
            case 14:
                ((s6w) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 15:
                ((cih) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 16:
                eny enyVar = (eny) obj;
                enyVar.getClass();
                if (enyVar.d() && ((int) (enyVar.c & 4294967295L)) > 0) {
                    function0.invoke();
                }
                return Unit.a;
            case 17:
                return (z1o) function0.invoke();
            case 18:
                ((k72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 19:
                ((i72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 20:
                ((k72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 21:
                ((i72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 22:
                return new mug(((long) gmk.b(((Number) function0.invoke()).floatValue())) << 32);
            case 23:
                return (z1o) function0.invoke();
            default:
                ((Boolean) obj).getClass();
                function0.invoke();
                return Unit.a;
        }
    }
}
