package defpackage;

import java.util.Arrays;
import support.ada.embed.widget.AdaEmbedView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vtv implements vb {
    public final AdaEmbedView a;
    public final String b;

    public vtv(AdaEmbedView adaEmbedView, String str) {
        this.a = adaEmbedView;
        this.b = str;
    }

    @Override // defpackage.vb
    public final void a() {
        this.a.evaluateJavascript(String.format("setDeviceToken('%s')", Arrays.copyOf(new Object[]{this.b}, 1)), null);
    }

    @Override // defpackage.vb
    public final String key() {
        return vtv.class.getSimpleName();
    }
}
