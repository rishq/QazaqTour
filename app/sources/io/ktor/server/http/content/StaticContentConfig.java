package io.ktor.server.http.content;

import defpackage.fbu;
import defpackage.i4g;
import defpackage.k530;
import defpackage.mdw;
import defpackage.o0x;
import defpackage.tos;
import defpackage.w52;
import defpackage.y3e;
import defpackage.y9a;
import io.ktor.http.CacheControl;
import io.ktor.http.ContentType;
import io.ktor.http.FileContentTypeJvmKt;
import io.ktor.http.FileContentTypeKt;
import java.io.File;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b%\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\b2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\b2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0010¢\u0006\u0004\b\u0017\u0010\u0014J7\u0010\u001b\u001a\u00020\b2(\u0010\u0012\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d0\u0010¢\u0006\u0004\b\u001e\u0010\u0014J!\u0010\u001f\u001a\u00020\b2\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u0005\"\u00020\f¢\u0006\u0004\b\u001f\u0010 R \u0010!\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R.\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0014R4\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\"\u001a\u0004\b&\u0010$\"\u0004\b'\u0010\u0014RD\u0010(\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\u001cR.\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d0\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\"\u001a\u0004\b-\u0010$\"\u0004\b.\u0010\u0014R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00104\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u0010\u000fR(\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010/\u001a\u0004\b:\u00101\"\u0004\b;\u00103R\"\u0010<\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lio/ktor/server/http/content/StaticContentConfig;", "", "Resource", "<init>", "()V", "", "Lio/ktor/server/http/content/CompressedFileType;", "types", "", "preCompressed", "([Lio/ktor/server/http/content/CompressedFileType;)V", "enableAutoHeadResponse", "", "path", "default", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lio/ktor/http/ContentType;", "block", "contentType", "(Lkotlin/jvm/functions/Function1;)V", "", "Lio/ktor/http/CacheControl;", "cacheControl", "Lkotlin/Function3;", "Lio/ktor/server/application/ApplicationCall;", "Lkotlin/coroutines/Continuation;", "modify", "(Ly3e;)V", "", "exclude", "extensions", "([Ljava/lang/String;)V", "defaultContentType", "Lkotlin/jvm/functions/Function1;", "getContentType$ktor_server_core", "()Lkotlin/jvm/functions/Function1;", "setContentType$ktor_server_core", "getCacheControl$ktor_server_core", "setCacheControl$ktor_server_core", "modifier", "Ly3e;", "getModifier$ktor_server_core", "()Ly3e;", "setModifier$ktor_server_core", "getExclude$ktor_server_core", "setExclude$ktor_server_core", "Ljava/util/List;", "getExtensions$ktor_server_core", "()Ljava/util/List;", "setExtensions$ktor_server_core", "(Ljava/util/List;)V", "defaultPath", "Ljava/lang/String;", "getDefaultPath$ktor_server_core", "()Ljava/lang/String;", "setDefaultPath$ktor_server_core", "preCompressedFileTypes", "getPreCompressedFileTypes$ktor_server_core", "setPreCompressedFileTypes$ktor_server_core", "autoHeadResponse", "Z", "getAutoHeadResponse$ktor_server_core", "()Z", "setAutoHeadResponse$ktor_server_core", "(Z)V", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StaticContentConfig<Resource> {
    private boolean autoHeadResponse;
    private Function1<? super Resource, ? extends List<? extends CacheControl>> cacheControl;
    private Function1<? super Resource, ContentType> contentType;
    private final Function1<Resource, ContentType> defaultContentType;
    private String defaultPath;
    private Function1<? super Resource, Boolean> exclude;
    private List<String> extensions;
    private y3e modifier;
    private List<? extends CompressedFileType> preCompressedFileTypes;

    public StaticContentConfig() {
        o0x o0xVar = new o0x((byte) 8);
        this.defaultContentType = o0xVar;
        this.contentType = o0xVar;
        this.cacheControl = new o0x((byte) 9);
        this.modifier = new StaticContentConfig$modifier$1(null);
        this.exclude = new o0x((byte) 10);
        y9a y9aVar = y9a.b;
        this.extensions = y9aVar;
        this.preCompressedFileTypes = y9aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List cacheControl$lambda$1(Object obj) {
        obj.getClass();
        return y9a.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentType contentType$lambda$3(Function1 function1, StaticContentConfig staticContentConfig, Object obj) {
        obj.getClass();
        ContentType contentType = (ContentType) function1.invoke(obj);
        return contentType == null ? (ContentType) staticContentConfig.defaultContentType.invoke(obj) : contentType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentType defaultContentType$lambda$0(Object obj) {
        obj.getClass();
        if (obj instanceof File) {
            return FileContentTypeJvmKt.defaultForFile(ContentType.INSTANCE, (File) obj);
        }
        if (obj instanceof URL) {
            ContentType.Companion companion = ContentType.INSTANCE;
            String path = ((URL) obj).getPath();
            path.getClass();
            return FileContentTypeKt.defaultForFilePath(companion, path);
        }
        if (obj instanceof Path) {
            return FileContentTypeJvmKt.defaultForPath(ContentType.INSTANCE, (Path) obj);
        }
        StringBuilder sb = new StringBuilder("Argument can be only of type File, Path or URL, but was ");
        k530.l(fbu.g(tos.a, obj.getClass(), sb));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean exclude$lambda$2(Object obj) {
        obj.getClass();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean exclude$lambda$4(Function1 function1, Function1 function2, Object obj) {
        obj.getClass();
        if (((Boolean) function1.invoke(obj)).booleanValue()) {
            return true;
        }
        return ((Boolean) function2.invoke(obj)).booleanValue();
    }

    public final void cacheControl(Function1<? super Resource, ? extends List<? extends CacheControl>> block) {
        block.getClass();
        this.cacheControl = block;
    }

    public final void contentType(Function1<? super Resource, ContentType> block) {
        block.getClass();
        this.contentType = new mdw((Object) block, (Object) this, (byte) 8);
    }

    /* JADX INFO: renamed from: default, reason: not valid java name */
    public final void m501default(String path) {
        this.defaultPath = path;
    }

    public final void enableAutoHeadResponse() {
        this.autoHeadResponse = true;
    }

    public final void exclude(Function1<? super Resource, Boolean> block) {
        block.getClass();
        this.exclude = new i4g(this.exclude, block, (byte) 7);
    }

    public final void extensions(String... extensions) {
        extensions.getClass();
        this.extensions = w52.X(extensions);
    }

    /* JADX INFO: renamed from: getAutoHeadResponse$ktor_server_core, reason: from getter */
    public final boolean getAutoHeadResponse() {
        return this.autoHeadResponse;
    }

    public final Function1<Resource, List<CacheControl>> getCacheControl$ktor_server_core() {
        return this.cacheControl;
    }

    public final Function1<Resource, ContentType> getContentType$ktor_server_core() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: getDefaultPath$ktor_server_core, reason: from getter */
    public final String getDefaultPath() {
        return this.defaultPath;
    }

    public final Function1<Resource, Boolean> getExclude$ktor_server_core() {
        return this.exclude;
    }

    public final List<String> getExtensions$ktor_server_core() {
        return this.extensions;
    }

    /* JADX INFO: renamed from: getModifier$ktor_server_core, reason: from getter */
    public final y3e getModifier() {
        return this.modifier;
    }

    public final List<CompressedFileType> getPreCompressedFileTypes$ktor_server_core() {
        return this.preCompressedFileTypes;
    }

    public final void modify(y3e block) {
        block.getClass();
        this.modifier = block;
    }

    public final void preCompressed(CompressedFileType... types) {
        types.getClass();
        this.preCompressedFileTypes = w52.X(types);
    }

    public final void setAutoHeadResponse$ktor_server_core(boolean z) {
        this.autoHeadResponse = z;
    }

    public final void setCacheControl$ktor_server_core(Function1<? super Resource, ? extends List<? extends CacheControl>> function1) {
        function1.getClass();
        this.cacheControl = function1;
    }

    public final void setContentType$ktor_server_core(Function1<? super Resource, ContentType> function1) {
        function1.getClass();
        this.contentType = function1;
    }

    public final void setDefaultPath$ktor_server_core(String str) {
        this.defaultPath = str;
    }

    public final void setExclude$ktor_server_core(Function1<? super Resource, Boolean> function1) {
        function1.getClass();
        this.exclude = function1;
    }

    public final void setExtensions$ktor_server_core(List<String> list) {
        list.getClass();
        this.extensions = list;
    }

    public final void setModifier$ktor_server_core(y3e y3eVar) {
        y3eVar.getClass();
        this.modifier = y3eVar;
    }

    public final void setPreCompressedFileTypes$ktor_server_core(List<? extends CompressedFileType> list) {
        list.getClass();
        this.preCompressedFileTypes = list;
    }
}
