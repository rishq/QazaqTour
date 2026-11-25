package defpackage;

import io.ktor.server.http.content.PreCompressedKt;
import java.net.URL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fxq implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function1 e;

    public /* synthetic */ fxq(String str, String str2, Function1 function1, byte b) {
        this.b = b;
        this.c = str;
        this.d = str2;
        this.e = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.e;
        String str = this.d;
        String str2 = this.c;
        switch (b) {
            case 0:
                return PreCompressedKt.bestCompressionFit$lambda$10$lambda$9(str2, str, function1, (URL) obj);
            default:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.h(mivVar, iz4.j(new r47(str2, new jrr(function1, (byte) 28)), new r47(str, new jrr(function1, (byte) 29))));
                return Unit.a;
        }
    }
}
