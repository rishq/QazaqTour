package defpackage;

import android.view.View;
import com.alltrails.alltrails.ui.map.util.mapcontrols.MapControlsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xtj implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MapControlsFragment c;

    public /* synthetic */ xtj(MapControlsFragment mapControlsFragment, byte b) {
        this.b = b;
        this.c = mapControlsFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        MapControlsFragment mapControlsFragment = this.c;
        switch (b) {
            case 0:
                mapControlsFragment.on2dButtonClicked();
                break;
            case 1:
                mapControlsFragment.on3dButtonClicked();
                break;
            case 2:
                mapControlsFragment.onCompassButtonClicked();
                break;
            case 3:
                mapControlsFragment.onMapOptionsButtonClicked();
                break;
            case 4:
                mapControlsFragment.onCenterMapButtonClicked();
                break;
            case 5:
                mapControlsFragment.onCenterMapButtonClicked();
                break;
            default:
                mapControlsFragment.onOverflowMenuClicked();
                break;
        }
    }
}
