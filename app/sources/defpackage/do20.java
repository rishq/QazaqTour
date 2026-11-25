package defpackage;

import com.mapbox.maps.CameraOptions;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class do20 {
    public final /* synthetic */ zks a;
    public final /* synthetic */ lng b;
    public final /* synthetic */ fo20 c;

    public /* synthetic */ do20(zks zksVar, lng lngVar, fo20 fo20Var) {
        this.a = zksVar;
        this.b = lngVar;
        this.c = fo20Var;
    }

    public final void a(boolean z) {
        this.a.b = true;
        fo20 fo20Var = this.c;
        if (!z) {
            fo20Var.d = null;
            fo20Var.a(go20.b, jo20.e);
        } else {
            lng lngVar = this.b;
            ((Function1) lngVar.d).invoke((CameraOptions) lngVar.c);
            fo20Var.d = new o04(lngVar);
            fo20Var.a(new ho20(lngVar), jo20.d);
        }
    }
}
