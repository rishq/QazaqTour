package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.alltrails.denali.view.DenaliButtonAccentSmall;
import com.alltrails.denali.view.DenaliButtonPrimarySmall;
import com.google.android.gms.ads.admanager.AdManagerAdView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ejz implements dj20 {
    public final LinearLayout a;
    public final LinearLayout b;
    public final DenaliButtonPrimarySmall c;
    public final DenaliButtonAccentSmall d;
    public final FrameLayout e;
    public final AdManagerAdView f;

    public ejz(LinearLayout linearLayout, LinearLayout linearLayout2, DenaliButtonPrimarySmall denaliButtonPrimarySmall, DenaliButtonAccentSmall denaliButtonAccentSmall, FrameLayout frameLayout, AdManagerAdView adManagerAdView) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = denaliButtonPrimarySmall;
        this.d = denaliButtonAccentSmall;
        this.e = frameLayout;
        this.f = adManagerAdView;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
