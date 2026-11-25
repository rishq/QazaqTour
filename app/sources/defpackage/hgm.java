package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hgm implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dpm c;

    public /* synthetic */ hgm(dpm dpmVar, byte b) {
        this.b = b;
        this.c = dpmVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        dpm dpmVar = this.c;
        switch (b) {
            case 0:
                f7w f7wVar = f7w.Expanded;
                f7wVar.getClass();
                dpmVar.a.b(f7wVar);
                return Unit.a;
            default:
                return Boolean.valueOf(dpmVar.a.k() == f7w.Expanded);
        }
    }
}
