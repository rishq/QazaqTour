package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qwu extends axu {
    public final /* synthetic */ byte c;
    public final LinkedHashMap d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qwu(int i, String str, String str2, String str3, String str4, String str5) {
        super(w4a.d, "push-notification");
        this.c = (byte) 2;
        this.d = chj.U(sjk.e(new Pair("notification.title", str), new Pair("notification.type", str2), new Pair("notification.body", str3), new Pair("notification.id", str4), new Pair("notification.from", str5), new Pair("notification.priority", String.valueOf(i))));
    }

    @Override // defpackage.axu
    public final Map b() {
        byte b = this.c;
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qwu(String str) {
        super(c5a.c, "web-view");
        this.c = (byte) 3;
        this.d = chj.U(rjk.b(new Pair("url.full", str)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qwu(pfy pfyVar, byte b) {
        super(r4a.d);
        this.c = b;
        switch (b) {
            case 1:
                super(t4a.d);
                this.d = pfyVar.b();
                break;
            default:
                this.d = pfyVar.b();
                break;
        }
    }
}
