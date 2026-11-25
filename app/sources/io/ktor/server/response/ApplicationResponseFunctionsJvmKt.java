package io.ktor.server.response;

import ch.qos.logback.core.joran.action.Action;
import defpackage.ceh;
import defpackage.fgh;
import defpackage.tos;
import defpackage.vo6;
import defpackage.wd1;
import io.ktor.http.ContentType;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.OutputStreamContent;
import io.ktor.http.content.WriterContent;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.http.content.LocalFileContent;
import io.ktor.server.http.content.LocalFileContentKt;
import io.ktor.server.http.content.LocalPathContent;
import io.ktor.util.reflect.TypeInfo;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.OutputStream;
import java.io.Writer;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\u001aU\u0010\f\u001a\u00020\b*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\nH\u0086@¢\u0006\u0004\b\f\u0010\r\u001aU\u0010\u0010\u001a\u00020\b*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032'\u0010\u000f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\nH\u0086@¢\u0006\u0004\b\u0010\u0010\r\u001a?\u0010\u0018\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u0015¢\u0006\u0002\b\nH\u0086@¢\u0006\u0004\b\u0018\u0010\u0019\u001a?\u0010\u001c\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u0015¢\u0006\u0002\b\nH\u0086@¢\u0006\u0004\b\u001c\u0010\u001d\u001a7\u0010\u0018\u001a\u00020\b*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00112\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u0015¢\u0006\u0002\b\nH\u0086@¢\u0006\u0004\b\u0018\u0010\u001f\u001a7\u0010\u001c\u001a\u00020\b*\u00020\u00002\u0006\u0010 \u001a\u00020\u001a2\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u0015¢\u0006\u0002\b\nH\u0086@¢\u0006\u0004\b\u001c\u0010!\u001aa\u0010\f\u001a\u00020\b*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\nH\u0086@¢\u0006\u0004\b\f\u0010$\u001aa\u0010\u0010\u001a\u00020\b*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2'\u0010\u000f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\nH\u0086@¢\u0006\u0004\b\u0010\u0010$¨\u0006%"}, d2 = {"Lio/ktor/server/application/ApplicationCall;", "Lio/ktor/http/ContentType;", "contentType", "Lio/ktor/http/HttpStatusCode;", "status", "Lkotlin/Function2;", "Ljava/io/Writer;", "Lkotlin/coroutines/Continuation;", "", "", "Lr5c;", "writer", "respondTextWriter", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/http/ContentType;Lio/ktor/http/HttpStatusCode;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/OutputStream;", "producer", "respondOutputStream", "Ljava/io/File;", "baseDir", "", "fileName", "Lkotlin/Function1;", "Lio/ktor/http/content/OutgoingContent;", "configure", "respondFile", "(Lio/ktor/server/application/ApplicationCall;Ljava/io/File;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/nio/file/Path;", "relativePath", "respondPath", "(Lio/ktor/server/application/ApplicationCall;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Action.FILE_ATTRIBUTE, "(Lio/ktor/server/application/ApplicationCall;Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "path", "(Lio/ktor/server/application/ApplicationCall;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "contentLength", "(Lio/ktor/server/application/ApplicationCall;Lio/ktor/http/ContentType;Lio/ktor/http/HttpStatusCode;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ApplicationResponseFunctionsJvmKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object respondFile(ApplicationCall applicationCall, File file, Function1<? super OutgoingContent, Unit> function1, Continuation<? super Unit> continuation) {
        fgh fghVarB = null;
        LocalFileContent localFileContent = new LocalFileContent(file, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
        function1.invoke(localFileContent);
        ceh cehVarB = tos.a.b(LocalFileContent.class);
        try {
            fghVarB = tos.b(LocalFileContent.class);
        } catch (Throwable unused) {
        }
        Object objRespond = applicationCall.respond(localFileContent, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    public static /* synthetic */ Object respondFile$default(ApplicationCall applicationCall, File file, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new wd1((byte) 15);
        }
        return respondFile(applicationCall, file, str, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit respondFile$lambda$0(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit respondFile$lambda$2(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        return Unit.a;
    }

    public static final Object respondOutputStream(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Function2<? super OutputStream, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        fgh fghVarB;
        if (contentType == null) {
            contentType = ContentType.Application.INSTANCE.getOctetStream();
        }
        OutputStreamContent outputStreamContent = new OutputStreamContent(function2, contentType, httpStatusCode, null, 8, null);
        ceh cehVarB = tos.a.b(OutputStreamContent.class);
        try {
            fghVarB = tos.b(OutputStreamContent.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objRespond = applicationCall.respond(outputStreamContent, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    public static /* synthetic */ Object respondOutputStream$default(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Long l, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            contentType = null;
        }
        if ((i & 2) != 0) {
            httpStatusCode = null;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        return respondOutputStream(applicationCall, contentType, httpStatusCode, l, function2, continuation);
    }

    public static final Object respondPath(ApplicationCall applicationCall, Path path, Function1<? super OutgoingContent, Unit> function1, Continuation<? super Unit> continuation) {
        fgh fghVarB = null;
        LocalPathContent localPathContent = new LocalPathContent(path, null, 2, null);
        function1.invoke(localPathContent);
        ceh cehVarB = tos.a.b(LocalPathContent.class);
        try {
            fghVarB = tos.b(LocalPathContent.class);
        } catch (Throwable unused) {
        }
        Object objRespond = applicationCall.respond(localPathContent, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    public static /* synthetic */ Object respondPath$default(ApplicationCall applicationCall, Path path, Path path2, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new wd1(HttpConstants.CR);
        }
        return respondPath(applicationCall, path, path2, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit respondPath$lambda$1(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit respondPath$lambda$3(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        return Unit.a;
    }

    public static final Object respondTextWriter(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Function2<? super Writer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        fgh fghVarB;
        WriterContent writerContent = new WriterContent(function2, ApplicationResponseFunctionsKt.defaultTextContentType(applicationCall, contentType), httpStatusCode, null, 8, null);
        ceh cehVarB = tos.a.b(WriterContent.class);
        try {
            fghVarB = tos.b(WriterContent.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objRespond = applicationCall.respond(writerContent, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    public static /* synthetic */ Object respondTextWriter$default(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Long l, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            contentType = null;
        }
        if ((i & 2) != 0) {
            httpStatusCode = null;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        return respondTextWriter(applicationCall, contentType, httpStatusCode, l, function2, continuation);
    }

    public static /* synthetic */ Object respondFile$default(ApplicationCall applicationCall, File file, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new wd1((byte) 12);
        }
        return respondFile(applicationCall, file, function1, continuation);
    }

    public static /* synthetic */ Object respondPath$default(ApplicationCall applicationCall, Path path, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new wd1((byte) 14);
        }
        return respondPath(applicationCall, path, function1, continuation);
    }

    public static /* synthetic */ Object respondOutputStream$default(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            contentType = null;
        }
        if ((i & 2) != 0) {
            httpStatusCode = null;
        }
        return respondOutputStream(applicationCall, contentType, httpStatusCode, function2, continuation);
    }

    public static /* synthetic */ Object respondTextWriter$default(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            contentType = null;
        }
        if ((i & 2) != 0) {
            httpStatusCode = null;
        }
        return respondTextWriter(applicationCall, contentType, httpStatusCode, function2, continuation);
    }

    public static final Object respondFile(ApplicationCall applicationCall, File file, String str, Function1<? super OutgoingContent, Unit> function1, Continuation<? super Unit> continuation) {
        fgh fghVarB = null;
        LocalFileContent localFileContentLocalFileContent$default = LocalFileContentKt.LocalFileContent$default(file, str, (ContentType) null, 4, (Object) null);
        function1.invoke(localFileContentLocalFileContent$default);
        ceh cehVarB = tos.a.b(LocalFileContent.class);
        try {
            fghVarB = tos.b(LocalFileContent.class);
        } catch (Throwable unused) {
        }
        Object objRespond = applicationCall.respond(localFileContentLocalFileContent$default, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    public static final Object respondPath(ApplicationCall applicationCall, Path path, Path path2, Function1<? super OutgoingContent, Unit> function1, Continuation<? super Unit> continuation) {
        fgh fghVarB = null;
        LocalPathContent localPathContentLocalPathContent$default = LocalFileContentKt.LocalPathContent$default(path, path2, null, 4, null);
        function1.invoke(localPathContentLocalPathContent$default);
        ceh cehVarB = tos.a.b(LocalPathContent.class);
        try {
            fghVarB = tos.b(LocalPathContent.class);
        } catch (Throwable unused) {
        }
        Object objRespond = applicationCall.respond(localPathContentLocalPathContent$default, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    public static final Object respondTextWriter(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Long l, Function2<? super Writer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        fgh fghVarB;
        WriterContent writerContent = new WriterContent(function2, ApplicationResponseFunctionsKt.defaultTextContentType(applicationCall, contentType), httpStatusCode, l);
        ceh cehVarB = tos.a.b(WriterContent.class);
        try {
            fghVarB = tos.b(WriterContent.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objRespond = applicationCall.respond(writerContent, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }

    public static final Object respondOutputStream(ApplicationCall applicationCall, ContentType contentType, HttpStatusCode httpStatusCode, Long l, Function2<? super OutputStream, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        fgh fghVarB;
        if (contentType == null) {
            contentType = ContentType.Application.INSTANCE.getOctetStream();
        }
        OutputStreamContent outputStreamContent = new OutputStreamContent(function2, contentType, httpStatusCode, l);
        ceh cehVarB = tos.a.b(OutputStreamContent.class);
        try {
            fghVarB = tos.b(OutputStreamContent.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        Object objRespond = applicationCall.respond(outputStreamContent, new TypeInfo(cehVarB, fghVarB), continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }
}
