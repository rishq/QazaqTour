package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.mapbox.maps.MapView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class lek implements ComponentCallbacks2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lek(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        byte b = this.b;
        configuration.getClass();
        switch (b) {
            case 0:
                break;
            default:
                rg30 rg30Var = (rg30) this.c;
                Integer num = rg30Var.e;
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (rg30Var.b != null && (i = configuration.orientation) != iIntValue) {
                        si30 si30Var = si30.a;
                        si30.c(fbu.e(iIntValue, i, "Discarding session replay: the device rotated mid-recording (started in ", ", now ", ")."), ezw.WARNING, 0, 4);
                        rg30Var.h(ni30.DEVICE_ROTATED);
                    }
                }
                break;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        switch (this.b) {
            case 0:
                ((MapView) this.c).onLowMemory();
                break;
            default:
                rg30 rg30Var = rg30.f;
                dl30.i(rg30.f.c, "Memory pressure", null, "Shutting down replays due to memory pressure", null, 58);
                iyu.g(ni30.LOW_MEMORY);
                break;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        switch (this.b) {
            case 0:
                if (i == 10 || i == 15) {
                    ((MapView) this.c).onLowMemory();
                }
                break;
            default:
                if (i >= 15) {
                    rg30 rg30Var = rg30.f;
                    iyu.g(ni30.CRITICAL_LOW_MEMORY);
                }
                break;
        }
    }
}
