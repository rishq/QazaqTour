package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lkg extends mkg {
    public final Integer d;
    public final Integer e;
    public final Integer f;
    public final int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lkg(Integer num, int i, Integer num2, Integer num3, Integer num4, int i2) {
        super(i, num2, chg.h);
        num3 = (i2 & 8) != 0 ? null : num3;
        num4 = (i2 & 16) != 0 ? null : num4;
        int i3 = (i2 & 32) != 0 ? 0 : -2;
        this.d = num;
        this.e = num3;
        this.f = num4;
        this.g = i3;
    }
}
