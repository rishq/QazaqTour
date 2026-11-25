package defpackage;

import android.view.View;
import androidx.fragment.app.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tvv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ q c;
    public final /* synthetic */ dki d;
    public final /* synthetic */ View e;

    public /* synthetic */ tvv(uvv uvvVar, q qVar, dki dkiVar, View view, byte b) {
        this.b = b;
        this.c = qVar;
        this.d = dkiVar;
        this.e = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        View view = this.e;
        dki dkiVar = this.d;
        q qVar = this.c;
        switch (b) {
            case 0:
                uvv.a(qVar, dkiVar, view);
                break;
            default:
                uvv.a(qVar, dkiVar, view);
                break;
        }
        return Unit.a;
    }
}
