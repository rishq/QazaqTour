package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class li40 implements g560 {
    public final /* synthetic */ byte a;
    public final lpi b;

    public /* synthetic */ li40(lpi lpiVar, byte b) {
        this.a = b;
        this.b = lpiVar;
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) {
        byte b = this.a;
        lpi lpiVar = this.b;
        switch (b) {
            case 0:
                return ha50.h(lpiVar, new jg40(this, obj), qp40.g);
            default:
                return lpiVar;
        }
    }
}
