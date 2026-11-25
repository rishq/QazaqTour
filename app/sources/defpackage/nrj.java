package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nrj {
    public final ozq a;
    public final ofy b;

    public nrj(ozq ozqVar, ofy ofyVar) {
        ozqVar.getClass();
        ofyVar.getClass();
        this.a = ozqVar;
        this.b = ofyVar;
    }

    public final mrj a(String str) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            String str2 = (String) this.a.a(new t9("map_camera_state_".concat(str), (byte) 3), "", kzq.Apply);
            if (str2.length() == 0) {
                return null;
            }
            t8h t8hVar = u8h.d;
            t8hVar.getClass();
            fctVar = (mrj) t8hVar.b(mrj.Companion.serializer(), str2);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return (mrj) fctVar;
        }
        tfj.h(this.b.a(), "MapCameraStatePreferenceDelegate", "Failed to deserialize saved camera state", thB, null, null, 24);
        return null;
    }

    public final void b(String str, mrj mrjVar) {
        try {
            ect ectVar = gct.c;
            t8h t8hVar = u8h.d;
            t8hVar.getClass();
            this.a.f(new t9("map_camera_state_".concat(str), (byte) 3), t8hVar.c(mrj.Companion.serializer(), mrjVar), kzq.Apply);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }
}
