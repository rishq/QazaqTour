package io.ktor.client.plugins.cache.storage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import defpackage.al6;
import defpackage.hzg;
import defpackage.io6;
import defpackage.k530;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.lza;
import defpackage.mil;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.vbh;
import defpackage.vo6;
import defpackage.yk6;
import defpackage.yn8;
import io.ktor.client.plugins.cache.HttpCacheKt;
import io.ktor.http.Url;
import io.ktor.util.CryptoKt;
import io.ktor.util.collections.ConcurrentMap;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.jvm.javaio.WritingKt;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u0006\u0010\r\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0012\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0012\u0010\u001bJ\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u0015\u0010\u001dJ \u0010\u001f\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u001f\u0010 J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b!\u0010\"J.\u0010%\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0#H\u0096@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lio/ktor/client/plugins/cache/storage/FileCacheStorage;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "Ljava/io/File;", "directory", "Lio6;", "dispatcher", "<init>", "(Ljava/io/File;Lio6;)V", "Lio/ktor/http/Url;", RtspHeaders.Values.URL, "", Action.KEY_ATTRIBUTE, "(Lio/ktor/http/Url;)Ljava/lang/String;", "urlHex", "", "Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "caches", "", "writeCache", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "readCache", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteChannel;", AppsFlyerProperties.CHANNEL, "cache", "", "(Lio/ktor/utils/io/ByteChannel;Lio/ktor/client/plugins/cache/storage/CachedResponseData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data", "store", "(Lio/ktor/http/Url;Lio/ktor/client/plugins/cache/storage/CachedResponseData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findAll", "(Lio/ktor/http/Url;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "varyKeys", "find", "(Lio/ktor/http/Url;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "Lio6;", "Lio/ktor/util/collections/ConcurrentMap;", "Lmil;", "mutexes", "Lio/ktor/util/collections/ConcurrentMap;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class FileCacheStorage implements CacheStorage {
    private final File directory;
    private final io6 dispatcher;
    private final ConcurrentMap<String, mil> mutexes;

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$find$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", l = {84}, m = "find")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return FileCacheStorage.this.find(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$findAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", l = {SyslogConstants.LOG_AUTHPRIV}, m = "findAll")
    public static final class C03321 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public C03321(Continuation<? super C03321> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return FileCacheStorage.this.findAll(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", l = {204, 122, 125, ModuleDescriptor.MODULE_VERSION}, m = "readCache")
    public static final class C03331 extends yk6 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C03331(Continuation<? super C03331> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return FileCacheStorage.this.readCache((String) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", l = {161, 162, 162, 163, 164, 167, SyslogConstants.LOG_LOCAL5, 171, 172, 173, 174, 177, 178, 182, SyslogConstants.LOG_LOCAL7}, m = "readCache")
    public static final class AnonymousClass3 extends yk6 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return FileCacheStorage.this.readCache((ByteReadChannel) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$store$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$store$2", f = "FileCacheStorage.kt", l = {75, 76}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ CachedResponseData $data;
        final /* synthetic */ Url $url;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Url url, CachedResponseData cachedResponseData, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = url;
            this.$data = cachedResponseData;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileCacheStorage.this.new AnonymousClass2(this.$url, this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
        
            if (r4.writeCache(r1, r10, r9) == r0) goto L21;
         */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L17
                if (r1 != r3) goto L11
                defpackage.hzg.W(r10)
                goto L76
            L11:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r9)
                return r2
            L17:
                java.lang.Object r1 = r9.L$0
                java.lang.String r1 = (java.lang.String) r1
                defpackage.hzg.W(r10)
                goto L37
            L1f:
                defpackage.hzg.W(r10)
                io.ktor.client.plugins.cache.storage.FileCacheStorage r10 = io.ktor.client.plugins.cache.storage.FileCacheStorage.this
                io.ktor.http.Url r1 = r9.$url
                java.lang.String r1 = io.ktor.client.plugins.cache.storage.FileCacheStorage.access$key(r10, r1)
                io.ktor.client.plugins.cache.storage.FileCacheStorage r10 = io.ktor.client.plugins.cache.storage.FileCacheStorage.this
                r9.L$0 = r1
                r9.label = r4
                java.lang.Object r10 = io.ktor.client.plugins.cache.storage.FileCacheStorage.access$readCache(r10, r1, r9)
                if (r10 != r0) goto L37
                goto L75
            L37:
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                io.ktor.client.plugins.cache.storage.CachedResponseData r4 = r9.$data
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.Iterator r10 = r10.iterator()
            L44:
                boolean r6 = r10.hasNext()
                if (r6 == 0) goto L63
                java.lang.Object r6 = r10.next()
                r7 = r6
                io.ktor.client.plugins.cache.storage.CachedResponseData r7 = (io.ktor.client.plugins.cache.storage.CachedResponseData) r7
                java.util.Map r7 = r7.getVaryKeys()
                java.util.Map r8 = r4.getVaryKeys()
                boolean r7 = kotlin.jvm.internal.Intrinsics.f(r7, r8)
                if (r7 != 0) goto L44
                r5.add(r6)
                goto L44
            L63:
                io.ktor.client.plugins.cache.storage.CachedResponseData r10 = r9.$data
                java.util.ArrayList r10 = kotlin.collections.CollectionsKt.t0(r5, r10)
                io.ktor.client.plugins.cache.storage.FileCacheStorage r4 = io.ktor.client.plugins.cache.storage.FileCacheStorage.this
                r9.L$0 = r2
                r9.label = r3
                java.lang.Object r9 = io.ktor.client.plugins.cache.storage.FileCacheStorage.access$writeCache(r4, r1, r10, r9)
                if (r9 != r0) goto L76
            L75:
                return r0
            L76:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCache$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCache$2", f = "FileCacheStorage.kt", l = {204, 105}, m = "invokeSuspend")
    public static final class C03342 extends lwx implements Function2<to6, Continuation<? super Object>, Object> {
        final /* synthetic */ List<CachedResponseData> $caches;
        final /* synthetic */ String $urlHex;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03342(String str, List<CachedResponseData> list, Continuation<? super C03342> continuation) {
            super(2, continuation);
            this.$urlHex = str;
            this.$caches = list;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03342 c03342 = FileCacheStorage.this.new C03342(this.$urlHex, this.$caches, continuation);
            c03342.L$0 = obj;
            return c03342;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<Object> continuation) {
            return ((C03342) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.io.OutputStream] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r1v9, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) throws Throwable {
            FileCacheStorage fileCacheStorage;
            String str;
            to6 to6Var;
            mil milVar;
            List<CachedResponseData> list;
            to6 to6Var2;
            ByteChannel byteChannel;
            BufferedOutputStream bufferedOutputStream;
            ?? r1;
            Object objCopyTo$default;
            mil milVar2;
            Throwable th;
            Object l;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            byte b = 1;
            DefaultConstructorMarker defaultConstructorMarker = null;
            try {
                try {
                    try {
                        try {
                            if (i == 0) {
                                hzg.W(obj);
                                to6 to6Var3 = (to6) this.L$0;
                                mil milVar3 = (mil) FileCacheStorage.this.mutexes.computeIfAbsent(this.$urlHex, new a(b));
                                fileCacheStorage = FileCacheStorage.this;
                                str = this.$urlHex;
                                List<CachedResponseData> list2 = this.$caches;
                                this.L$0 = to6Var3;
                                this.L$1 = milVar3;
                                this.L$2 = fileCacheStorage;
                                this.L$3 = str;
                                this.L$4 = list2;
                                this.label = 1;
                                if (milVar3.a(this) != vo6Var) {
                                    to6Var = to6Var3;
                                    milVar = milVar3;
                                    list = list2;
                                }
                                return vo6Var;
                            }
                            if (i != 1) {
                                if (i != 2) {
                                    k530.f("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                r1 = (Closeable) this.L$1;
                                milVar2 = (mil) this.L$0;
                                try {
                                    hzg.W(obj);
                                    objCopyTo$default = obj;
                                    r1 = r1;
                                    l = new Long(((Number) objCopyTo$default).longValue());
                                    try {
                                        vbh.o(r1, null);
                                    } catch (Exception e) {
                                        e = e;
                                        milVar = milVar2;
                                        HttpCacheKt.getLOGGER().trace("Exception during saving a cache to a file: " + lza.b(e));
                                        l = Unit.a;
                                        milVar2 = milVar;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        mil milVar4 = milVar2;
                                        milVar4.c(null);
                                        throw th;
                                    }
                                    milVar2.c(null);
                                    return l;
                                } catch (Throwable th3) {
                                    th = th3;
                                    milVar = milVar2;
                                    ?? r2 = r1;
                                    th = th;
                                    try {
                                        throw th;
                                    } catch (Throwable th4) {
                                        vbh.o(r2, th);
                                        throw th4;
                                    }
                                }
                            }
                            list = (List) this.L$4;
                            str = (String) this.L$3;
                            fileCacheStorage = (FileCacheStorage) this.L$2;
                            mil milVar5 = (mil) this.L$1;
                            to6 to6Var4 = (to6) this.L$0;
                            hzg.W(obj);
                            to6Var = to6Var4;
                            milVar = milVar5;
                            objCopyTo$default = WritingKt.copyTo$default(byteChannel, r1, 0L, this, 2, null);
                            if (objCopyTo$default != vo6Var) {
                                milVar2 = milVar;
                                r1 = r1;
                                l = new Long(((Number) objCopyTo$default).longValue());
                                vbh.o(r1, null);
                                milVar2.c(null);
                                return l;
                            }
                            return vo6Var;
                        } catch (Throwable th5) {
                            th = th5;
                            ?? r3 = r1;
                            th = th;
                            throw th;
                        }
                        ln1.f0(to6Var2, null, null, new FileCacheStorage$writeCache$2$1$1$1(byteChannel, list, fileCacheStorage, null), 3);
                        this.L$0 = milVar;
                        this.L$1 = bufferedOutputStream;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 2;
                        r1 = bufferedOutputStream;
                    } catch (Throwable th6) {
                        th = th6;
                        r1 = bufferedOutputStream;
                    }
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(fileCacheStorage.directory, str)), 8192);
                } catch (Exception e2) {
                    e = e2;
                    HttpCacheKt.getLOGGER().trace("Exception during saving a cache to a file: " + lza.b(e));
                    l = Unit.a;
                    milVar2 = milVar;
                    milVar2.c(null);
                    return l;
                }
                to6Var2 = to6Var;
                byteChannel = new ByteChannel(false, b, defaultConstructorMarker);
            } catch (Throwable th7) {
                th = th7;
            }
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCache$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", l = {138, 139, 140, 141, 143, 145, 146, 148, 149, 150, 151, 153, 154, 156, 157}, m = "writeCache")
    public static final class C03353 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C03353(Continuation<? super C03353> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return FileCacheStorage.this.writeCache((ByteChannel) null, (CachedResponseData) null, this);
        }
    }

    public FileCacheStorage(File file, io6 io6Var) {
        file.getClass();
        io6Var.getClass();
        this.directory = file;
        this.dispatcher = io6Var;
        this.mutexes = new ConcurrentMap<>(0, 1, null);
        file.mkdirs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String key(Url url) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(c.l(url.getUrlString()));
        bArrDigest.getClass();
        return CryptoKt.hex(bArrDigest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x0260  */
    /* JADX WARN: Code duplicated, block: B:39:0x027e  */
    /* JADX WARN: Code duplicated, block: B:43:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:49:0x02da  */
    /* JADX WARN: Code duplicated, block: B:52:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:56:0x0324  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0324 -> B:57:0x032b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x044a -> B:82:0x0455). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object readCache(io.ktor.utils.io.ByteReadChannel r28, kotlin.coroutines.Continuation<? super io.ktor.client.plugins.cache.storage.CachedResponseData> r29) {
        /*
            Method dump skipped, instruction units count: 1298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage.readCache(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x00e4 A[PHI: r12 r13
  0x00e4: PHI (r12v12 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
  (r12v9 io.ktor.client.plugins.cache.storage.CachedResponseData)
  (r12v15 io.ktor.client.plugins.cache.storage.CachedResponseData)
 binds: [B:41:0x0191, B:25:0x00d9] A[DONT_GENERATE, DONT_INLINE]
  0x00e4: PHI (r13v11 io.ktor.utils.io.ByteChannel) = (r13v8 io.ktor.utils.io.ByteChannel), (r13v14 io.ktor.utils.io.ByteChannel) binds: [B:41:0x0191, B:25:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x014a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0173 A[PHI: r12 r13
  0x0173: PHI (r12v9 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
  (r12v6 io.ktor.client.plugins.cache.storage.CachedResponseData)
  (r12v11 io.ktor.client.plugins.cache.storage.CachedResponseData)
 binds: [B:38:0x016f, B:27:0x00e8] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r13v8 io.ktor.utils.io.ByteChannel) = (r13v5 io.ktor.utils.io.ByteChannel), (r13v10 io.ktor.utils.io.ByteChannel) binds: [B:38:0x016f, B:27:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x01b6 A[PHI: r1 r11 r13
  0x01b6: PHI (r1v17 io.ktor.utils.io.ByteChannel) = (r1v10 io.ktor.utils.io.ByteChannel), (r1v16 io.ktor.utils.io.ByteChannel), (r1v19 io.ktor.utils.io.ByteChannel) binds: [B:46:0x01b2, B:53:0x020a, B:22:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x01b6: PHI (r11v20 java.util.Iterator<kotlin.Pair<java.lang.String, java.lang.String>>) = 
  (r11v17 java.util.Iterator<kotlin.Pair<java.lang.String, java.lang.String>>)
  (r11v19 java.util.Iterator<kotlin.Pair<java.lang.String, java.lang.String>>)
  (r11v24 java.util.Iterator<kotlin.Pair<java.lang.String, java.lang.String>>)
 binds: [B:46:0x01b2, B:53:0x020a, B:22:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x01b6: PHI (r13v22 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
  (r13v15 io.ktor.client.plugins.cache.storage.CachedResponseData)
  (r13v21 io.ktor.client.plugins.cache.storage.CachedResponseData)
  (r13v25 io.ktor.client.plugins.cache.storage.CachedResponseData)
 binds: [B:46:0x01b2, B:53:0x020a, B:22:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ec A[PHI: r1 r11 r12 r13
  0x01ec: PHI (r1v16 io.ktor.utils.io.ByteChannel) = (r1v15 io.ktor.utils.io.ByteChannel), (r1v17 io.ktor.utils.io.ByteChannel) binds: [B:23:0x00b0, B:50:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ec: PHI (r11v19 java.util.Iterator<kotlin.Pair<java.lang.String, java.lang.String>>) = 
  (r11v18 java.util.Iterator<kotlin.Pair<java.lang.String, java.lang.String>>)
  (r11v20 java.util.Iterator<kotlin.Pair<java.lang.String, java.lang.String>>)
 binds: [B:23:0x00b0, B:50:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ec: PHI (r12v21 java.lang.String) = (r12v20 java.lang.String), (r12v29 java.lang.String) binds: [B:23:0x00b0, B:50:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ec: PHI (r13v21 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
  (r13v20 io.ktor.client.plugins.cache.storage.CachedResponseData)
  (r13v22 io.ktor.client.plugins.cache.storage.CachedResponseData)
 binds: [B:23:0x00b0, B:50:0x01e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x020a -> B:47:0x01b6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x02d9 -> B:16:0x004e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object writeCache(io.ktor.utils.io.ByteChannel r12, io.ktor.client.plugins.cache.storage.CachedResponseData r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage.writeCache(io.ktor.utils.io.ByteChannel, io.ktor.client.plugins.cache.storage.CachedResponseData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public Object find(Url url, Map<String, String> map, Continuation<? super CachedResponseData> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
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
        Object cache = anonymousClass1.result;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            hzg.W(cache);
            String strKey = key(url);
            anonymousClass1.L$0 = map;
            anonymousClass1.label = 1;
            cache = readCache(strKey, anonymousClass1);
            if (cache == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = (Map) anonymousClass1.L$0;
            hzg.W(cache);
        }
        for (Object obj2 : (Set) cache) {
            CachedResponseData cachedResponseData = (CachedResponseData) obj2;
            if (!map.isEmpty()) {
                Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry<String, String> next = it.next();
                        String key = next.getKey();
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
    public Object findAll(Url url, Continuation<? super Set<CachedResponseData>> continuation) throws Throwable {
        C03321 c03321;
        if (continuation instanceof C03321) {
            c03321 = (C03321) continuation;
            int i = c03321.label;
            if ((i & Level.ALL_INT) != 0) {
                c03321.label = i - Level.ALL_INT;
            } else {
                c03321 = new C03321(continuation);
            }
        } else {
            c03321 = new C03321(continuation);
        }
        Object cache = c03321.result;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = c03321.label;
        if (i2 == 0) {
            hzg.W(cache);
            String strKey = key(url);
            c03321.label = 1;
            cache = readCache(strKey, c03321);
            if (cache == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(cache);
        }
        return CollectionsKt.Q0((Iterable) cache);
    }

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public Object store(Url url, CachedResponseData cachedResponseData, Continuation<? super Unit> continuation) {
        Object objK0 = ln1.K0(this.dispatcher, new AnonymousClass2(url, cachedResponseData, null), continuation);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FileCacheStorage(File file, io6 io6Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            pi9 pi9Var = pi9.a;
            io6Var = yn8.b;
        }
        this(file, io6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object writeCache(String str, List<CachedResponseData> list, Continuation<Object> continuation) {
        return al6.a0(new C03342(str, list, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x011d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:98:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [io.ktor.client.plugins.cache.storage.FileCacheStorage] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [mil] */
    /* JADX WARN: Type inference failed for: r2v5, types: [mil] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, mil] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [mil] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8, types: [mil] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x011d -> B:90:0x0121). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object readCache(java.lang.String r21, kotlin.coroutines.Continuation<? super java.util.Set<io.ktor.client.plugins.cache.storage.CachedResponseData>> r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage.readCache(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
