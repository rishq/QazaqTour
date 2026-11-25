package ch.qos.logback.core.rolling.helper;

import ch.qos.logback.core.rolling.RolloverFailure;
import defpackage.i1f;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes2.dex */
public class FileStoreUtil {
    static final String FILES_CLASS_STR = "java.nio.file.Files";
    static final String PATH_CLASS_STR = "java.nio.file.Path";

    public static boolean areOnSameFileStore(File file, File file2) throws RolloverFailure {
        if (!file.exists()) {
            i1f.w("File [", file, "] does not exist.");
            return false;
        }
        if (!file2.exists()) {
            i1f.w("File [", file2, "] does not exist.");
            return false;
        }
        try {
            Class<?> cls = Class.forName(FILES_CLASS_STR);
            Method method = File.class.getMethod("toPath", null);
            Method method2 = cls.getMethod("getFileStore", Path.class);
            return method2.invoke(null, method.invoke(file, null)).equals(method2.invoke(null, method.invoke(file2, null)));
        } catch (Exception e) {
            throw new RolloverFailure("Failed to check file store equality for [" + file + "] and [" + file2 + "]", e);
        }
    }
}
