package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class etj implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ etj(Function0 function0, byte b) {
        this.a = b;
        this.b = function0;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        byte b = this.a;
        Function0 function0 = this.b;
        switch (b) {
            case 0:
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 1:
                function0.invoke();
                break;
            default:
                function0.invoke();
                break;
        }
    }
}
