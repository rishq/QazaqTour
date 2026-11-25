package defpackage;

import android.location.Location;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i9j implements j9j {
    public static final i9j a = new i9j();

    @Override // defpackage.j9j
    public final boolean a(Location location) {
        location.getClass();
        return location.hasAccuracy() && ((double) location.getAccuracy()) <= 100.0d;
    }

    @Override // defpackage.j9j
    public final k9j b(k9j k9jVar) {
        return k9j.a(k9jVar, 0L, k9jVar.b + 1, 0L, k9jVar.d + 1, 13);
    }
}
