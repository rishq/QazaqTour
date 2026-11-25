package defpackage;

import android.location.Location;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l9j implements j9j {
    public static final l9j b = new l9j(0);
    public static final l9j c = new l9j(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ l9j(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.j9j
    public final boolean a(Location location) {
        byte b2 = this.a;
        location.getClass();
        switch (b2) {
            case 0:
                return location.hasAltitude();
            default:
                return System.currentTimeMillis() - location.getTime() <= 600000;
        }
    }

    @Override // defpackage.j9j
    public final k9j b(k9j k9jVar) {
        switch (this.a) {
            case 0:
                break;
        }
        return k9j.a(k9jVar, 0L, 0L, k9jVar.c + 1, k9jVar.d + 1, 11);
    }
}
