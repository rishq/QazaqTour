package io.ktor.server.http.content;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import defpackage.ceh;
import defpackage.cps;
import defpackage.exq;
import defpackage.fgh;
import defpackage.fxq;
import defpackage.hzg;
import defpackage.jz4;
import defpackage.k530;
import defpackage.lwx;
import defpackage.mgh;
import defpackage.ow;
import defpackage.p1d;
import defpackage.pf8;
import defpackage.rz4;
import defpackage.tos;
import defpackage.vo6;
import defpackage.wbl;
import defpackage.y3e;
import defpackage.y9a;
import defpackage.yk6;
import defpackage.zlv;
import io.ktor.http.ContentType;
import io.ktor.http.FileContentTypeJvmKt;
import io.ktor.http.FileContentTypeKt;
import io.ktor.http.HeaderValue;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.routing.Route;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KTypeProjection;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aK\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u000e\u001a]\u0010\u0007\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0000¢\u0006\u0004\b\u0007\u0010\u0019\u001a\u008a\u0001\u0010\"\u001a\u00020\u001f*\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00002\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00160\u00142\u001a\b\u0002\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00020\u00142*\b\u0002\u0010!\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0006\u0012\u0004\u0018\u00010 0\u001dH\u0080@¢\u0006\u0004\b\"\u0010#\u001a\u0092\u0001\u0010%\u001a\u00020\u001f*\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00160\u00142\u001a\b\u0002\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00020\u00142*\b\u0002\u0010!\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0006\u0012\u0004\u0018\u00010 0\u001dH\u0080@¢\u0006\u0004\b%\u0010&\u001aª\u0001\u0010+\u001a\u00020\u001f*\u00020\u000f2\u0006\u0010'\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u001a\b\u0002\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00020\u00142*\b\u0002\u0010(\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0006\u0012\u0004\u0018\u00010 0\u001d2\u0014\b\u0002\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020)0\u0014H\u0080@¢\u0006\u0004\b+\u0010,\"&\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\" \u00105\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002*\u0002028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Ljava/io/File;", Action.FILE_ATTRIBUTE, "", "Lio/ktor/http/HeaderValue;", "acceptEncoding", "Lio/ktor/server/http/content/CompressedFileType;", "compressedTypes", "bestCompressionFit", "(Ljava/io/File;Ljava/util/List;Ljava/util/List;)Lio/ktor/server/http/content/CompressedFileType;", "Lio/ktor/server/http/content/FileSystemPaths;", "fileSystem", "Ljava/nio/file/Path;", "path", "Lkotlin/Pair;", "(Lio/ktor/server/http/content/FileSystemPaths;Ljava/nio/file/Path;Ljava/util/List;Ljava/util/List;)Lkotlin/Pair;", "Lio/ktor/server/application/ApplicationCall;", "call", "", "resource", "packageName", "Lkotlin/Function1;", "Ljava/net/URL;", "Lio/ktor/http/ContentType;", "contentType", "Lio/ktor/server/http/content/CompressedResource;", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/http/content/CompressedResource;", "requestedFile", "Lio/ktor/http/CacheControl;", "cacheControl", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "", "modify", "respondStaticFile", "(Lio/ktor/server/application/ApplicationCall;Ljava/io/File;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly3e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestedPath", "respondStaticPath", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/server/http/content/FileSystemPaths;Ljava/nio/file/Path;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly3e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestedResource", "modifier", "", "exclude", "respondStaticResource", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly3e;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/util/AttributeKey;", "compressedKey", "Lio/ktor/util/AttributeKey;", "getCompressedKey", "()Lio/ktor/util/AttributeKey;", "Lio/ktor/server/routing/Route;", "getStaticContentEncodedTypes", "(Lio/ktor/server/routing/Route;)Ljava/util/List;", "staticContentEncodedTypes", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PreCompressedKt {
    private static final AttributeKey<List<CompressedFileType>> compressedKey;

    /* JADX INFO: renamed from: io.ktor.server.http.content.PreCompressedKt$respondStaticFile$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.PreCompressedKt", f = "PreCompressed.kt", l = {130, 228, 142, 248}, m = "respondStaticFile")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return PreCompressedKt.respondStaticFile(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.PreCompressedKt$respondStaticFile$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Ljava/io/File;", "Lio/ktor/server/application/ApplicationCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.PreCompressedKt$respondStaticFile$4", f = "PreCompressed.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends lwx implements y3e {
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(File file, ApplicationCall applicationCall, Continuation<? super Unit> continuation) {
            return new AnonymousClass4(continuation).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                hzg.W(obj);
                return Unit.a;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.PreCompressedKt$respondStaticPath$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.PreCompressedKt", f = "PreCompressed.kt", l = {162, 228, 170, 248}, m = "respondStaticPath")
    public static final class C04151 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C04151(Continuation<? super C04151> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return PreCompressedKt.respondStaticPath(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.PreCompressedKt$respondStaticPath$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Ljava/nio/file/Path;", "Lio/ktor/server/application/ApplicationCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.PreCompressedKt$respondStaticPath$4", f = "PreCompressed.kt", l = {}, m = "invokeSuspend")
    public static final class C04164 extends lwx implements y3e {
        int label;

        public C04164(Continuation<? super C04164> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(Path path, ApplicationCall applicationCall, Continuation<? super Unit> continuation) {
            return new C04164(continuation).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                hzg.W(obj);
                return Unit.a;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.PreCompressedKt$respondStaticResource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.PreCompressedKt", f = "PreCompressed.kt", l = {228, 206, 248, 268, 223, 288}, m = "respondStaticResource")
    public static final class C04171 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04171(Continuation<? super C04171> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return PreCompressedKt.respondStaticResource(null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.PreCompressedKt$respondStaticResource$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Ljava/net/URL;", "Lio/ktor/server/application/ApplicationCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.PreCompressedKt$respondStaticResource$4", f = "PreCompressed.kt", l = {}, m = "invokeSuspend")
    public static final class C04184 extends lwx implements y3e {
        int label;

        public C04184(Continuation<? super C04184> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(URL url, ApplicationCall applicationCall, Continuation<? super Unit> continuation) {
            return new C04184(continuation).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                hzg.W(obj);
                return Unit.a;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    static {
        fgh fghVarC;
        ceh cehVarB = tos.a.b(List.class);
        try {
            mgh mghVar = KTypeProjection.c;
            fgh fghVarB = tos.b(CompressedFileType.class);
            mghVar.getClass();
            fghVarC = tos.c(List.class, mgh.a(fghVarB));
        } catch (Throwable unused) {
            fghVarC = null;
        }
        compressedKey = new AttributeKey<>("StaticContentCompressed", new TypeInfo(cehVarB, fghVarC));
    }

    public static final Pair<Path, CompressedFileType> bestCompressionFit(FileSystemPaths fileSystemPaths, Path path, List<HeaderValue> list, List<? extends CompressedFileType> list2) {
        fileSystemPaths.getClass();
        path.getClass();
        list.getClass();
        List<HeaderValue> list3 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((HeaderValue) it.next()).getValue());
        }
        Set setQ0 = CollectionsKt.Q0(arrayList);
        Object obj = null;
        if (list2 == null) {
            return null;
        }
        ArrayList<CompressedFileType> arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (setQ0.contains(((CompressedFileType) obj2).getEncoding())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        for (CompressedFileType compressedFileType : arrayList2) {
            arrayList3.add(new Pair(fileSystemPaths.getPath(path.toString() + CoreConstants.DOT + compressedFileType.getExtension(), new String[0]), compressedFileType));
        }
        for (Object obj3 : arrayList3) {
            if (Files.exists((Path) ((Pair) obj3).b, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                obj = obj3;
                break;
            }
        }
        return (Pair) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CompressedResource bestCompressionFit$lambda$10(String str, ApplicationCall applicationCall, String str2, Function1 function1, CompressedFileType compressedFileType) {
        compressedFileType.getClass();
        String str3 = str + CoreConstants.DOT + compressedFileType.getExtension();
        Pair pairResolveResource$default = StaticContentResolutionKt.resolveResource$default(applicationCall.getApplication(), str3, str2, (ClassLoader) null, new fxq(str3, str, function1, (byte) 0), 4, (Object) null);
        if (pairResolveResource$default == null) {
            return null;
        }
        return new CompressedResource((URL) pairResolveResource$default.b, (OutgoingContent.ReadChannelContent) pairResolveResource$default.c, compressedFileType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentType bestCompressionFit$lambda$10$lambda$9(String str, String str2, Function1 function1, URL url) {
        url.getClass();
        String path = url.getPath();
        path.getClass();
        cps cpsVar = Regex.c;
        String str3 = File.separator;
        str3.getClass();
        String strL0 = StringsKt.l0(str, str3, str);
        cpsVar.getClass();
        String strQuoteReplacement = Matcher.quoteReplacement(strL0);
        strQuoteReplacement.getClass();
        return (ContentType) function1.invoke(new URL(url.getProtocol(), url.getHost(), url.getPort(), new Regex(strQuoteReplacement.concat("$")).replace(path, StringsKt.l0(str2, str3, str2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bestCompressionFit$lambda$8(Set set, CompressedFileType compressedFileType) {
        compressedFileType.getClass();
        return set.contains(compressedFileType.getEncoding());
    }

    public static final AttributeKey<List<CompressedFileType>> getCompressedKey() {
        return compressedKey;
    }

    public static final List<CompressedFileType> getStaticContentEncodedTypes(Route route) {
        route.getClass();
        List<CompressedFileType> list = (List) route.getAttributes().getOrNull(compressedKey);
        if (list != null) {
            return list;
        }
        Route parent = route.getParent();
        if (parent != null) {
            return getStaticContentEncodedTypes(parent);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0107, code lost:
    
        if (r0.respond(r3, r4, r5) == r6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01c4, code lost:
    
        if (r0.respond(r1, r4, r5) == r6) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object respondStaticFile(io.ktor.server.application.ApplicationCall r20, java.io.File r21, java.util.List<? extends io.ktor.server.http.content.CompressedFileType> r22, kotlin.jvm.functions.Function1<? super java.io.File, io.ktor.http.ContentType> r23, kotlin.jvm.functions.Function1<? super java.io.File, ? extends java.util.List<? extends io.ktor.http.CacheControl>> r24, defpackage.y3e r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instruction units count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.http.content.PreCompressedKt.respondStaticFile(io.ktor.server.application.ApplicationCall, java.io.File, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, y3e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object respondStaticFile$default(ApplicationCall applicationCall, File file, List list, Function1 function1, Function1 function2, y3e y3eVar, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new exq((byte) 6);
        }
        Function1 function3 = function1;
        if ((i & 8) != 0) {
            function2 = new exq((byte) 7);
        }
        Function1 function4 = function2;
        if ((i & 16) != 0) {
            y3eVar = new AnonymousClass4(null);
        }
        return respondStaticFile(applicationCall, file, list, function3, function4, y3eVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentType respondStaticFile$lambda$11(File file) {
        file.getClass();
        return FileContentTypeJvmKt.defaultForFile(ContentType.INSTANCE, file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List respondStaticFile$lambda$12(File file) {
        file.getClass();
        return y9a.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x010f, code lost:
    
        if (r0.respond(r3, r4, r5) == r6) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x017d, code lost:
    
        if (r0.respond(r1, r4, r5) == r6) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object respondStaticPath(io.ktor.server.application.ApplicationCall r20, io.ktor.server.http.content.FileSystemPaths r21, java.nio.file.Path r22, java.util.List<? extends io.ktor.server.http.content.CompressedFileType> r23, kotlin.jvm.functions.Function1<? super java.nio.file.Path, io.ktor.http.ContentType> r24, kotlin.jvm.functions.Function1<? super java.nio.file.Path, ? extends java.util.List<? extends io.ktor.http.CacheControl>> r25, defpackage.y3e r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.http.content.PreCompressedKt.respondStaticPath(io.ktor.server.application.ApplicationCall, io.ktor.server.http.content.FileSystemPaths, java.nio.file.Path, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, y3e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object respondStaticPath$default(ApplicationCall applicationCall, FileSystemPaths fileSystemPaths, Path path, List list, Function1 function1, Function1 function2, y3e y3eVar, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = new exq((byte) 1);
        }
        Function1 function3 = function1;
        if ((i & 16) != 0) {
            function2 = new exq((byte) 2);
        }
        return respondStaticPath(applicationCall, fileSystemPaths, path, list, function3, function2, (i & 32) != 0 ? new C04164(null) : y3eVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentType respondStaticPath$lambda$13(Path path) {
        path.getClass();
        return FileContentTypeJvmKt.defaultForPath(ContentType.INSTANCE, path);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List respondStaticPath$lambda$14(Path path) {
        path.getClass();
        return y9a.b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (r0.respond(r2, r1, r9) == r10) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0162, code lost:
    
        if (r0.respond(r2, r4, r9) == r10) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01a8, code lost:
    
        if (r0.respond(r2, r1, r9) == r10) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0203, code lost:
    
        if (r0.respond(r1, r4, r9) == r10) goto L74;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object respondStaticResource(io.ktor.server.application.ApplicationCall r19, java.lang.String r20, java.lang.String r21, java.util.List<? extends io.ktor.server.http.content.CompressedFileType> r22, kotlin.jvm.functions.Function1<? super java.net.URL, io.ktor.http.ContentType> r23, kotlin.jvm.functions.Function1<? super java.net.URL, ? extends java.util.List<? extends io.ktor.http.CacheControl>> r24, defpackage.y3e r25, kotlin.jvm.functions.Function1<? super java.net.URL, java.lang.Boolean> r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.http.content.PreCompressedKt.respondStaticResource(io.ktor.server.application.ApplicationCall, java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, y3e, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object respondStaticResource$default(ApplicationCall applicationCall, String str, String str2, List list, Function1 function1, Function1 function2, y3e y3eVar, Function1 function3, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = new exq((byte) 3);
        }
        return respondStaticResource(applicationCall, str, str2, list, function1, (i & 16) != 0 ? new exq((byte) 4) : function2, (i & 32) != 0 ? new C04184(null) : y3eVar, (i & 64) != 0 ? new exq((byte) 5) : function3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentType respondStaticResource$lambda$15(URL url) {
        url.getClass();
        ContentType.Companion companion = ContentType.INSTANCE;
        String path = url.getPath();
        path.getClass();
        return FileContentTypeKt.defaultForFileExtension(companion, StaticContentResolutionKt.extension(path));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List respondStaticResource$lambda$16(URL url) {
        url.getClass();
        return y9a.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean respondStaticResource$lambda$17(URL url) {
        url.getClass();
        return false;
    }

    public static final CompressedFileType bestCompressionFit(File file, List<HeaderValue> list, List<? extends CompressedFileType> list2) {
        file.getClass();
        list.getClass();
        List<HeaderValue> list3 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((HeaderValue) it.next()).getValue());
        }
        Set setQ0 = CollectionsKt.Q0(arrayList);
        Object obj = null;
        if (list2 == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (setQ0.contains(((CompressedFileType) obj2).getEncoding())) {
                arrayList2.add(obj2);
            }
        }
        for (Object obj3 : arrayList2) {
            if (new File(file.getAbsolutePath() + CoreConstants.DOT + ((CompressedFileType) obj3).getExtension()).isFile()) {
                obj = obj3;
                break;
            }
        }
        return (CompressedFileType) obj;
    }

    public static final CompressedResource bestCompressionFit(ApplicationCall applicationCall, String str, String str2, List<HeaderValue> list, List<? extends CompressedFileType> list2, Function1<? super URL, ContentType> function1) {
        applicationCall.getClass();
        str.getClass();
        list.getClass();
        function1.getClass();
        List<HeaderValue> list3 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((HeaderValue) it.next()).getValue());
        }
        Set setQ0 = CollectionsKt.Q0(arrayList);
        if (list2 != null) {
            return (CompressedResource) zlv.j(zlv.p(new p1d(new rz4(list2, (byte) 0), true, new ow(setQ0, (byte) 4)), new wbl(str, applicationCall, str2, function1, (byte) 8)));
        }
        return null;
    }
}
