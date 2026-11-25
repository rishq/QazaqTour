package io.ktor.server.http.content;

import defpackage.dep;
import defpackage.qhv;
import io.ktor.server.http.content.SPAConfig;
import io.ktor.server.http.content.SinglePageApplicationKt;
import io.ktor.server.http.content.StaticContentConfig;
import io.ktor.server.routing.Route;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a,\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\u000b\u001a\u00020\u0003*\u00020\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000e\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0019\u0010\u0011\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u000f\u001a\u0019\u0010\u0012\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u000f\u001a\u0019\u0010\u0013\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lio/ktor/server/routing/Route;", "Lkotlin/Function1;", "Lio/ktor/server/http/content/SPAConfig;", "", "Lr5c;", "configBuilder", "singlePageApplication", "(Lio/ktor/server/routing/Route;Lkotlin/jvm/functions/Function1;)V", "", "", "block", "ignoreFiles", "(Lio/ktor/server/http/content/SPAConfig;Lkotlin/jvm/functions/Function1;)V", "filesPath", "angular", "(Lio/ktor/server/http/content/SPAConfig;Ljava/lang/String;)V", "react", "vue", "ember", "backbone", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SinglePageApplicationKt {
    public static final void angular(SPAConfig sPAConfig, String str) {
        sPAConfig.getClass();
        str.getClass();
        sPAConfig.setFilesPath(str);
    }

    public static final void backbone(SPAConfig sPAConfig, String str) {
        sPAConfig.getClass();
        str.getClass();
        sPAConfig.setFilesPath(str);
    }

    public static final void ember(SPAConfig sPAConfig, String str) {
        sPAConfig.getClass();
        str.getClass();
        sPAConfig.setFilesPath(str);
    }

    public static final void ignoreFiles(SPAConfig sPAConfig, Function1<? super String, Boolean> function1) {
        sPAConfig.getClass();
        function1.getClass();
        sPAConfig.getIgnoredFiles$ktor_server_core().add(function1);
    }

    public static final void react(SPAConfig sPAConfig, String str) {
        sPAConfig.getClass();
        str.getClass();
        sPAConfig.setFilesPath(str);
    }

    public static final void singlePageApplication(Route route, Function1<? super SPAConfig, Unit> function1) {
        route.getClass();
        function1.getClass();
        final SPAConfig sPAConfig = new SPAConfig(null, null, null, false, null, 31, null);
        function1.invoke(sPAConfig);
        if (sPAConfig.getUseResources()) {
            final byte b = 0;
            StaticContentKt.staticResources(route, sPAConfig.getApplicationRoute(), sPAConfig.getFilesPath(), sPAConfig.getDefaultPage(), new Function1() { // from class: jfw
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b2 = b;
                    SPAConfig sPAConfig2 = sPAConfig;
                    StaticContentConfig staticContentConfig = (StaticContentConfig) obj;
                    switch (b2) {
                        case 0:
                            return SinglePageApplicationKt.singlePageApplication$lambda$3(sPAConfig2, staticContentConfig);
                        default:
                            return SinglePageApplicationKt.singlePageApplication$lambda$6(sPAConfig2, staticContentConfig);
                    }
                }
            });
        } else {
            final byte b2 = 1;
            StaticContentKt.staticFiles(route, sPAConfig.getApplicationRoute(), new File(sPAConfig.getFilesPath()), sPAConfig.getDefaultPage(), new Function1() { // from class: jfw
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b3 = b2;
                    SPAConfig sPAConfig2 = sPAConfig;
                    StaticContentConfig staticContentConfig = (StaticContentConfig) obj;
                    switch (b3) {
                        case 0:
                            return SinglePageApplicationKt.singlePageApplication$lambda$3(sPAConfig2, staticContentConfig);
                        default:
                            return SinglePageApplicationKt.singlePageApplication$lambda$6(sPAConfig2, staticContentConfig);
                    }
                }
            });
        }
    }

    public static /* synthetic */ void singlePageApplication$default(Route route, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new qhv((byte) 25);
        }
        singlePageApplication(route, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit singlePageApplication$lambda$0(SPAConfig sPAConfig) {
        sPAConfig.getClass();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit singlePageApplication$lambda$3(SPAConfig sPAConfig, StaticContentConfig staticContentConfig) {
        staticContentConfig.getClass();
        staticContentConfig.m501default(sPAConfig.getDefaultPage());
        Iterator<T> it = sPAConfig.getIgnoredFiles$ktor_server_core().iterator();
        while (it.hasNext()) {
            staticContentConfig.exclude(new dep((Function1) it.next(), (byte) 24));
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean singlePageApplication$lambda$3$lambda$2$lambda$1(Function1 function1, URL url) {
        url.getClass();
        String path = url.getPath();
        path.getClass();
        return ((Boolean) function1.invoke(path)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit singlePageApplication$lambda$6(SPAConfig sPAConfig, StaticContentConfig staticContentConfig) {
        staticContentConfig.getClass();
        staticContentConfig.m501default(sPAConfig.getDefaultPage());
        Iterator<T> it = sPAConfig.getIgnoredFiles$ktor_server_core().iterator();
        while (it.hasNext()) {
            staticContentConfig.exclude(new dep((Function1) it.next(), (byte) 23));
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean singlePageApplication$lambda$6$lambda$5$lambda$4(Function1 function1, File file) {
        file.getClass();
        String path = file.getPath();
        path.getClass();
        return ((Boolean) function1.invoke(path)).booleanValue();
    }

    public static final void vue(SPAConfig sPAConfig, String str) {
        sPAConfig.getClass();
        str.getClass();
        sPAConfig.setFilesPath(str);
    }
}
