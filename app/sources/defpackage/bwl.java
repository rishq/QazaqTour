package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bwl extends v4e implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwl(Function1 function1, byte b) {
        super(0, hzg.class, "onDismiss", "NavigationSettingsBottomSheet$onDismiss(Lkotlin/jvm/functions/Function1;)V", 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = function1;
                super(0, hzg.class, "onDismiss", "NavigationSettingsBottomSheet$onDismiss(Lkotlin/jvm/functions/Function1;)V", 0);
                break;
            case 2:
                this.c = function1;
                super(0, hzg.class, "onDismiss", "NavigationSettingsBottomSheet$onDismiss(Lkotlin/jvm/functions/Function1;)V", 0);
                break;
            case 3:
                this.c = function1;
                super(0, hzg.class, "onDismiss", "NavigationSettingsBottomSheet$onDismiss(Lkotlin/jvm/functions/Function1;)V", 0);
                break;
            default:
                this.c = function1;
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        dwl dwlVar = dwl.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(dwlVar);
                break;
            case 1:
                function1.invoke(dwlVar);
                break;
            case 2:
                function1.invoke(dwlVar);
                break;
            default:
                function1.invoke(dwlVar);
                break;
        }
        return Unit.a;
    }
}
