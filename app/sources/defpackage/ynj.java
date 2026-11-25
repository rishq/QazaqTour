package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ynj implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ znj c;

    public /* synthetic */ ynj(znj znjVar, byte b) {
        this.b = b;
        this.c = znjVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        znj znjVar = this.c;
        switch (b) {
            case 0:
                znjVar.e1();
                return Unit.a;
            case 1:
                return new z1o(znjVar.D);
            default:
                guh guhVar = (guh) ((nqw) znjVar.B).getValue();
                return new z1o(guhVar != null ? guhVar.V(0L) : 9205357640488583168L);
        }
    }
}
