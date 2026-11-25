package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qwt extends ut3 {
    @Override // defpackage.ut3
    public final void r0(kxv kxvVar, float f, float f2) {
        kxvVar.d(f2 * f, 180.0f, 90.0f);
        float f3 = f2 * 2.0f * f;
        gxv gxvVar = new gxv(0.0f, 0.0f, f3, f3);
        gxvVar.f = 180.0f;
        gxvVar.g = 90.0f;
        kxvVar.f.add(gxvVar);
        exv exvVar = new exv(gxvVar);
        kxvVar.a(180.0f);
        kxvVar.g.add(exvVar);
        kxvVar.d = 270.0f;
        float f4 = (0.0f + f3) * 0.5f;
        float f5 = (f3 - 0.0f) / 2.0f;
        kxvVar.b = (((float) Math.cos(Math.toRadians(270.0d))) * f5) + f4;
        kxvVar.c = (f5 * ((float) Math.sin(Math.toRadians(270.0d)))) + f4;
    }
}
