package defpackage;

import com.alltrails.feature.trip.assistant.ui.TripAssistantActivity;
import com.alltrails.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x4w implements Function0 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ x4w(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((uhl) obj).setValue(((a5w) obj2).a);
                return Unit.a;
            case 1:
                a7y a7yVar = (a7y) obj;
                ((Function2) obj2).invoke(Long.valueOf(a7yVar.f), a7yVar.b);
                return Unit.a;
            case 2:
                ((Function1) obj2).invoke(Long.valueOf(((a7y) obj).f));
                return Unit.a;
            case 3:
                ((h5z) obj2).B6((Tooltip) obj, true);
                return Unit.a;
            case 4:
                ll20 viewModelStore = ((TripAssistantActivity) obj2).getViewModelStore();
                viewModelStore.getClass();
                TripAssistantActivity tripAssistantActivity = (TripAssistantActivity) obj;
                aqu aquVar = tripAssistantActivity.c;
                if (aquVar == null) {
                    Intrinsics.l("savedStateViewModelFactory");
                    throw null;
                }
                zpu zpuVar = new zpu(tripAssistantActivity, tripAssistantActivity.getIntent().getExtras(), aquVar);
                fw6 fw6Var = fw6.b;
                return euw.m(cy3.e(fw6Var, viewModelStore, zpuVar, fw6Var), tos.a.b(uw00.class));
            case 5:
                ((Function1) obj2).invoke((cu00) obj);
                return Unit.a;
            case 6:
                iu iuVar = ((d310) obj2).a;
                return ((b79) iuVar.a).e.f((pmr) obj, (dkl) iuVar.b);
            default:
                ((Function1) obj2).invoke(((fb10) obj).getOverlayType());
                return Unit.a;
        }
    }
}
