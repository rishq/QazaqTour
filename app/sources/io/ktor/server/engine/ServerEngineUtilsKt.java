package io.ktor.server.engine;

import defpackage.hw5;
import defpackage.nxc;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0005\"\u001a\u0010\u0001\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "WORKING_DIRECTORY_PATH", "Ljava/lang/String;", "getWORKING_DIRECTORY_PATH", "()Ljava/lang/String;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ServerEngineUtilsKt {
    private static final String WORKING_DIRECTORY_PATH;

    static {
        hw5 hw5Var = nxc.a;
        File file = new File(".");
        hw5Var.getClass();
        if (!file.exists()) {
            throw new FileNotFoundException(file.getAbsolutePath());
        }
        File canonicalFile = file.getCanonicalFile();
        canonicalFile.getClass();
        String string = canonicalFile.toString();
        string.getClass();
        WORKING_DIRECTORY_PATH = string;
    }

    public static final String getWORKING_DIRECTORY_PATH() {
        return WORKING_DIRECTORY_PATH;
    }
}
