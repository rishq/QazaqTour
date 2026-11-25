package defpackage;

import android.net.Uri;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class nw30 implements g560 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r340 b;

    public /* synthetic */ nw30(r340 r340Var, byte b) {
        this.a = b;
        this.b = r340Var;
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) {
        byte b = this.a;
        r340 r340Var = this.b;
        switch (b) {
            case 0:
                return ha50.g(r340Var.c4("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new dx30(r340Var, (Uri) obj), r340Var.h);
            default:
                return ha50.g(r340Var.c4("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new et30(r340Var, (ArrayList) obj, (byte) 0), r340Var.h);
        }
    }
}
