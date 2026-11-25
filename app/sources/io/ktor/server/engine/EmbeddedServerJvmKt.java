package io.ktor.server.engine;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.net.URL;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006*.\b\u0002\u0010\u000b\"\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n*:\b\u0002\u0010\u000e\"\u0019\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0002\b\n2\u0019\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0002\b\n¨\u0006\u000f"}, d2 = {"Ljava/net/URL;", RtspHeaders.Values.URL, "", "pattern", "", "checkUrlMatches", "(Ljava/net/URL;Ljava/lang/String;)Z", "Lkotlin/Function1;", "Lio/ktor/server/application/Application;", "", "Lr5c;", "ApplicationModule", "Lkotlin/Function2;", "Ljava/lang/ClassLoader;", "DynamicApplicationModule", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EmbeddedServerJvmKt {
    public static final boolean checkUrlMatches(URL url, String str) {
        url.getClass();
        str.getClass();
        String path = url.getPath();
        if (path == null) {
            return false;
        }
        char c = File.separatorChar;
        String strReplace = path.replace(c, '/');
        strReplace.getClass();
        String strReplace2 = str.replace(c, '/');
        strReplace2.getClass();
        return StringsKt.L(strReplace, strReplace2, true);
    }
}
