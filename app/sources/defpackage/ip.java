package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import support.ada.embed.widget.AdaEmbedView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ip implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jp c;

    public /* synthetic */ ip(jp jpVar, byte b) {
        this.b = b;
        this.c = jpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        jp jpVar = this.c;
        switch (b) {
            case 0:
                Function0 function0 = jpVar.a.q;
                if (function0 == null) {
                    int i = sp.e;
                    function0 = qp.i;
                }
                function0.invoke();
                return;
            case 1:
                AdaEmbedView adaEmbedView = jpVar.a;
                int i2 = AdaEmbedView.r;
                adaEmbedView.l = true;
                Iterator it = adaEmbedView.j.entrySet().iterator();
                while (it.hasNext()) {
                    ((vb) ((Map.Entry) it.next()).getValue()).a();
                    it.remove();
                }
                return;
            default:
                AdaEmbedView adaEmbedView2 = jpVar.a;
                String str = adaEmbedView2.b;
                if (str == null) {
                    Intrinsics.l("handle");
                    throw null;
                }
                String str2 = adaEmbedView2.c;
                if (str2 == null) {
                    Intrinsics.l("cluster");
                    throw null;
                }
                String str3 = adaEmbedView2.d;
                if (str3 == null) {
                    Intrinsics.l("greetings");
                    throw null;
                }
                String str4 = adaEmbedView2.e;
                if (str4 == null) {
                    Intrinsics.l("styles");
                    throw null;
                }
                String str5 = adaEmbedView2.f;
                if (str5 == null) {
                    Intrinsics.l("language");
                    throw null;
                }
                Map map = adaEmbedView2.g;
                if (map == null) {
                    Intrinsics.l("metaFields");
                    throw null;
                }
                JSONObject jSONObjectI = tsi.I(map);
                Map map2 = adaEmbedView2.h;
                if (map2 != null) {
                    adaEmbedView2.evaluateJavascript(String.format("initializeEmbed('%s', '%s', '%s', '%s', '%s', %s, %s)", Arrays.copyOf(new Object[]{str, str2, str3, str4, str5, jSONObjectI, tsi.I(map2)}, 7)), null);
                    return;
                } else {
                    Intrinsics.l("sensitiveMetaFields");
                    throw null;
                }
        }
    }
}
