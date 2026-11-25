package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class weu implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ weu(String str, String str2, byte b) {
        this.b = b;
        this.c = str;
        this.d = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        String message = this.d;
        String str = this.c;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                th.getClass();
                if (message == null) {
                    message = th.getMessage();
                }
                y.b(str, message, th);
                break;
            case 1:
                if (message == null) {
                    message = th.getMessage();
                }
                y.b(str, message, th);
                break;
            case 2:
                if (str == null) {
                    th.getClass();
                    y.d(th);
                } else {
                    if (message == null) {
                        message = th.getMessage();
                    }
                    y.b(str, message, th);
                }
                break;
            default:
                th.getClass();
                if (str == null) {
                    y.d(th);
                } else {
                    if (message == null) {
                        message = th.getMessage();
                    }
                    y.b(str, message, th);
                }
                break;
        }
        return Unit.a;
    }
}
