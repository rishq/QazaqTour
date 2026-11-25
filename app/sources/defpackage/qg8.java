package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qg8 {
    public static final qg8 AnalyticsEvents;
    public static final qg8 Bandwidth;
    public static final qg8 None;
    public static final /* synthetic */ qg8[] b;
    public static final /* synthetic */ yra c;

    static {
        qg8 qg8Var = new qg8("None", 0);
        None = qg8Var;
        qg8 qg8Var2 = new qg8("AnalyticsEvents", 1);
        AnalyticsEvents = qg8Var2;
        qg8 qg8Var3 = new qg8(RtspHeaders.Names.BANDWIDTH, 2);
        Bandwidth = qg8Var3;
        qg8[] qg8VarArr = {qg8Var, qg8Var2, qg8Var3};
        b = qg8VarArr;
        c = new yra(qg8VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qg8 valueOf(String str) {
        return (qg8) Enum.valueOf(qg8.class, str);
    }

    public static qg8[] values() {
        return (qg8[]) b.clone();
    }
}
