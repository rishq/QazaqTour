package io.ktor.server.http.content;

import ch.qos.logback.core.CoreConstants;
import defpackage.k530;
import defpackage.njj;
import io.ktor.http.ContentType;
import io.ktor.http.FileContentTypeKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.Version;
import io.ktor.http.content.VersionsKt;
import io.ktor.util.cio.FileChannelsAtNioPathKt;
import io.ktor.utils.io.ByteReadChannel;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lio/ktor/server/http/content/LocalPathContent;", "Lio/ktor/http/content/OutgoingContent$ReadChannelContent;", "Ljava/nio/file/Path;", "path", "Lio/ktor/http/ContentType;", "contentType", "<init>", "(Ljava/nio/file/Path;Lio/ktor/http/ContentType;)V", "Lio/ktor/utils/io/ByteReadChannel;", "readFrom", "()Lio/ktor/utils/io/ByteReadChannel;", "Lnjj;", "range", "(Lnjj;)Lio/ktor/utils/io/ByteReadChannel;", "Ljava/nio/file/Path;", "getPath", "()Ljava/nio/file/Path;", "Lio/ktor/http/ContentType;", "getContentType", "()Lio/ktor/http/ContentType;", "", "getContentLength", "()Ljava/lang/Long;", "contentLength", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocalPathContent extends OutgoingContent.ReadChannelContent {
    private final ContentType contentType;
    private final Path path;

    public LocalPathContent(Path path, ContentType contentType) throws IOException {
        path.getClass();
        contentType.getClass();
        this.path = path;
        this.contentType = contentType;
        if (!Files.exists(path, new LinkOption[0])) {
            k530.e(path, "No such path ");
            throw null;
        }
        FileTime lastModifiedTime = Files.getLastModifiedTime(path, new LinkOption[0]);
        List<Version> versions = VersionsKt.getVersions(this);
        lastModifiedTime.getClass();
        VersionsKt.setVersions(this, CollectionsKt.t0(versions, LastModifiedJavaTimeKt.LastModifiedVersion(lastModifiedTime)));
    }

    @Override // io.ktor.http.content.OutgoingContent
    public Long getContentLength() {
        return Long.valueOf(Files.size(this.path));
    }

    @Override // io.ktor.http.content.OutgoingContent
    public ContentType getContentType() {
        return this.contentType;
    }

    public final Path getPath() {
        return this.path;
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    public ByteReadChannel readFrom(njj range) {
        range.getClass();
        return FileChannelsAtNioPathKt.readChannel$default(this.path, range.b, range.c, null, 4, null);
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    public ByteReadChannel readFrom() {
        return FileChannelsAtNioPathKt.readChannel$default(this.path, 0L, 0L, null, 7, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LocalPathContent(Path path, ContentType contentType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String string;
        if ((i & 2) != 0) {
            ContentType.Companion companion = ContentType.INSTANCE;
            path.getClass();
            Path fileName = path.getFileName();
            String strK0 = "";
            if (fileName != null && (string = fileName.toString()) != null) {
                strK0 = StringsKt.k0(CoreConstants.DOT, string, "");
            }
            contentType = FileContentTypeKt.defaultForFileExtension(companion, strK0);
        }
        this(path, contentType);
    }
}
