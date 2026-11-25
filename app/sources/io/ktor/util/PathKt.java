package io.ktor.util;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import defpackage.byc;
import defpackage.k530;
import defpackage.rr4;
import defpackage.sdx;
import defpackage.wwc;
import defpackage.yxc;
import java.io.File;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\u0006\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u0013\u0010\f\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\u0006¨\u0006\u0013"}, d2 = {"Ljava/io/File;", "", "relativePath", "combineSafe", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "normalizeAndRelativize", "(Ljava/io/File;)Ljava/io/File;", "dir", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "notRooted", "path", "", "dropLeadingTopDirs", "(Ljava/lang/String;)I", "", "", "isPathSeparator", "(C)Z", "isPathSeparatorOrDot", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PathKt {
    private static final File combineSafe(File file, File file2) {
        File fileNormalizeAndRelativize = normalizeAndRelativize(file2);
        fileNormalizeAndRelativize.getClass();
        File file3 = new File(CallerDataConverter.DEFAULT_RANGE_DELIMITER);
        wwc wwcVarB = yxc.b(fileNormalizeAndRelativize);
        List list = wwcVarB.b;
        wwc wwcVarB2 = yxc.b(file3);
        List list2 = wwcVarB2.b;
        boolean zEquals = wwcVarB.a.equals(wwcVarB2.a);
        boolean zEquals2 = false;
        if (zEquals && list.size() >= list2.size()) {
            zEquals2 = list.subList(0, list2.size()).equals(list2);
        }
        if (zEquals2) {
            k530.l(rr4.i(file2, "Bad relative path "));
            return null;
        }
        if (!fileNormalizeAndRelativize.isAbsolute()) {
            return new File(file, fileNormalizeAndRelativize.getPath());
        }
        k530.d(rr4.i(file2, "Bad relative path "));
        return null;
    }

    public static final int dropLeadingTopDirs(String str) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        while (i <= length) {
            char cCharAt = str.charAt(i);
            if (!isPathSeparator(cCharAt)) {
                if (cCharAt != '.') {
                    break;
                }
                if (i == length) {
                    return i + 1;
                }
                char cCharAt2 = str.charAt(i + 1);
                int i2 = 2;
                if (!isPathSeparator(cCharAt2)) {
                    if (cCharAt2 == '.') {
                        int i3 = i + 2;
                        if (i3 != str.length()) {
                            if (!isPathSeparator(str.charAt(i3))) {
                                break;
                            }
                            i2 = 3;
                        }
                    } else {
                        break;
                    }
                }
                i += i2;
            } else {
                i++;
            }
        }
        return i;
    }

    private static final boolean isPathSeparator(char c) {
        return c == '\\' || c == '/';
    }

    private static final boolean isPathSeparatorOrDot(char c) {
        return c == '.' || isPathSeparator(c);
    }

    public static final File normalizeAndRelativize(File file) {
        file.getClass();
        return dropLeadingTopDirs(notRooted(byc.k(file)));
    }

    private static final File notRooted(File file) {
        String strSubstring;
        file.getClass();
        String path = file.getPath();
        path.getClass();
        if (yxc.a(path) <= 0) {
            return file;
        }
        File file2 = file;
        while (true) {
            File parentFile = file2.getParentFile();
            if (parentFile == null) {
                break;
            }
            file2 = parentFile;
        }
        String path2 = file.getPath();
        path2.getClass();
        String strE = sdx.E(file2.getName().length(), path2);
        int length = strE.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strE.charAt(i);
            if (cCharAt != '\\' && cCharAt != '/') {
                strSubstring = strE.substring(i);
                return new File(strSubstring);
            }
        }
        strSubstring = "";
        return new File(strSubstring);
    }

    private static final File dropLeadingTopDirs(File file) {
        String path = file.getPath();
        if (path == null) {
            path = "";
        }
        int iDropLeadingTopDirs = dropLeadingTopDirs(path);
        if (iDropLeadingTopDirs == 0) {
            return file;
        }
        if (iDropLeadingTopDirs >= file.getPath().length()) {
            return new File(".");
        }
        String path2 = file.getPath();
        path2.getClass();
        return new File(path2.substring(iDropLeadingTopDirs));
    }

    public static final File combineSafe(File file, String str) {
        file.getClass();
        str.getClass();
        return combineSafe(file, new File(str));
    }
}
