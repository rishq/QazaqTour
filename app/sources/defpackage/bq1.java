package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bq1 implements ho8 {
    public boolean b;

    @Override // defpackage.ho8
    public final void h6(l8i l8iVar) {
        l8iVar.getClass();
        UUID.randomUUID().toString().getClass();
    }

    @Override // defpackage.ho8
    public final void onStart(l8i l8iVar) {
        l8iVar.getClass();
        this.b = true;
        y.g("ApplicationStatusObserver", String.valueOf(true));
    }

    @Override // defpackage.ho8
    public final void onStop(l8i l8iVar) {
        this.b = false;
        y.g("ApplicationStatusObserver", String.valueOf(false));
    }
}
