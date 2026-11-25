package defpackage;

import android.content.Context;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d4p implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;

    public /* synthetic */ d4p(Context context, byte b) {
        this.b = b;
        this.c = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                Uri uri = (Uri) obj;
                uri.getClass();
                o0n o0nVar = new o0n();
                o0nVar.e(true);
                o0nVar.f();
                o0nVar.d(1);
                o0nVar.a().w(context, uri);
                break;
            case 1:
                Uri uri2 = (Uri) obj;
                uri2.getClass();
                o0n o0nVar2 = new o0n();
                o0nVar2.e(true);
                o0nVar2.f();
                o0nVar2.d(1);
                o0nVar2.a().w(context, uri2);
                break;
            case 2:
                Uri uri3 = (Uri) obj;
                uri3.getClass();
                o0n o0nVar3 = new o0n();
                o0nVar3.e(true);
                o0nVar3.f();
                o0nVar3.d(1);
                o0nVar3.a().w(context, uri3);
                break;
            default:
                Uri uri4 = (Uri) obj;
                uri4.getClass();
                o0n o0nVar4 = new o0n();
                o0nVar4.e(true);
                o0nVar4.f();
                o0nVar4.d(1);
                o0nVar4.a().w(context, uri4);
                break;
        }
        return Unit.a;
    }
}
