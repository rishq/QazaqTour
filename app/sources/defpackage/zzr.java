package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0007J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\nH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lzzr;", "", "", RtspHeaders.Values.URL, "Lddw;", "Lyzr;", "getReactionsByUrl", "(Ljava/lang/String;)Lddw;", "Luzr;", "removeReactionByUrl", "Lt6t;", "requestBody", "addReactionByUrl", "(Ljava/lang/String;Lt6t;)Lddw;", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface zzr {
    @lro
    ddw<uzr> addReactionByUrl(@zp10 String url, @sf3 t6t requestBody);

    @c6e
    ddw<yzr> getReactionsByUrl(@zp10 String url);

    @cx7
    ddw<uzr> removeReactionByUrl(@zp10 String url);
}
