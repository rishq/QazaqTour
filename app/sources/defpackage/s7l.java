package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s7l implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fbi c;
    public final /* synthetic */ xsq d;

    public /* synthetic */ s7l(fbi fbiVar, xsq xsqVar, byte b) {
        this.b = b;
        this.c = fbiVar;
        this.d = xsqVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        xsq xsqVar = this.d;
        fbi fbiVar = this.c;
        switch (b) {
            case 0:
                fbiVar.d.m(null, Boolean.FALSE);
                xsqVar.b.setValue(null);
                break;
            default:
                fbiVar.d.m(null, Boolean.FALSE);
                xsqVar.b.setValue(null);
                break;
        }
        return Unit.a;
    }
}
