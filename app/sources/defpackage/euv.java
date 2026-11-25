package defpackage;

import java.util.Arrays;
import java.util.Map;
import support.ada.embed.widget.AdaEmbedView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class euv implements vb {
    public final AdaEmbedView a;
    public final Map b;

    public euv(AdaEmbedView adaEmbedView, Map map) {
        this.a = adaEmbedView;
        this.b = map;
    }

    @Override // defpackage.vb
    public final void a() {
        this.a.evaluateJavascript(String.format("setSensitiveMetaFields(%s)", Arrays.copyOf(new Object[]{tsi.I(this.b)}, 1)), null);
    }

    @Override // defpackage.vb
    public final String key() {
        return euv.class.getSimpleName();
    }
}
