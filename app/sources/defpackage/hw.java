package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import com.alltrails.invalid.localmunity.connections.connectionrequestspage.ConnectionRequestsFragment;
import com.alltrails.alltrails.ui.connections.ConnectionsListFragment;
import com.alltrails.alltrails.ui.connections.ConnectionsListOverflowFragment;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsFragment;
import com.alltrails.alltrails.ui.settings.advanced.AdvancedSettingsFragment;
import com.alltrails.alltrails.ui.settings.contacts.sync.ContactSettingsFragment;
import com.alltrails.ar.finder.ui.ArFinderPermissionFragment;
import com.alltrails.shared.device.integration.ui.settings.ConnectedDeviceSettingsFragment;
import com.amplitude.android.internal.locators.ComposeViewTargetLocator;
import com.mapbox.maps.MapboxMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hw extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hw(Object obj, byte b) {
        super(0);
        this.h = b;
        this.i = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        Object obj = null;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                return (AdvancedSettingsFragment) obj2;
            case 1:
                return (ol20) ((hw) obj2).invoke();
            case 2:
                return (AllTrailsSettingsFragment) obj2;
            case 3:
                return (ol20) ((hw) obj2).invoke();
            case 4:
                return new a51((b51) obj2);
            case 5:
                al6.Z(((e81) obj2).d, null);
                return Unit.a;
            case 6:
                return (ArFinderPermissionFragment) obj2;
            case 7:
                return (ol20) ((hw) obj2).invoke();
            case 8:
                return (ol20) ((lg2) obj2).invoke();
            case 9:
                return (ol20) ((lg2) obj2).invoke();
            case 10:
                return (zis) obj2;
            case 11:
                gt3 gt3Var = (gt3) obj2;
                gxu gxuVar = gt3Var.r;
                if (gxuVar == null) {
                    gxuVar = new gxu();
                    gt3Var.r = gxuVar;
                }
                if (gxuVar.b == null) {
                    l4f graphicsContext = ((a41) ln1.z0(gt3Var)).getGraphicsContext();
                    gxuVar.c();
                    gxuVar.b = graphicsContext;
                }
                return gxuVar;
            case 12:
                MapboxMap mapboxMap = ((z04) obj2).u;
                if (mapboxMap != null) {
                    return mapboxMap.getCameraState();
                }
                Intrinsics.l("mapCameraManagerDelegate");
                throw null;
            case 13:
                ((AnimatorSet) obj2).start();
                return Unit.a;
            case 14:
                ud20 ud20Var = new ud20("community-waypoints-source");
                ((uk) obj2).invoke(ud20Var);
                return ud20Var;
            case 15:
                for (Object obj3 : (List) obj2) {
                    if (((t7l) obj3).b.i1().o) {
                        obj = obj3;
                        return (t7l) obj;
                    }
                }
                return (t7l) obj;
            case 16:
                boolean zA = uug.a(0L, 0L);
                View view = ((mk5) obj2).a;
                return zA ? iym.s(view) : new h49(0L, cn3.g(view.getContext()).p(bb20.K0(0L)));
            case 17:
                return new ij5(((ComposeViewTargetLocator) obj2).a);
            case 18:
                return (ConnectedDeviceSettingsFragment) obj2;
            case 19:
                return (ol20) ((hw) obj2).invoke();
            case 20:
                return (ConnectionRequestsFragment) obj2;
            case 21:
                return (ol20) ((hw) obj2).invoke();
            case 22:
                return (ol20) ((u36) obj2).invoke();
            case 23:
                return (ol20) ((u36) obj2).invoke();
            case 24:
                return (ol20) ((u36) obj2).invoke();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return (ConnectionsListFragment) obj2;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return (ol20) ((hw) obj2).invoke();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return (ConnectionsListOverflowFragment) obj2;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return (ol20) ((hw) obj2).invoke();
            default:
                return (ContactSettingsFragment) obj2;
        }
    }
}
