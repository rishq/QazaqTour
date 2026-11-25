package defpackage;

import com.google.gson.annotations.SerializedName;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lxa;", "", "Distance", "ElevationGain", "Time", "Month", "String", "stats-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class xa {

    @SerializedName("distance")
    public static final xa Distance;

    @SerializedName("elevationGain")
    public static final xa ElevationGain;

    @SerializedName("month")
    public static final xa Month;

    @SerializedName("string")
    public static final xa String;

    @SerializedName(RtspHeaders.Values.TIME)
    public static final xa Time;
    public static final /* synthetic */ xa[] b;
    public static final /* synthetic */ yra c;

    static {
        xa xaVar = new xa("Distance", 0);
        Distance = xaVar;
        xa xaVar2 = new xa("ElevationGain", 1);
        ElevationGain = xaVar2;
        xa xaVar3 = new xa("Time", 2);
        Time = xaVar3;
        xa xaVar4 = new xa("Month", 3);
        Month = xaVar4;
        xa xaVar5 = new xa("String", 4);
        String = xaVar5;
        xa[] xaVarArr = {xaVar, xaVar2, xaVar3, xaVar4, xaVar5};
        b = xaVarArr;
        c = new yra(xaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xa valueOf(String str) {
        return (xa) Enum.valueOf(xa.class, str);
    }

    public static xa[] values() {
        return (xa[]) b.clone();
    }
}
