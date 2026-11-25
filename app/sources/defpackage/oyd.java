package defpackage;

import android.view.View;
import android.widget.ScrollView;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oyd implements dj20 {
    public final ScrollView a;
    public final DenaliButtonPrimaryMedium b;
    public final yxd c;

    public oyd(ScrollView scrollView, DenaliButtonPrimaryMedium denaliButtonPrimaryMedium, yxd yxdVar) {
        this.a = scrollView;
        this.b = denaliButtonPrimaryMedium;
        this.c = yxdVar;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
