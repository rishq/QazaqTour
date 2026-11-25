package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bx9 extends bor {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bx9(Function0 function0, byte b) {
        super(function0);
        this.b = b;
    }

    @Override // defpackage.bor
    public final cor a(Object obj) {
        switch (this.b) {
            case 0:
                return new cor(this, obj, obj == null, vlf.t, true);
            default:
                return new cor(this, obj, obj == null, null, false);
        }
    }
}
