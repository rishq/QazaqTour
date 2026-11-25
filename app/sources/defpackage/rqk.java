package defpackage;

import com.mapbox.maps.MapIdle;
import com.mapbox.maps.MapIdleCallback;
import com.mapbox.maps.MapLoaded;
import com.mapbox.maps.MapLoadedCallback;
import com.mapbox.maps.NativeObserver;
import com.mapbox.maps.RenderFrameFinished;
import com.mapbox.maps.RenderFrameFinishedCallback;
import com.mapbox.maps.StyleImageMissing;
import com.mapbox.maps.StyleImageMissingCallback;
import com.mapbox.maps.StyleImageRemoveUnused;
import com.mapbox.maps.StyleImageRemoveUnusedCallback;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rqk implements t3e, vo00, o9g, f7c, s4g, MapIdleCallback, StyleImageMissingCallback, MapLoadedCallback, StyleImageRemoveUnusedCallback, RenderFrameFinishedCallback {
    public final /* synthetic */ byte b;

    public /* synthetic */ rqk(byte b) {
        this.b = b;
    }

    @Override // defpackage.t3e
    public Object apply(Object obj) {
        switch (this.b) {
            case 7:
                return Long.valueOf(((u17) obj).b);
            case 8:
                return Long.valueOf(((u17) obj).c);
            case 9:
                return sfg.u(cn1.s0(((uqk) obj).o().b, new vaz((byte) 1)));
            default:
                b2l b2lVar = (b2l) obj;
                k930 k930Var = gnr.a;
                k930Var.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    k930Var.i(b2lVar, byteArrayOutputStream);
                    break;
                } catch (IOException unused) {
                }
                return byteArrayOutputStream.toByteArray();
        }
    }

    @Override // defpackage.o9g
    public boolean b(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // defpackage.f7c
    public c7c[] c() {
        return new c7c[]{new qcl(iox.R0, 16)};
    }

    @Override // defpackage.s4g
    public void log(String str) {
        waj.p0(vil.a, "MuxUploadHttp", str);
    }

    @Override // com.mapbox.maps.MapIdleCallback
    public void run(MapIdle mapIdle) {
        NativeObserver.addOnMapIdleListener$lambda$4(null, mapIdle);
    }

    @Override // com.mapbox.maps.MapLoadedCallback
    public void run(MapLoaded mapLoaded) {
        NativeObserver.addOnMapLoadedListener$lambda$3(null, mapLoaded);
    }

    @Override // com.mapbox.maps.RenderFrameFinishedCallback
    public void run(RenderFrameFinished renderFrameFinished) {
        NativeObserver.addOnRenderFrameFinishedListener$lambda$14(null, renderFrameFinished);
    }

    @Override // com.mapbox.maps.StyleImageMissingCallback
    public void run(StyleImageMissing styleImageMissing) {
        NativeObserver.addOnStyleImageMissingListener$lambda$11(null, styleImageMissing);
    }

    @Override // com.mapbox.maps.StyleImageRemoveUnusedCallback
    public void run(StyleImageRemoveUnused styleImageRemoveUnused) {
        NativeObserver.addOnStyleImageUnusedListener$lambda$12(null, styleImageRemoveUnused);
    }
}
