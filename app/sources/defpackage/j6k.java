package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsConfirmationDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j6k implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MapOptionsConfirmationDialogFragment c;

    public /* synthetic */ j6k(MapOptionsConfirmationDialogFragment mapOptionsConfirmationDialogFragment, byte b) {
        this.b = b;
        this.c = mapOptionsConfirmationDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MapOptionsConfirmationDialogFragment.Parameters parameters;
        byte b = this.b;
        MapOptionsConfirmationDialogFragment mapOptionsConfirmationDialogFragment = this.c;
        switch (b) {
            case 0:
                mapOptionsConfirmationDialogFragment.s.invoke(mapOptionsConfirmationDialogFragment.g0());
                return Unit.a;
            case 1:
                mapOptionsConfirmationDialogFragment.t.invoke(mapOptionsConfirmationDialogFragment.g0());
                return Unit.a;
            case 2:
                mapOptionsConfirmationDialogFragment.V(false, false);
                return Unit.a;
            case 3:
                mapOptionsConfirmationDialogFragment.s.invoke(mapOptionsConfirmationDialogFragment.g0());
                return Unit.a;
            case 4:
                mapOptionsConfirmationDialogFragment.t.invoke(mapOptionsConfirmationDialogFragment.g0());
                return Unit.a;
            case 5:
                mapOptionsConfirmationDialogFragment.s.invoke(mapOptionsConfirmationDialogFragment.g0());
                return Unit.a;
            case 6:
                mapOptionsConfirmationDialogFragment.t.invoke(mapOptionsConfirmationDialogFragment.g0());
                return Unit.a;
            case 7:
                Bundle arguments = mapOptionsConfirmationDialogFragment.getArguments();
                if (arguments != null && (parameters = (MapOptionsConfirmationDialogFragment.Parameters) w7.l(arguments, "MapOptionsConfirmationDialogFragment:parameters", MapOptionsConfirmationDialogFragment.Parameters.class)) != null) {
                    return parameters;
                }
                k530.f("Parameters are required");
                return null;
            case 8:
                mapOptionsConfirmationDialogFragment.s.invoke(mapOptionsConfirmationDialogFragment.g0());
                return Unit.a;
            case 9:
                mapOptionsConfirmationDialogFragment.t.invoke(mapOptionsConfirmationDialogFragment.g0());
                return Unit.a;
            case 10:
                mapOptionsConfirmationDialogFragment.s.invoke(mapOptionsConfirmationDialogFragment.g0());
                return Unit.a;
            default:
                mapOptionsConfirmationDialogFragment.t.invoke(mapOptionsConfirmationDialogFragment.g0());
                return Unit.a;
        }
    }
}
