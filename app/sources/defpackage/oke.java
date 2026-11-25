package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oke {
    public static final oke DoubleTap;
    public static final oke Scale;
    public static final oke ScaleQuickZoom;
    public static final oke Shove;
    public static final /* synthetic */ oke[] b;

    static {
        oke okeVar = new oke("DoubleTap", 0);
        DoubleTap = okeVar;
        oke okeVar2 = new oke(RtspHeaders.Names.SCALE, 1);
        Scale = okeVar2;
        oke okeVar3 = new oke("ScaleQuickZoom", 2);
        ScaleQuickZoom = okeVar3;
        oke okeVar4 = new oke("Shove", 3);
        Shove = okeVar4;
        b = new oke[]{okeVar, okeVar2, okeVar3, okeVar4};
    }

    public static oke valueOf(String str) {
        return (oke) Enum.valueOf(oke.class, str);
    }

    public static oke[] values() {
        return (oke[]) b.clone();
    }
}
