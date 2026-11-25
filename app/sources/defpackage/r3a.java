package defpackage;

import androidx.compose.runtime.b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r3a implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dk2 c;

    public /* synthetic */ r3a(dk2 dk2Var, byte b) {
        this.b = b;
        this.c = dk2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        dk2 dk2Var = this.c;
        switch (b) {
            case 0:
                return b.d(dk2Var.c, vlf.t);
            case 1:
                return b.d(dk2Var.g, vlf.t);
            default:
                return b.d(dk2Var.h, vlf.t);
        }
    }
}
