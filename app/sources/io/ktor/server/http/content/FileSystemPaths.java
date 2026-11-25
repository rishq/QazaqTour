package io.ktor.server.http.content;

import java.nio.file.FileSystem;
import java.nio.file.Path;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tJ+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004\"\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lio/ktor/server/http/content/FileSystemPaths;", "", "", "first", "", "more", "Ljava/nio/file/Path;", "getPath", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;", "Companion", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FileSystemPaths {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/server/http/content/FileSystemPaths$Companion;", "", "<init>", "()V", "Ljava/nio/file/FileSystem;", "Lio/ktor/server/http/content/FileSystemPaths;", "paths", "(Ljava/nio/file/FileSystem;)Lio/ktor/server/http/content/FileSystemPaths;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final FileSystemPaths paths(final FileSystem fileSystem) {
            fileSystem.getClass();
            return new FileSystemPaths() { // from class: io.ktor.server.http.content.FileSystemPaths$Companion$paths$1
                @Override // io.ktor.server.http.content.FileSystemPaths
                public Path getPath(String first, String... more) {
                    first.getClass();
                    more.getClass();
                    Path path = fileSystem.getPath(first, (String[]) Arrays.copyOf(more, more.length));
                    path.getClass();
                    return path;
                }
            };
        }
    }

    Path getPath(String first, String... more);
}
