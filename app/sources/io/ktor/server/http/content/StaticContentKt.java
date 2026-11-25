package io.ktor.server.http.content;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.byc;
import defpackage.ceh;
import defpackage.d6e;
import defpackage.fgh;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.mq9;
import defpackage.o0x;
import defpackage.pf8;
import defpackage.tos;
import defpackage.v39;
import defpackage.vo6;
import defpackage.w6x;
import defpackage.y3e;
import defpackage.y9a;
import defpackage.yk6;
import io.ktor.http.CacheControl;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.application.CreatePluginUtilsKt;
import io.ktor.server.application.RouteScopedPlugin;
import io.ktor.server.application.RouteScopedPluginBuilder;
import io.ktor.server.application.hooks.ResponseBodyReadyForSend;
import io.ktor.server.routing.Route;
import io.ktor.server.routing.RouteSelector;
import io.ktor.server.routing.RouteSelectorEvaluation;
import io.ktor.server.routing.RoutingBuilderKt;
import io.ktor.server.routing.RoutingCall;
import io.ktor.server.routing.RoutingContext;
import io.ktor.server.routing.RoutingResolveContext;
import io.ktor.util.AttributeKey;
import io.ktor.util.PathKt;
import io.ktor.util.reflect.TypeInfo;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aN\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u001f\b\u0002\u0010\n\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\f\u001aP\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u001f\b\u0002\u0010\n\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000f\u0010\u0010\u001aX\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u001f\b\u0002\u0010\n\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001aZ\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u001f\b\u0002\u0010\n\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u001d\u0010\u001e\u001a@\u0010#\u001a\u00020\b*\u00020\u00002\u0014\b\u0002\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0\u001f\"\u00020 2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010&\u001a\u00020\u0003*\u0004\u0018\u00010\u00032\u0006\u0010%\u001a\u00020\u0003H\u0002¢\u0006\u0004\b&\u0010'\u001a,\u0010(\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b(\u0010)\u001a4\u0010(\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b(\u0010*\u001a\u001b\u0010,\u001a\u00020\b*\u00020\u00002\u0006\u0010+\u001a\u00020\u0001H\u0007¢\u0006\u0004\b,\u0010-\u001a\u001b\u0010,\u001a\u00020\b*\u00020\u00002\u0006\u0010+\u001a\u00020\u0003H\u0007¢\u0006\u0004\b,\u0010.\u001a%\u0010%\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010+\u001a\u00020\u0001H\u0007¢\u0006\u0004\b%\u0010/\u001a#\u0010%\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u0003H\u0007¢\u0006\u0004\b%\u00100\u001a\u001b\u00102\u001a\u00020\b*\u00020\u00002\u0006\u00101\u001a\u00020\u0001H\u0007¢\u0006\u0004\b2\u0010-\u001a\u001b\u00102\u001a\u00020\b*\u00020\u00002\u0006\u00101\u001a\u00020\u0003H\u0007¢\u0006\u0004\b2\u0010.\u001a!\u00104\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\b\u00103\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b4\u00105\u001a1\u00106\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u00106\u001a\u00020\u00012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b6\u00107\u001a\u001f\u00108\u001a\u00020\b*\u00020\u00002\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b8\u0010-\u001a'\u00109\u001a\u00020\b*\u00020\u00002\u0006\u00106\u001a\u00020\u00012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b9\u0010/\u001a\u0011\u0010<\u001a\u00020;*\u00020:¢\u0006\u0004\b<\u0010=\u001aL\u0010C\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010>\u001a\u00020;2'\u0010B\u001a#\b\u0001\u0012\u0004\u0012\u00020:\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0@\u0012\u0006\u0012\u0004\u0018\u00010A0?¢\u0006\u0002\b\tH\u0002¢\u0006\u0004\bC\u0010D\u001aº\u0001\u0010P\u001a\u00020\b*\u00020:2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010E2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020G0\u00062\u0018\u0010J\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0E0\u00062(\u0010L\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020:\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0@\u0012\u0006\u0012\u0004\u0018\u00010A0K2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020;0\u00062\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00010E2\b\u0010O\u001a\u0004\u0018\u00010\u0001H\u0082@¢\u0006\u0004\bP\u0010Q\u001aÄ\u0001\u0010R\u001a\u00020\b*\u00020:2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010E2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020G0\u00062\u0018\u0010J\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0E0\u00062(\u0010L\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020:\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0@\u0012\u0006\u0012\u0004\u0018\u00010A0K2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020;0\u00062\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00010E2\b\u0010O\u001a\u0004\u0018\u00010\u0001H\u0082@¢\u0006\u0004\bR\u0010S\u001a¼\u0001\u0010U\u001a\u00020\b*\u00020:2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00012\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010E2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020G0\u00062\u0018\u0010J\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0E0\u00062(\u0010T\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020:\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0@\u0012\u0006\u0012\u0004\u0018\u00010A0K2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020;0\u00062\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00010E2\b\u0010O\u001a\u0004\u0018\u00010\u0001H\u0082@¢\u0006\u0004\bU\u0010V\"\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00010W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0014\u0010\\\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\\\u0010]\"\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00030W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010Y\"\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\b0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010a\"\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00010W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010Y\",\u0010g\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010c\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010e\"\u0004\bf\u0010.\"2\u0010m\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010c\u001a\u0004\u0018\u00010\u00018F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\bk\u0010l\u001a\u0004\bh\u0010i\"\u0004\bj\u0010-¨\u0006n"}, d2 = {"Lio/ktor/server/routing/Route;", "", "remotePath", "Ljava/io/File;", "dir", "index", "Lkotlin/Function1;", "Lio/ktor/server/http/content/StaticContentConfig;", "", "Lr5c;", "block", "staticFiles", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "basePackage", "Ljava/net/URL;", "staticResources", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "basePath", "Ljava/nio/file/Path;", "zip", "staticZip", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Ljava/lang/String;Ljava/nio/file/Path;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "Ljava/lang/ClassLoader;", "classLoader", "Ljava/nio/file/FileSystem;", "getFileSystem", "(Ljava/nio/file/Path;Ljava/lang/ClassLoader;)Ljava/nio/file/FileSystem;", "Lio/ktor/server/http/content/FileSystemPaths;", "fileSystem", "staticFileSystem", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/ktor/server/http/content/FileSystemPaths;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "", "Lio/ktor/server/http/content/CompressedFileType;", "types", "configure", "preCompressed", "(Lio/ktor/server/routing/Route;[Lio/ktor/server/http/content/CompressedFileType;Lkotlin/jvm/functions/Function1;)V", Action.FILE_ATTRIBUTE, "combine", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "static", "(Lio/ktor/server/routing/Route;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "localPath", "default", "(Lio/ktor/server/routing/Route;Ljava/lang/String;)V", "(Lio/ktor/server/routing/Route;Ljava/io/File;)V", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Ljava/lang/String;)V", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Ljava/io/File;)V", "folder", "files", "resourcePackage", "combinePackage", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "resource", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "resources", "defaultResource", "Lio/ktor/server/application/ApplicationCall;", "", "isStaticContent", "(Lio/ktor/server/application/ApplicationCall;)Z", "autoHead", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "handler", "staticContentRoute", "(Lio/ktor/server/routing/Route;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)Lio/ktor/server/routing/Route;", "", "compressedTypes", "Lio/ktor/http/ContentType;", "contentType", "Lio/ktor/http/CacheControl;", "cacheControl", "Lkotlin/Function3;", "modify", "exclude", "extensions", "defaultPath", "respondStaticFile", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/String;Ljava/io/File;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly3e;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "respondStaticPath", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/server/http/content/FileSystemPaths;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly3e;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "modifier", "respondStaticResource", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly3e;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/util/AttributeKey;", "StaticFileLocationProperty", "Lio/ktor/util/AttributeKey;", "getStaticFileLocationProperty", "()Lio/ktor/util/AttributeKey;", "pathParameterName", "Ljava/lang/String;", "staticRootFolderKey", "Lio/ktor/server/application/RouteScopedPlugin;", "StaticContentAutoHead", "Lio/ktor/server/application/RouteScopedPlugin;", "staticBasePackageName", "value", "getStaticRootFolder", "(Lio/ktor/server/routing/Route;)Ljava/io/File;", "setStaticRootFolder", "staticRootFolder", "getStaticBasePackage", "(Lio/ktor/server/routing/Route;)Ljava/lang/String;", "setStaticBasePackage", "getStaticBasePackage$annotations", "(Lio/ktor/server/routing/Route;)V", "staticBasePackage", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StaticContentKt {
    private static final RouteScopedPlugin<Unit> StaticContentAutoHead;
    private static final AttributeKey<String> StaticFileLocationProperty;
    private static final String pathParameterName = "static-content-path-parameter";
    private static final AttributeKey<String> staticBasePackageName;
    private static final AttributeKey<File> staticRootFolderKey;

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$default$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt$default$1", f = "StaticContent.kt", l = {463}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<CompressedFileType> $compressedTypes;
        final /* synthetic */ File $file;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(File file, List<? extends CompressedFileType> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$file = file;
            this.$compressedTypes = list;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$file, this.$compressedTypes, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                RoutingCall call = ((RoutingContext) this.L$0).getCall();
                File file = this.$file;
                List<CompressedFileType> list = this.$compressedTypes;
                this.label = 1;
                if (PreCompressedKt.respondStaticFile$default(call, file, list, null, null, null, this, 28, null) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$defaultResource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt$defaultResource$1", f = "StaticContent.kt", l = {591}, m = "invokeSuspend")
    public static final class C04191 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<CompressedFileType> $compressedTypes;
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $resource;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C04191(String str, String str2, List<? extends CompressedFileType> list, Continuation<? super C04191> continuation) {
            super(2, continuation);
            this.$resource = str;
            this.$packageName = str2;
            this.$compressedTypes = list;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04191 c04191 = new C04191(this.$resource, this.$packageName, this.$compressedTypes, continuation);
            c04191.L$0 = obj;
            return c04191;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((C04191) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                RoutingCall call = ((RoutingContext) this.L$0).getCall();
                String str = this.$resource;
                String str2 = this.$packageName;
                List<CompressedFileType> list = this.$compressedTypes;
                this.label = 1;
                if (PreCompressedKt.respondStaticResource$default(call, str, str2, list, null, null, null, null, this, SyslogConstants.LOG_CLOCK, null) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$file$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt$file$1", f = "StaticContent.kt", l = {487}, m = "invokeSuspend")
    public static final class C04201 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<CompressedFileType> $compressedTypes;
        final /* synthetic */ File $file;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C04201(File file, List<? extends CompressedFileType> list, Continuation<? super C04201> continuation) {
            super(2, continuation);
            this.$file = file;
            this.$compressedTypes = list;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04201 c04201 = new C04201(this.$file, this.$compressedTypes, continuation);
            c04201.L$0 = obj;
            return c04201;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((C04201) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                RoutingCall call = ((RoutingContext) this.L$0).getCall();
                File file = this.$file;
                List<CompressedFileType> list = this.$compressedTypes;
                this.label = 1;
                if (PreCompressedKt.respondStaticFile$default(call, file, list, null, null, null, this, 28, null) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$files$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt$files$1", f = "StaticContent.kt", l = {512}, m = "invokeSuspend")
    public static final class C04211 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<CompressedFileType> $compressedTypes;
        final /* synthetic */ File $dir;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C04211(File file, List<? extends CompressedFileType> list, Continuation<? super C04211> continuation) {
            super(2, continuation);
            this.$dir = file;
            this.$compressedTypes = list;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04211 c04211 = new C04211(this.$dir, this.$compressedTypes, continuation);
            c04211.L$0 = obj;
            return c04211;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((C04211) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                RoutingContext routingContext = (RoutingContext) this.L$0;
                List<String> all = routingContext.getCall().getParameters().getAll(StaticContentKt.pathParameterName);
                if (all == null) {
                    return Unit.a;
                }
                String str = File.separator;
                str.getClass();
                File fileCombineSafe = PathKt.combineSafe(this.$dir, CollectionsKt.b0(all, str, null, null, null, 62));
                RoutingCall call = routingContext.getCall();
                List<CompressedFileType> list = this.$compressedTypes;
                this.label = 1;
                if (PreCompressedKt.respondStaticFile$default(call, fileCombineSafe, list, null, null, null, this, 28, null) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$resource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt$resource$1", f = "StaticContent.kt", l = {552}, m = "invokeSuspend")
    public static final class C04221 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<CompressedFileType> $compressedTypes;
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $resource;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C04221(String str, String str2, List<? extends CompressedFileType> list, Continuation<? super C04221> continuation) {
            super(2, continuation);
            this.$resource = str;
            this.$packageName = str2;
            this.$compressedTypes = list;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04221 c04221 = new C04221(this.$resource, this.$packageName, this.$compressedTypes, continuation);
            c04221.L$0 = obj;
            return c04221;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((C04221) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                RoutingCall call = ((RoutingContext) this.L$0).getCall();
                String str = this.$resource;
                String str2 = this.$packageName;
                List<CompressedFileType> list = this.$compressedTypes;
                this.label = 1;
                if (PreCompressedKt.respondStaticResource$default(call, str, str2, list, null, null, null, null, this, SyslogConstants.LOG_CLOCK, null) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$resources$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt$resources$1", f = "StaticContent.kt", l = {572}, m = "invokeSuspend")
    public static final class C04231 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<CompressedFileType> $compressedTypes;
        final /* synthetic */ String $packageName;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C04231(String str, List<? extends CompressedFileType> list, Continuation<? super C04231> continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.$compressedTypes = list;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04231 c04231 = new C04231(this.$packageName, this.$compressedTypes, continuation);
            c04231.L$0 = obj;
            return c04231;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((C04231) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                RoutingContext routingContext = (RoutingContext) this.L$0;
                List<String> all = routingContext.getCall().getParameters().getAll(StaticContentKt.pathParameterName);
                if (all == null) {
                    return Unit.a;
                }
                String str = File.separator;
                str.getClass();
                String strB0 = CollectionsKt.b0(all, str, null, null, null, 62);
                RoutingCall call = routingContext.getCall();
                String str2 = this.$packageName;
                List<CompressedFileType> list = this.$compressedTypes;
                this.label = 1;
                if (PreCompressedKt.respondStaticResource$default(call, strB0, str2, list, null, null, null, null, this, SyslogConstants.LOG_CLOCK, null) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$respondStaticFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt", f = "StaticContent.kt", l = {655, 657, 659, 663, 664, 671}, m = "respondStaticFile")
    public static final class C04241 extends yk6 {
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

        public C04241(Continuation<? super C04241> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return StaticContentKt.respondStaticFile(null, null, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$respondStaticPath$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt", f = "StaticContent.kt", l = {698, 700, 702, 706, 707, 714}, m = "respondStaticPath")
    public static final class C04251 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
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

        public C04251(Continuation<? super C04251> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return StaticContentKt.respondStaticPath(null, null, null, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$respondStaticResource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt", f = "StaticContent.kt", l = {738, 750, 763, 774}, m = "respondStaticResource")
    public static final class C04261 extends yk6 {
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

        public C04261(Continuation<? super C04261> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return StaticContentKt.respondStaticResource(null, null, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$staticFileSystem$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/application/ApplicationCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt$staticFileSystem$2", f = "StaticContent.kt", l = {365}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements Function2<ApplicationCall, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $basePath;
        final /* synthetic */ Function1<Path, List<CacheControl>> $cacheControl;
        final /* synthetic */ List<CompressedFileType> $compressedTypes;
        final /* synthetic */ Function1<Path, ContentType> $contentType;
        final /* synthetic */ String $defaultPath;
        final /* synthetic */ Function1<Path, Boolean> $exclude;
        final /* synthetic */ List<String> $extensions;
        final /* synthetic */ FileSystemPaths $fileSystem;
        final /* synthetic */ String $index;
        final /* synthetic */ y3e $modify;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(FileSystemPaths fileSystemPaths, String str, String str2, List<? extends CompressedFileType> list, Function1<? super Path, ContentType> function1, Function1<? super Path, ? extends List<? extends CacheControl>> function2, y3e y3eVar, Function1<? super Path, Boolean> function3, List<String> list2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$fileSystem = fileSystemPaths;
            this.$index = str;
            this.$basePath = str2;
            this.$compressedTypes = list;
            this.$contentType = function1;
            this.$cacheControl = function2;
            this.$modify = y3eVar;
            this.$exclude = function3;
            this.$extensions = list2;
            this.$defaultPath = str3;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$fileSystem, this.$index, this.$basePath, this.$compressedTypes, this.$contentType, this.$cacheControl, this.$modify, this.$exclude, this.$extensions, this.$defaultPath, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ApplicationCall applicationCall, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(applicationCall, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ApplicationCall applicationCall = (ApplicationCall) this.L$0;
                FileSystemPaths fileSystemPaths = this.$fileSystem;
                String str = this.$index;
                String str2 = this.$basePath;
                List<CompressedFileType> list = this.$compressedTypes;
                Function1<Path, ContentType> function1 = this.$contentType;
                Function1<Path, List<CacheControl>> function2 = this.$cacheControl;
                y3e y3eVar = this.$modify;
                Function1<Path, Boolean> function3 = this.$exclude;
                List<String> list2 = this.$extensions;
                String str3 = this.$defaultPath;
                this.label = 1;
                if (StaticContentKt.respondStaticPath(applicationCall, fileSystemPaths, str, str2, list, function1, function2, y3eVar, function3, list2, str3, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$staticFiles$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/application/ApplicationCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt$staticFiles$2", f = "StaticContent.kt", l = {211}, m = "invokeSuspend")
    public static final class C04282 extends lwx implements Function2<ApplicationCall, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<File, List<CacheControl>> $cacheControl;
        final /* synthetic */ List<CompressedFileType> $compressedTypes;
        final /* synthetic */ Function1<File, ContentType> $contentType;
        final /* synthetic */ String $defaultPath;
        final /* synthetic */ File $dir;
        final /* synthetic */ Function1<File, Boolean> $exclude;
        final /* synthetic */ List<String> $extensions;
        final /* synthetic */ String $index;
        final /* synthetic */ y3e $modify;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C04282(String str, File file, List<? extends CompressedFileType> list, Function1<? super File, ContentType> function1, Function1<? super File, ? extends List<? extends CacheControl>> function2, y3e y3eVar, Function1<? super File, Boolean> function3, List<String> list2, String str2, Continuation<? super C04282> continuation) {
            super(2, continuation);
            this.$index = str;
            this.$dir = file;
            this.$compressedTypes = list;
            this.$contentType = function1;
            this.$cacheControl = function2;
            this.$modify = y3eVar;
            this.$exclude = function3;
            this.$extensions = list2;
            this.$defaultPath = str2;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04282 c04282 = new C04282(this.$index, this.$dir, this.$compressedTypes, this.$contentType, this.$cacheControl, this.$modify, this.$exclude, this.$extensions, this.$defaultPath, continuation);
            c04282.L$0 = obj;
            return c04282;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ApplicationCall applicationCall, Continuation<? super Unit> continuation) {
            return ((C04282) create(applicationCall, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ApplicationCall applicationCall = (ApplicationCall) this.L$0;
                String str = this.$index;
                File file = this.$dir;
                List<CompressedFileType> list = this.$compressedTypes;
                Function1<File, ContentType> function1 = this.$contentType;
                Function1<File, List<CacheControl>> function2 = this.$cacheControl;
                y3e y3eVar = this.$modify;
                Function1<File, Boolean> function3 = this.$exclude;
                List<String> list2 = this.$extensions;
                String str2 = this.$defaultPath;
                this.label = 1;
                if (StaticContentKt.respondStaticFile(applicationCall, str, file, list, function1, function2, y3eVar, function3, list2, str2, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.http.content.StaticContentKt$staticResources$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/application/ApplicationCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.http.content.StaticContentKt$staticResources$2", f = "StaticContent.kt", l = {253}, m = "invokeSuspend")
    public static final class C04292 extends lwx implements Function2<ApplicationCall, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $basePackage;
        final /* synthetic */ Function1<URL, List<CacheControl>> $cacheControl;
        final /* synthetic */ List<CompressedFileType> $compressedTypes;
        final /* synthetic */ Function1<URL, ContentType> $contentType;
        final /* synthetic */ String $defaultPath;
        final /* synthetic */ Function1<URL, Boolean> $exclude;
        final /* synthetic */ List<String> $extensions;
        final /* synthetic */ String $index;
        final /* synthetic */ y3e $modifier;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C04292(String str, String str2, List<? extends CompressedFileType> list, Function1<? super URL, ContentType> function1, Function1<? super URL, ? extends List<? extends CacheControl>> function2, y3e y3eVar, Function1<? super URL, Boolean> function3, List<String> list2, String str3, Continuation<? super C04292> continuation) {
            super(2, continuation);
            this.$index = str;
            this.$basePackage = str2;
            this.$compressedTypes = list;
            this.$contentType = function1;
            this.$cacheControl = function2;
            this.$modifier = y3eVar;
            this.$exclude = function3;
            this.$extensions = list2;
            this.$defaultPath = str3;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04292 c04292 = new C04292(this.$index, this.$basePackage, this.$compressedTypes, this.$contentType, this.$cacheControl, this.$modifier, this.$exclude, this.$extensions, this.$defaultPath, continuation);
            c04292.L$0 = obj;
            return c04292;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ApplicationCall applicationCall, Continuation<? super Unit> continuation) {
            return ((C04292) create(applicationCall, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ApplicationCall applicationCall = (ApplicationCall) this.L$0;
                String str = this.$index;
                String str2 = this.$basePackage;
                List<CompressedFileType> list = this.$compressedTypes;
                Function1<URL, ContentType> function1 = this.$contentType;
                Function1<URL, List<CacheControl>> function2 = this.$cacheControl;
                y3e y3eVar = this.$modifier;
                Function1<URL, Boolean> function3 = this.$exclude;
                List<String> list2 = this.$extensions;
                String str3 = this.$defaultPath;
                this.label = 1;
                if (StaticContentKt.respondStaticResource(applicationCall, str, str2, list, function1, function2, y3eVar, function3, list2, str3, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    static {
        fgh fghVarB;
        fgh fghVarB2;
        ceh cehVarB = tos.a.b(String.class);
        fgh fghVarB3 = null;
        try {
            fghVarB = tos.b(String.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        StaticFileLocationProperty = new AttributeKey<>("StaticFileLocation", new TypeInfo(cehVarB, fghVarB));
        ceh cehVarB2 = tos.a.b(File.class);
        try {
            fghVarB2 = tos.b(File.class);
        } catch (Throwable unused2) {
            fghVarB2 = null;
        }
        staticRootFolderKey = new AttributeKey<>("BaseFolder", new TypeInfo(cehVarB2, fghVarB2));
        StaticContentAutoHead = CreatePluginUtilsKt.createRouteScopedPlugin("StaticContentAutoHead", new o0x((byte) 12));
        ceh cehVarB3 = tos.a.b(String.class);
        try {
            fghVarB3 = tos.b(String.class);
        } catch (Throwable unused3) {
        }
        staticBasePackageName = new AttributeKey<>("BasePackage", new TypeInfo(cehVarB3, fghVarB3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StaticContentAutoHead$lambda$0(RouteScopedPluginBuilder routeScopedPluginBuilder) {
        routeScopedPluginBuilder.getClass();
        routeScopedPluginBuilder.on(ResponseBodyReadyForSend.INSTANCE, new StaticContentKt$StaticContentAutoHead$1$1(null));
        return Unit.a;
    }

    private static final File combine(File file, File file2) {
        return file == null ? file2 : byc.l(file, file2);
    }

    private static final String combinePackage(String str, String str2) {
        if (str == null) {
            return str2;
        }
        return str2 == null ? str : d6e.e(CoreConstants.DOT, str, str2);
    }

    @v39
    /* JADX INFO: renamed from: default, reason: not valid java name */
    public static final void m502default(Route route, File file) {
        route.getClass();
        file.getClass();
        RoutingBuilderKt.get(route, new AnonymousClass1(combine(getStaticRootFolder(route), file), PreCompressedKt.getStaticContentEncodedTypes(route), null));
    }

    @v39
    public static final void defaultResource(Route route, String str, String str2) {
        route.getClass();
        str.getClass();
        RoutingBuilderKt.get(route, new C04191(str, combinePackage(getStaticBasePackage(route), str2), PreCompressedKt.getStaticContentEncodedTypes(route), null));
    }

    public static /* synthetic */ void defaultResource$default(Route route, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        defaultResource(route, str, str2);
    }

    @v39
    public static final void file(Route route, String str, File file) {
        route.getClass();
        str.getClass();
        file.getClass();
        RoutingBuilderKt.get(route, str, new C04201(combine(getStaticRootFolder(route), file), PreCompressedKt.getStaticContentEncodedTypes(route), null));
    }

    public static /* synthetic */ void file$default(Route route, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        file(route, str, str2);
    }

    @v39
    public static final void files(Route route, File file) {
        route.getClass();
        file.getClass();
        RoutingBuilderKt.get(route, "{static-content-path-parameter...}", new C04211(combine(getStaticRootFolder(route), file), PreCompressedKt.getStaticContentEncodedTypes(route), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileSystem getFileSystem(Path path, ClassLoader classLoader) throws IOException {
        FileSystem fileSystemNewFileSystem = FileSystems.newFileSystem(path, classLoader);
        fileSystemNewFileSystem.getClass();
        return fileSystemNewFileSystem;
    }

    public static final String getStaticBasePackage(Route route) {
        route.getClass();
        String str = (String) route.getAttributes().getOrNull(staticBasePackageName);
        if (str != null) {
            return str;
        }
        Route parent = route.getParent();
        if (parent != null) {
            return getStaticBasePackage(parent);
        }
        return null;
    }

    public static final AttributeKey<String> getStaticFileLocationProperty() {
        return StaticFileLocationProperty;
    }

    public static final File getStaticRootFolder(Route route) {
        route.getClass();
        File file = (File) route.getAttributes().getOrNull(staticRootFolderKey);
        if (file != null) {
            return file;
        }
        Route parent = route.getParent();
        if (parent != null) {
            return getStaticRootFolder(parent);
        }
        return null;
    }

    public static final boolean isStaticContent(ApplicationCall applicationCall) {
        applicationCall.getClass();
        return applicationCall.getAttributes().contains(StaticFileLocationProperty);
    }

    public static final void preCompressed(Route route, CompressedFileType[] compressedFileTypeArr, Function1<? super Route, Unit> function1) {
        route.getClass();
        compressedFileTypeArr.getClass();
        function1.getClass();
        Collection staticContentEncodedTypes = PreCompressedKt.getStaticContentEncodedTypes(route);
        if (staticContentEncodedTypes == null) {
            staticContentEncodedTypes = y9a.b;
        }
        List listAsList = Arrays.asList(compressedFileTypeArr);
        listAsList.getClass();
        route.getAttributes().put(PreCompressedKt.getCompressedKey(), CollectionsKt.M0(CollectionsKt.P0(CollectionsKt.s0(staticContentEncodedTypes, listAsList))));
        function1.invoke(route);
        route.getAttributes().remove(PreCompressedKt.getCompressedKey());
    }

    public static /* synthetic */ void preCompressed$default(Route route, CompressedFileType[] compressedFileTypeArr, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            compressedFileTypeArr = (CompressedFileType[]) CompressedFileType.getEntries().toArray(new CompressedFileType[0]);
        }
        preCompressed(route, compressedFileTypeArr, function1);
    }

    @v39
    public static final void resource(Route route, String str, String str2, String str3) {
        route.getClass();
        str.getClass();
        str2.getClass();
        RoutingBuilderKt.get(route, str, new C04221(str2, combinePackage(getStaticBasePackage(route), str3), PreCompressedKt.getStaticContentEncodedTypes(route), null));
    }

    public static /* synthetic */ void resource$default(Route route, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        resource(route, str, str2, str3);
    }

    @v39
    public static final void resources(Route route, String str) {
        route.getClass();
        RoutingBuilderKt.get(route, "{static-content-path-parameter...}", new C04231(combinePackage(getStaticBasePackage(route), str), PreCompressedKt.getStaticContentEncodedTypes(route), null));
    }

    public static /* synthetic */ void resources$default(Route route, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        resources(route, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x0200  */
    /* JADX WARN: Code duplicated, block: B:49:0x0244  */
    /* JADX WARN: Code duplicated, block: B:52:0x025a  */
    /* JADX WARN: Code duplicated, block: B:54:0x025d  */
    /* JADX WARN: Code duplicated, block: B:57:0x028d  */
    /* JADX WARN: Code duplicated, block: B:60:0x029d  */
    /* JADX WARN: Code duplicated, block: B:62:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x028d -> B:58:0x0297). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object respondStaticFile(io.ktor.server.application.ApplicationCall r21, java.lang.String r22, java.io.File r23, java.util.List<? extends io.ktor.server.http.content.CompressedFileType> r24, kotlin.jvm.functions.Function1<? super java.io.File, io.ktor.http.ContentType> r25, kotlin.jvm.functions.Function1<? super java.io.File, ? extends java.util.List<? extends io.ktor.http.CacheControl>> r26, defpackage.y3e r27, kotlin.jvm.functions.Function1<? super java.io.File, java.lang.Boolean> r28, java.util.List<java.lang.String> r29, java.lang.String r30, kotlin.coroutines.Continuation<? super kotlin.Unit> r31) {
        /*
            Method dump skipped, instruction units count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.http.content.StaticContentKt.respondStaticFile(io.ktor.server.application.ApplicationCall, java.lang.String, java.io.File, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, y3e, kotlin.jvm.functions.Function1, java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object respondStaticFile$checkExclude(Function1<? super File, Boolean> function1, ApplicationCall applicationCall, File file, Continuation<? super Boolean> continuation) {
        StaticContentKt$respondStaticFile$checkExclude$1 staticContentKt$respondStaticFile$checkExclude$1;
        if (continuation instanceof StaticContentKt$respondStaticFile$checkExclude$1) {
            staticContentKt$respondStaticFile$checkExclude$1 = (StaticContentKt$respondStaticFile$checkExclude$1) continuation;
            int i = staticContentKt$respondStaticFile$checkExclude$1.label;
            if ((i & Level.ALL_INT) != 0) {
                staticContentKt$respondStaticFile$checkExclude$1.label = i - Level.ALL_INT;
            } else {
                staticContentKt$respondStaticFile$checkExclude$1 = new StaticContentKt$respondStaticFile$checkExclude$1(continuation);
            }
        } else {
            staticContentKt$respondStaticFile$checkExclude$1 = new StaticContentKt$respondStaticFile$checkExclude$1(continuation);
        }
        Object obj = staticContentKt$respondStaticFile$checkExclude$1.result;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = staticContentKt$respondStaticFile$checkExclude$1.label;
        fgh fghVarB = null;
        if (i2 == 0) {
            hzg.W(obj);
            if (!((Boolean) function1.invoke(file)).booleanValue()) {
                return Boolean.FALSE;
            }
            Object forbidden = HttpStatusCode.INSTANCE.getForbidden();
            ceh cehVarB = tos.a.b(HttpStatusCode.class);
            try {
                fghVarB = tos.b(HttpStatusCode.class);
            } catch (Throwable unused) {
            }
            TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
            staticContentKt$respondStaticFile$checkExclude$1.label = 1;
            if (applicationCall.respond(forbidden, typeInfo, staticContentKt$respondStaticFile$checkExclude$1) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x0253  */
    /* JADX WARN: Code duplicated, block: B:56:0x029b  */
    /* JADX WARN: Code duplicated, block: B:59:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:67:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x02ec -> B:65:0x02f7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object respondStaticPath(io.ktor.server.application.ApplicationCall r23, io.ktor.server.http.content.FileSystemPaths r24, java.lang.String r25, java.lang.String r26, java.util.List<? extends io.ktor.server.http.content.CompressedFileType> r27, kotlin.jvm.functions.Function1<? super java.nio.file.Path, io.ktor.http.ContentType> r28, kotlin.jvm.functions.Function1<? super java.nio.file.Path, ? extends java.util.List<? extends io.ktor.http.CacheControl>> r29, defpackage.y3e r30, kotlin.jvm.functions.Function1<? super java.nio.file.Path, java.lang.Boolean> r31, java.util.List<java.lang.String> r32, java.lang.String r33, kotlin.coroutines.Continuation<? super kotlin.Unit> r34) {
        /*
            Method dump skipped, instruction units count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.http.content.StaticContentKt.respondStaticPath(io.ktor.server.application.ApplicationCall, io.ktor.server.http.content.FileSystemPaths, java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, y3e, kotlin.jvm.functions.Function1, java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object respondStaticPath$checkExclude$9(Function1<? super Path, Boolean> function1, ApplicationCall applicationCall, Path path, Continuation<? super Boolean> continuation) {
        StaticContentKt$respondStaticPath$checkExclude$1 staticContentKt$respondStaticPath$checkExclude$1;
        if (continuation instanceof StaticContentKt$respondStaticPath$checkExclude$1) {
            staticContentKt$respondStaticPath$checkExclude$1 = (StaticContentKt$respondStaticPath$checkExclude$1) continuation;
            int i = staticContentKt$respondStaticPath$checkExclude$1.label;
            if ((i & Level.ALL_INT) != 0) {
                staticContentKt$respondStaticPath$checkExclude$1.label = i - Level.ALL_INT;
            } else {
                staticContentKt$respondStaticPath$checkExclude$1 = new StaticContentKt$respondStaticPath$checkExclude$1(continuation);
            }
        } else {
            staticContentKt$respondStaticPath$checkExclude$1 = new StaticContentKt$respondStaticPath$checkExclude$1(continuation);
        }
        Object obj = staticContentKt$respondStaticPath$checkExclude$1.result;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = staticContentKt$respondStaticPath$checkExclude$1.label;
        fgh fghVarB = null;
        if (i2 == 0) {
            hzg.W(obj);
            if (!((Boolean) function1.invoke(path)).booleanValue()) {
                return Boolean.FALSE;
            }
            Object forbidden = HttpStatusCode.INSTANCE.getForbidden();
            ceh cehVarB = tos.a.b(HttpStatusCode.class);
            try {
                fghVarB = tos.b(HttpStatusCode.class);
            } catch (Throwable unused) {
            }
            TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
            staticContentKt$respondStaticPath$checkExclude$1.label = 1;
            if (applicationCall.respond(forbidden, typeInfo, staticContentKt$respondStaticPath$checkExclude$1) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x0144  */
    /* JADX WARN: Code duplicated, block: B:43:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x020f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0191, code lost:
    
        if (r0 == r1) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0238, code lost:
    
        if (io.ktor.server.http.content.PreCompressedKt.respondStaticResource$default(r11, r12, r13, r14, r15, r16, r17, null, r10, 64, null) == r1) goto L57;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x0144, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0191 -> B:20:0x008f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object respondStaticResource(io.ktor.server.application.ApplicationCall r29, java.lang.String r30, java.lang.String r31, java.util.List<? extends io.ktor.server.http.content.CompressedFileType> r32, kotlin.jvm.functions.Function1<? super java.net.URL, io.ktor.http.ContentType> r33, kotlin.jvm.functions.Function1<? super java.net.URL, ? extends java.util.List<? extends io.ktor.http.CacheControl>> r34, defpackage.y3e r35, kotlin.jvm.functions.Function1<? super java.net.URL, java.lang.Boolean> r36, java.util.List<java.lang.String> r37, java.lang.String r38, kotlin.coroutines.Continuation<? super kotlin.Unit> r39) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.http.content.StaticContentKt.respondStaticResource(io.ktor.server.application.ApplicationCall, java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, y3e, kotlin.jvm.functions.Function1, java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void setStaticBasePackage(Route route, String str) {
        route.getClass();
        if (str != null) {
            route.getAttributes().put(staticBasePackageName, str);
        } else {
            route.getAttributes().remove(staticBasePackageName);
        }
    }

    public static final void setStaticRootFolder(Route route, File file) {
        route.getClass();
        if (file != null) {
            route.getAttributes().put(staticRootFolderKey, file);
        } else {
            route.getAttributes().remove(staticRootFolderKey);
        }
    }

    @v39
    /* JADX INFO: renamed from: static, reason: not valid java name */
    public static final Route m504static(Route route, String str, Function1<? super Route, Unit> function1) {
        route.getClass();
        str.getClass();
        function1.getClass();
        return RoutingBuilderKt.route(route, str, function1);
    }

    private static final Route staticContentRoute(Route route, String str, boolean z, Function2<? super ApplicationCall, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Route routeCreateChild = route.createChild(new RouteSelector() { // from class: io.ktor.server.http.content.StaticContentKt.staticContentRoute.1
            @Override // io.ktor.server.routing.RouteSelector
            public Object evaluate(RoutingResolveContext routingResolveContext, int i, Continuation<? super RouteSelectorEvaluation> continuation) {
                return new RouteSelectorEvaluation.Success(0.1d, null, 0, 6, null);
            }

            public String toString() {
                return "(staticContent)";
            }
        });
        RoutingBuilderKt.route(routeCreateChild, str, new w6x(z, function2, (byte) 0));
        return routeCreateChild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit staticContentRoute$lambda$8$lambda$7(boolean z, Function2 function2, Route route) {
        route.getClass();
        RoutingBuilderKt.route(route, "{static-content-path-parameter...}", new w6x(z, function2, (byte) 1));
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit staticContentRoute$lambda$8$lambda$7$lambda$6(boolean z, Function2 function2, Route route) {
        route.getClass();
        RoutingBuilderKt.get(route, new StaticContentKt$staticContentRoute$2$1$1$1(function2, null));
        if (z) {
            RoutingBuilderKt.method(route, HttpMethod.INSTANCE.getHead(), new mq9(function2, (byte) 25));
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit staticContentRoute$lambda$8$lambda$7$lambda$6$lambda$5(Function2 function2, Route route) {
        route.getClass();
        Route.DefaultImpls.install$default(route, StaticContentAutoHead, null, 2, null);
        route.handle(new StaticContentKt$staticContentRoute$2$1$1$2$1(function2, null));
        return Unit.a;
    }

    public static final Route staticFileSystem(Route route, String str, String str2, String str3, FileSystemPaths fileSystemPaths, Function1<? super StaticContentConfig<Path>, Unit> function1) {
        route.getClass();
        str.getClass();
        fileSystemPaths.getClass();
        function1.getClass();
        StaticContentConfig staticContentConfig = new StaticContentConfig();
        function1.invoke(staticContentConfig);
        return staticContentRoute(route, str, staticContentConfig.getAutoHeadResponse(), new AnonymousClass2(fileSystemPaths, str3, str2, staticContentConfig.getPreCompressedFileTypes$ktor_server_core(), staticContentConfig.getContentType$ktor_server_core(), staticContentConfig.getCacheControl$ktor_server_core(), staticContentConfig.getModifier(), staticContentConfig.getExclude$ktor_server_core(), staticContentConfig.getExtensions$ktor_server_core(), staticContentConfig.getDefaultPath(), null));
    }

    public static /* synthetic */ Route staticFileSystem$default(Route route, String str, String str2, String str3, FileSystemPaths fileSystemPaths, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "index.html";
        }
        String str4 = str3;
        if ((i & 8) != 0) {
            FileSystemPaths.Companion companion = FileSystemPaths.INSTANCE;
            FileSystem fileSystem = FileSystems.getDefault();
            fileSystem.getClass();
            fileSystemPaths = companion.paths(fileSystem);
        }
        FileSystemPaths fileSystemPaths2 = fileSystemPaths;
        if ((i & 16) != 0) {
            function1 = new o0x((byte) 15);
        }
        return staticFileSystem(route, str, str2, str4, fileSystemPaths2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit staticFileSystem$lambda$4(StaticContentConfig staticContentConfig) {
        staticContentConfig.getClass();
        return Unit.a;
    }

    public static final Route staticFiles(Route route, String str, File file, String str2, Function1<? super StaticContentConfig<File>, Unit> function1) {
        route.getClass();
        str.getClass();
        file.getClass();
        function1.getClass();
        StaticContentConfig staticContentConfig = new StaticContentConfig();
        function1.invoke(staticContentConfig);
        return staticContentRoute(route, str, staticContentConfig.getAutoHeadResponse(), new C04282(str2, file, staticContentConfig.getPreCompressedFileTypes$ktor_server_core(), staticContentConfig.getContentType$ktor_server_core(), staticContentConfig.getCacheControl$ktor_server_core(), staticContentConfig.getModifier(), staticContentConfig.getExclude$ktor_server_core(), staticContentConfig.getExtensions$ktor_server_core(), staticContentConfig.getDefaultPath(), null));
    }

    public static /* synthetic */ Route staticFiles$default(Route route, String str, File file, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "index.html";
        }
        if ((i & 8) != 0) {
            function1 = new o0x((byte) 11);
        }
        return staticFiles(route, str, file, str2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit staticFiles$lambda$1(StaticContentConfig staticContentConfig) {
        staticContentConfig.getClass();
        return Unit.a;
    }

    public static final Route staticResources(Route route, String str, String str2, String str3, Function1<? super StaticContentConfig<URL>, Unit> function1) {
        route.getClass();
        str.getClass();
        function1.getClass();
        StaticContentConfig staticContentConfig = new StaticContentConfig();
        function1.invoke(staticContentConfig);
        return staticContentRoute(route, str, staticContentConfig.getAutoHeadResponse(), new C04292(str3, str2, staticContentConfig.getPreCompressedFileTypes$ktor_server_core(), staticContentConfig.getContentType$ktor_server_core(), staticContentConfig.getCacheControl$ktor_server_core(), staticContentConfig.getModifier(), staticContentConfig.getExclude$ktor_server_core(), staticContentConfig.getExtensions$ktor_server_core(), staticContentConfig.getDefaultPath(), null));
    }

    public static /* synthetic */ Route staticResources$default(Route route, String str, String str2, String str3, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "index.html";
        }
        if ((i & 8) != 0) {
            function1 = new o0x(HttpConstants.CR);
        }
        return staticResources(route, str, str2, str3, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit staticResources$lambda$2(StaticContentConfig staticContentConfig) {
        staticContentConfig.getClass();
        return Unit.a;
    }

    public static final Route staticZip(Route route, String str, String str2, Path path, String str3, Function1<? super StaticContentConfig<Path>, Unit> function1) {
        route.getClass();
        str.getClass();
        path.getClass();
        function1.getClass();
        return staticFileSystem(route, str, str2, str3, new ReloadingZipFileSystem(path, route.getEnvironment().getClassLoader(), FileSystemPaths.INSTANCE.paths(getFileSystem(path, route.getEnvironment().getClassLoader()))), function1);
    }

    public static /* synthetic */ Route staticZip$default(Route route, String str, String str2, Path path, String str3, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = "index.html";
        }
        String str4 = str3;
        if ((i & 16) != 0) {
            function1 = new o0x((byte) 14);
        }
        return staticZip(route, str, str2, path, str4, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit staticZip$lambda$3(StaticContentConfig staticContentConfig) {
        staticContentConfig.getClass();
        return Unit.a;
    }

    @v39
    /* JADX INFO: renamed from: static, reason: not valid java name */
    public static final Route m505static(Route route, Function1<? super Route, Unit> function1) {
        route.getClass();
        function1.getClass();
        function1.invoke(route);
        return route;
    }

    @v39
    public static /* synthetic */ void getStaticBasePackage$annotations(Route route) {
    }

    @v39
    /* JADX INFO: renamed from: default, reason: not valid java name */
    public static final void m503default(Route route, String str) {
        route.getClass();
        str.getClass();
        m502default(route, new File(str));
    }

    @v39
    public static final void files(Route route, String str) {
        route.getClass();
        str.getClass();
        files(route, new File(str));
    }

    @v39
    public static final void file(Route route, String str, String str2) {
        route.getClass();
        str.getClass();
        str2.getClass();
        file(route, str, new File(str2));
    }
}
