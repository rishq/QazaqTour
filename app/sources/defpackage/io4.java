package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class io4 {
    public static final io4 Image;
    public static final io4 Unsupported;
    public static final io4 Video;
    public static final /* synthetic */ io4[] b;
    public static final /* synthetic */ yra c;

    static {
        io4 io4Var = new io4("Image", 0);
        Image = io4Var;
        io4 io4Var2 = new io4("Video", 1);
        Video = io4Var2;
        io4 io4Var3 = new io4(RtspHeaders.Names.UNSUPPORTED, 2);
        Unsupported = io4Var3;
        io4[] io4VarArr = {io4Var, io4Var2, io4Var3};
        b = io4VarArr;
        c = new yra(io4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static io4 valueOf(String str) {
        return (io4) Enum.valueOf(io4.class, str);
    }

    public static io4[] values() {
        return (io4[]) b.clone();
    }
}
