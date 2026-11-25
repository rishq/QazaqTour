package io.ktor.server.config;

import defpackage.k530;
import defpackage.v39;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"", "Lio/ktor/server/config/ApplicationConfig;", "merge", "(Ljava/util/List;)Lio/ktor/server/config/ApplicationConfig;", "other", "mergeWith", "(Lio/ktor/server/config/ApplicationConfig;Lio/ktor/server/config/ApplicationConfig;)Lio/ktor/server/config/ApplicationConfig;", "withFallback", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MergedApplicationConfigKt {
    @v39
    public static final ApplicationConfig merge(List<? extends ApplicationConfig> list) {
        list.getClass();
        if (list.isEmpty()) {
            k530.l("List of configs can not be empty");
            return null;
        }
        Object objD0 = CollectionsKt.d0(list);
        if (!list.isEmpty()) {
            ListIterator<? extends ApplicationConfig> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                objD0 = withFallback(listIterator.previous(), (ApplicationConfig) objD0);
            }
        }
        return (ApplicationConfig) objD0;
    }

    public static final ApplicationConfig mergeWith(ApplicationConfig applicationConfig, ApplicationConfig applicationConfig2) {
        applicationConfig.getClass();
        applicationConfig2.getClass();
        return new MergedApplicationConfig(applicationConfig2, applicationConfig);
    }

    public static final ApplicationConfig withFallback(ApplicationConfig applicationConfig, ApplicationConfig applicationConfig2) {
        applicationConfig.getClass();
        applicationConfig2.getClass();
        return new MergedApplicationConfig(applicationConfig, applicationConfig2);
    }
}
