package io.ktor.client.plugins.cache.storage;

import defpackage.io6;
import defpackage.pi9;
import defpackage.yn8;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljava/io/File;", "directory", "Lio6;", "dispatcher", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "FileStorage", "(Ljava/io/File;Lio6;)Lio/ktor/client/plugins/cache/storage/CacheStorage;", "ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FileCacheStorageKt {
    public static final CacheStorage FileStorage(File file, io6 io6Var) {
        file.getClass();
        io6Var.getClass();
        return new CachingCacheStorage(new FileCacheStorage(file, io6Var));
    }

    public static CacheStorage FileStorage$default(File file, io6 io6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            pi9 pi9Var = pi9.a;
            io6Var = yn8.b;
        }
        return FileStorage(file, io6Var);
    }
}
