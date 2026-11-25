package io.ktor.server.http.content;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import defpackage.dep;
import defpackage.k530;
import defpackage.kz4;
import defpackage.myh;
import defpackage.o0x;
import defpackage.qtw;
import defpackage.vlv;
import defpackage.wg3;
import defpackage.xvh;
import io.ktor.http.CodecsKt;
import io.ktor.http.ContentType;
import io.ktor.http.FileContentTypeKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.URIFileContent;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.plugins.BadRequestException;
import io.ktor.server.util.PathsKt;
import io.ktor.utils.io.InternalAPI;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aG\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000b\u001aS\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000f\u001a5\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u0001*\u00020\u0001H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"'\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lio/ktor/server/application/ApplicationCall;", "", "path", "resourcePackage", "Ljava/lang/ClassLoader;", "classLoader", "Lkotlin/Function1;", "Lio/ktor/http/ContentType;", "mimeResolve", "Lio/ktor/http/content/OutgoingContent$ReadChannelContent;", "resolveResource", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/String;Ljava/lang/String;Ljava/lang/ClassLoader;Lkotlin/jvm/functions/Function1;)Lio/ktor/http/content/OutgoingContent$ReadChannelContent;", "Lio/ktor/server/application/Application;", "Ljava/net/URL;", "Lkotlin/Pair;", "(Lio/ktor/server/application/Application;Ljava/lang/String;Ljava/lang/String;Ljava/lang/ClassLoader;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;", RtspHeaders.Values.URL, "resourceClasspathResource", "(Ljava/net/URL;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/ktor/http/content/OutgoingContent$ReadChannelContent;", "Ljava/io/File;", "findContainingJarFile", "(Ljava/lang/String;)Ljava/io/File;", "extension", "(Ljava/lang/String;)Ljava/lang/String;", "normalisedPath", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "resourceCache$delegate", "Lxvh;", "getResourceCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "resourceCache", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StaticContentResolutionKt {
    private static final xvh resourceCache$delegate = myh.b(new qtw(14));

    public static final String extension(String str) {
        str.getClass();
        int iIntValue = 0;
        int iU = StringsKt.U(str, '/', 0, 6);
        Integer numValueOf = Integer.valueOf(iU);
        if (iU == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            int iU2 = StringsKt.U(str, CoreConstants.ESCAPE_CHAR, 0, 6);
            Integer numValueOf2 = iU2 != -1 ? Integer.valueOf(iU2) : null;
            if (numValueOf2 != null) {
                iIntValue = numValueOf2.intValue();
            }
        }
        int iQ = StringsKt.Q(str, CoreConstants.DOT, iIntValue, 4);
        return iQ >= 0 ? str.substring(iQ) : "";
    }

    public static final File findContainingJarFile(String str) {
        str.getClass();
        if (!c.t(str, "jar:file:", false)) {
            k530.l("Only local jars are supported (jar:file:)");
            return null;
        }
        int iR = StringsKt.R(str, "!", 9, false, 4);
        if (iR != -1) {
            return new File(CodecsKt.decodeURLPart$default(str.substring(9, iR), 0, 0, null, 7, null));
        }
        wg3.l("Jar path requires !/ separator but it is: ".concat(str));
        return null;
    }

    private static final ConcurrentHashMap<String, URL> getResourceCache() {
        return (ConcurrentHashMap) resourceCache$delegate.getValue();
    }

    private static final String normalisedPath(String str, String str2) throws BadRequestException {
        List listB0 = StringsKt.b0(str2, new char[]{'/', CoreConstants.ESCAPE_CHAR});
        if (listB0.contains(CallerDataConverter.DEFAULT_RANGE_DELIMITER)) {
            throw new BadRequestException("Relative path should not contain path traversing characters: ".concat(str2), null, 2, null);
        }
        if (str == null) {
            str = "";
        }
        return CollectionsKt.b0(PathsKt.normalizePathComponents(CollectionsKt.s0(StringsKt.b0(str, new char[]{CoreConstants.DOT, '/', CoreConstants.ESCAPE_CHAR}), listB0)), "/", null, null, null, 62);
    }

    public static final Pair<URL, OutgoingContent.ReadChannelContent> resolveResource(Application application, String str, String str2, ClassLoader classLoader, Function1<? super URL, ContentType> function1) throws IOException, BadRequestException {
        Pair<URL, OutgoingContent.ReadChannelContent> pairResolveResource$lambda$5;
        Pair<URL, OutgoingContent.ReadChannelContent> pairResolveResource$lambda$6;
        application.getClass();
        str.getClass();
        classLoader.getClass();
        function1.getClass();
        if (!c.m(str, "/", false) && !c.m(str, "\\", false)) {
            String strNormalisedPath = normalisedPath(str2, str);
            String str3 = classLoader.hashCode() + '/' + strNormalisedPath;
            URL url = getResourceCache().get(str3);
            if (url != null && (pairResolveResource$lambda$6 = resolveResource$lambda$5(strNormalisedPath, function1, url)) != null) {
                return pairResolveResource$lambda$6;
            }
            Enumeration<URL> resources = classLoader.getResources(strNormalisedPath);
            resources.getClass();
            Iterator it = vlv.b(new kz4(resources)).iterator();
            do {
                if (!it.hasNext()) {
                    pairResolveResource$lambda$5 = null;
                    break;
                }
                pairResolveResource$lambda$5 = resolveResource$lambda$5(strNormalisedPath, function1, (URL) it.next());
            } while (pairResolveResource$lambda$5 == null);
            if (pairResolveResource$lambda$5 != null) {
                getResourceCache().put(str3, (URL) pairResolveResource$lambda$5.b);
                return pairResolveResource$lambda$5;
            }
        }
        return null;
    }

    public static /* synthetic */ OutgoingContent.ReadChannelContent resolveResource$default(ApplicationCall applicationCall, String str, String str2, ClassLoader classLoader, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            classLoader = applicationCall.getApplication().getEnvironment().getClassLoader();
        }
        if ((i & 8) != 0) {
            function1 = new o0x((byte) 16);
        }
        return resolveResource(applicationCall, str, str2, classLoader, (Function1<? super String, ContentType>) function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentType resolveResource$lambda$0(String str) {
        str.getClass();
        return FileContentTypeKt.defaultForFileExtension(ContentType.INSTANCE, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentType resolveResource$lambda$1(Function1 function1, URL url) {
        url.getClass();
        String path = url.getPath();
        path.getClass();
        return (ContentType) function1.invoke(extension(path));
    }

    private static final Pair resolveResource$lambda$5(String str, Function1 function1, URL url) {
        url.getClass();
        OutgoingContent.ReadChannelContent readChannelContentResourceClasspathResource = resourceClasspathResource(url, str, function1);
        if (readChannelContentResourceClasspathResource != null) {
            return new Pair(url, readChannelContentResourceClasspathResource);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap resourceCache_delegate$lambda$3() {
        return new ConcurrentHashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InternalAPI
    public static final OutgoingContent.ReadChannelContent resourceClasspathResource(URL url, String str, Function1<? super URL, ContentType> function1) {
        url.getClass();
        str.getClass();
        function1.getClass();
        String protocol = url.getProtocol();
        if (protocol == null) {
            return null;
        }
        switch (protocol.hashCode()) {
            case -341064690:
                if (!protocol.equals("resource")) {
                    return null;
                }
                break;
            case 104987:
                if (!protocol.equals("jar") || c.m(str, "/", false)) {
                    return null;
                }
                String string = url.toString();
                string.getClass();
                JarFileContent jarFileContent = new JarFileContent(findContainingJarFile(string), str, (ContentType) function1.invoke(url));
                if (jarFileContent.isFile()) {
                    return jarFileContent;
                }
                return null;
            case 105516:
                if (!protocol.equals("jrt")) {
                    return null;
                }
                break;
            case 3143036:
                if (!protocol.equals(Action.FILE_ATTRIBUTE)) {
                    return null;
                }
                String path = url.getPath();
                path.getClass();
                File file = new File(CodecsKt.decodeURLPart$default(path, 0, 0, null, 7, null));
                if (file.isFile()) {
                    return new LocalFileContent(file, (ContentType) function1.invoke(url));
                }
                return null;
            default:
                return null;
        }
        return new URIFileContent(url, (ContentType) function1.invoke(url));
    }

    public static /* synthetic */ Pair resolveResource$default(Application application, String str, String str2, ClassLoader classLoader, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            classLoader = application.getEnvironment().getClassLoader();
        }
        return resolveResource(application, str, str2, classLoader, (Function1<? super URL, ContentType>) function1);
    }

    public static final OutgoingContent.ReadChannelContent resolveResource(ApplicationCall applicationCall, String str, String str2, ClassLoader classLoader, Function1<? super String, ContentType> function1) throws IOException, BadRequestException {
        applicationCall.getClass();
        str.getClass();
        classLoader.getClass();
        function1.getClass();
        if (c.m(str, "/", false) || c.m(str, "\\", false)) {
            return null;
        }
        String strNormalisedPath = normalisedPath(str2, str);
        Enumeration<URL> resources = classLoader.getResources(strNormalisedPath);
        resources.getClass();
        for (URL url : vlv.b(new kz4(resources))) {
            url.getClass();
            OutgoingContent.ReadChannelContent readChannelContentResourceClasspathResource = resourceClasspathResource(url, strNormalisedPath, new dep(function1, (byte) 25));
            if (readChannelContentResourceClasspathResource != null) {
                return readChannelContentResourceClasspathResource;
            }
        }
        return null;
    }
}
