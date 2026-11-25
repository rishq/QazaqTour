package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vfi implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ wfi c;

    public /* synthetic */ vfi(wfi wfiVar, byte b) {
        this.b = b;
        this.c = wfiVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        wfi wfiVar = this.c;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.i("ListDetailsFragmentViewModel", "failed to load map into track recorder", th);
                hpr hprVar = wfiVar.r;
                wfiVar.f.getClass();
                hprVar.g(new m5o((byte) 0));
                break;
            case 1:
                hpr hprVar2 = wfiVar.r;
                wfiVar.f.getClass();
                hprVar2.g(new m5o((byte) 1));
                break;
            case 2:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                y.i("ListDetailsFragmentViewModel", "failed to load trail into track recorder", th2);
                hpr hprVar3 = wfiVar.r;
                wfiVar.f.getClass();
                hprVar3.g(new m5o((byte) 0));
                break;
            case 3:
                hpr hprVar4 = wfiVar.r;
                wfiVar.f.getClass();
                hprVar4.g(new m5o((byte) 1));
                break;
            default:
                ln1.f0(a930.G(wfiVar), null, null, new tzf(wfiVar, (List) obj, null, (byte) 9), 3);
                break;
        }
        return Unit.a;
    }
}
