package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zxq extends auy {
    public final t7k f;
    public final String g;
    public final cuy h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zxq(t7k t7kVar, String str) {
        super(qlo.PrecipitationOverlay, t7kVar, str);
        cuy cuyVar = cuy.ThirtyMinutes;
        cuyVar.getClass();
        this.f = t7kVar;
        this.g = str;
        this.h = cuyVar;
    }

    @Override // defpackage.auy
    public final mdg d(String str) {
        str.getClass();
        return tb20.B("overlay.precipitation.".concat(str), new nln(u.k("https://", this.g, "/wmts/weather/", str, "/precipitation/{z}/{x}/{y}.webp"), (byte) 10));
    }

    @Override // defpackage.auy
    public final t7k g() {
        return this.f;
    }

    @Override // defpackage.auy
    public final cuy h() {
        return this.h;
    }
}
