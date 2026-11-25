package defpackage;

import com.google.android.filament.LightManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g9i extends l4n {
    @Override // defpackage.l4n
    public final void a() {
        LightManager lightManager = this.b.getLightManager();
        lightManager.getClass();
        lightManager.destroy(this.c);
        super.a();
    }

    @Override // defpackage.l4n
    public final boolean k() {
        return false;
    }
}
