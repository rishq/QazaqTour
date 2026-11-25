package defpackage;

import android.content.Context;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k2k implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;

    public /* synthetic */ k2k(Context context, byte b) {
        this.b = b;
        this.c = context;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Context context = this.c;
        Uri uri = (Uri) obj;
        String str = (String) obj2;
        switch (b) {
            case 0:
                uri.getClass();
                str.getClass();
                o0n o0nVar = new o0n();
                o0nVar.e(true);
                o0nVar.f();
                o0nVar.d(1);
                o0nVar.a().w(context, uri);
                break;
            case 1:
                uri.getClass();
                str.getClass();
                l3j.M(context, uri, 60);
                break;
            case 2:
                uri.getClass();
                str.getClass();
                o0n o0nVar2 = new o0n();
                o0nVar2.e(true);
                o0nVar2.f();
                o0nVar2.d(1);
                o0nVar2.a().w(context, uri);
                break;
            case 3:
                uri.getClass();
                str.getClass();
                l3j.M(context, uri, 60);
                break;
            default:
                uri.getClass();
                str.getClass();
                o0n o0nVar3 = new o0n();
                o0nVar3.e(true);
                o0nVar3.f();
                o0nVar3.d(1);
                o0nVar3.a().w(context, uri);
                break;
        }
        return Unit.a;
    }
}
