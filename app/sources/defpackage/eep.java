package defpackage;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eep implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ fdi d;

    public /* synthetic */ eep(fdi fdiVar, Function1 function1) {
        this.b = (byte) 2;
        this.d = fdiVar;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Function1 function1 = this.c;
        fdi fdiVar = this.d;
        switch (b) {
            case 0:
                function1.invoke(fdiVar.c);
                break;
            case 1:
                Uri uri = Uri.parse(fdiVar.c);
                uri.getClass();
                function1.invoke(uri);
                break;
            default:
                Uri uri2 = Uri.parse(fdiVar.c);
                uri2.getClass();
                function1.invoke(uri2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ eep(Function1 function1, fdi fdiVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = fdiVar;
    }
}
