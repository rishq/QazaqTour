package defpackage;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ewn implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ View c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ewn(View view, boolean z, byte b) {
        this.b = b;
        this.c = view;
        this.d = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return j61.w(this.c, this.d);
            default:
                return j61.y(this.c, this.d);
        }
    }
}
