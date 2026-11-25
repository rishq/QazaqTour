package defpackage;

import java.util.concurrent.Callable;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jz9 implements Callable {
    public final /* synthetic */ byte b;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.b) {
            case 0:
                return new kyi(Unit.a);
            default:
                return Unit.a;
        }
    }
}
