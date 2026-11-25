package io.ktor.client.plugins.cache.storage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.hzg;
import defpackage.k530;
import defpackage.pf8;
import defpackage.sjk;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.http.Url;
import io.ktor.util.collections.ConcurrentMap;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0014R&\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00110\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016¨\u0006\u0017"}, d2 = {"Lio/ktor/client/plugins/cache/storage/CachingCacheStorage;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "delegate", "<init>", "(Lio/ktor/client/plugins/cache/storage/CacheStorage;)V", "Lio/ktor/http/Url;", RtspHeaders.Values.URL, "Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "data", "", "store", "(Lio/ktor/http/Url;Lio/ktor/client/plugins/cache/storage/CachedResponseData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "varyKeys", "find", "(Lio/ktor/http/Url;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "findAll", "(Lio/ktor/http/Url;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "Lio/ktor/util/collections/ConcurrentMap;", "Lio/ktor/util/collections/ConcurrentMap;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CachingCacheStorage implements CacheStorage {
    private final CacheStorage delegate;
    private final ConcurrentMap<Url, Set<CachedResponseData>> store;

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.CachingCacheStorage$find$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.cache.storage.CachingCacheStorage", f = "FileCacheStorage.kt", l = {46}, m = "find")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return CachingCacheStorage.this.find(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.CachingCacheStorage$findAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.cache.storage.CachingCacheStorage", f = "FileCacheStorage.kt", l = {SyslogConstants.LOG_NEWS}, m = "findAll")
    public static final class C03301 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03301(Continuation<? super C03301> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return CachingCacheStorage.this.findAll(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.CachingCacheStorage$store$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.cache.storage.CachingCacheStorage", f = "FileCacheStorage.kt", l = {40, 41}, m = "store")
    public static final class C03311 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03311(Continuation<? super C03311> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return CachingCacheStorage.this.store(null, null, this);
        }
    }

    public CachingCacheStorage(CacheStorage cacheStorage) {
        cacheStorage.getClass();
        this.delegate = cacheStorage;
        this.store = new ConcurrentMap<>(0, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:1: B:28:0x0091->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public Object find(Url url, Map<String, String> map, Continuation<? super CachedResponseData> continuation) {
        AnonymousClass1 anonymousClass1;
        Map<String, String> map2;
        Map map3;
        Url url2;
        CachedResponseData cachedResponseData;
        Iterator<Map.Entry<String, String>> it;
        Map.Entry<String, String> next;
        String key;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass1.label = i - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            hzg.W(obj);
            if (!this.store.containsKey(url)) {
                ConcurrentMap<Url, Set<CachedResponseData>> concurrentMap = this.store;
                CacheStorage cacheStorage = this.delegate;
                anonymousClass1.L$0 = url;
                anonymousClass1.L$1 = map;
                anonymousClass1.L$2 = concurrentMap;
                anonymousClass1.L$3 = url;
                anonymousClass1.label = 1;
                Object objFindAll = cacheStorage.findAll(url, anonymousClass1);
                if (objFindAll == vo6Var) {
                    return vo6Var;
                }
                map2 = map;
                map3 = concurrentMap;
                obj = objFindAll;
                url2 = url;
            }
            for (Object obj2 : (Set) sjk.c(url, this.store)) {
                cachedResponseData = (CachedResponseData) obj2;
                if (map.isEmpty()) {
                    it = map.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            key = next.getKey();
                            if (!Intrinsics.f(cachedResponseData.getVaryKeys().get(key), next.getValue())) {
                            }
                        }
                    }
                }
                if (map.size() == cachedResponseData.getVaryKeys().size()) {
                    return obj2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        url = (Url) anonymousClass1.L$3;
        map3 = (Map) anonymousClass1.L$2;
        map2 = (Map) anonymousClass1.L$1;
        url2 = (Url) anonymousClass1.L$0;
        hzg.W(obj);
        map3.put(url, obj);
        url = url2;
        map = map2;
        while (r5.hasNext()) {
            cachedResponseData = (CachedResponseData) obj2;
            if (map.isEmpty()) {
                it = map.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        key = next.getKey();
                        if (!Intrinsics.f(cachedResponseData.getVaryKeys().get(key), next.getValue())) {
                        }
                    }
                }
            }
            if (map.size() == cachedResponseData.getVaryKeys().size()) {
                return obj2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public Object findAll(Url url, Continuation<? super Set<CachedResponseData>> continuation) {
        C03301 c03301;
        Map map;
        Url url2;
        if (continuation instanceof C03301) {
            c03301 = (C03301) continuation;
            int i = c03301.label;
            if ((i & Level.ALL_INT) != 0) {
                c03301.label = i - Level.ALL_INT;
            } else {
                c03301 = new C03301(continuation);
            }
        } else {
            c03301 = new C03301(continuation);
        }
        Object obj = c03301.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03301.label;
        if (i2 == 0) {
            hzg.W(obj);
            if (!this.store.containsKey(url)) {
                ConcurrentMap<Url, Set<CachedResponseData>> concurrentMap = this.store;
                CacheStorage cacheStorage = this.delegate;
                c03301.L$0 = url;
                c03301.L$1 = concurrentMap;
                c03301.L$2 = url;
                c03301.label = 1;
                Object objFindAll = cacheStorage.findAll(url, c03301);
                if (objFindAll == vo6Var) {
                    return vo6Var;
                }
                map = concurrentMap;
                obj = objFindAll;
                url2 = url;
            }
            return sjk.c(url, this.store);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        url = (Url) c03301.L$2;
        map = (Map) c03301.L$1;
        url2 = (Url) c03301.L$0;
        hzg.W(obj);
        map.put(url, obj);
        url = url2;
        return sjk.c(url, this.store);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public Object store(Url url, CachedResponseData cachedResponseData, Continuation<? super Unit> continuation) {
        C03311 c03311;
        Url url2;
        Map map;
        if (continuation instanceof C03311) {
            c03311 = (C03311) continuation;
            int i = c03311.label;
            if ((i & Level.ALL_INT) != 0) {
                c03311.label = i - Level.ALL_INT;
            } else {
                c03311 = new C03311(continuation);
            }
        } else {
            c03311 = new C03311(continuation);
        }
        Object objFindAll = c03311.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03311.label;
        if (i2 == 0) {
            hzg.W(objFindAll);
            CacheStorage cacheStorage = this.delegate;
            c03311.L$0 = url;
            c03311.label = 1;
            if (cacheStorage.store(url, cachedResponseData, c03311) != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            url = (Url) c03311.L$0;
            hzg.W(objFindAll);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            url2 = (Url) c03311.L$1;
            map = (Map) c03311.L$0;
            hzg.W(objFindAll);
        }
        map.put(url2, objFindAll);
        return Unit.a;
        ConcurrentMap<Url, Set<CachedResponseData>> concurrentMap = this.store;
        CacheStorage cacheStorage2 = this.delegate;
        c03311.L$0 = concurrentMap;
        c03311.L$1 = url;
        c03311.label = 2;
        objFindAll = cacheStorage2.findAll(url, c03311);
        if (objFindAll != vo6Var) {
            url2 = url;
            map = concurrentMap;
            map.put(url2, objFindAll);
            return Unit.a;
        }
        return vo6Var;
    }
}
