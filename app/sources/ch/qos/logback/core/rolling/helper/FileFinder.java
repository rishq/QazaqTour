package ch.qos.logback.core.rolling.helper;

import android.text.TextUtils;
import defpackage.d6e;
import defpackage.u;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class FileFinder {
    private static final String PATTERN_SEPARATOR = "/";
    private static final String REGEX_MARKER_END = "(?:\uffff)?";
    private static final String REGEX_MARKER_START = "(?:\ufffe)?";
    private FileProvider fileProvider;

    public FileFinder(FileProvider fileProvider) {
        this.fileProvider = fileProvider;
    }

    private void findDirs(List<File> list, List<PathPart> list2, int i, List<File> list3) {
        if (i >= list2.size() - 1) {
            return;
        }
        PathPart pathPart = list2.get(i);
        for (File file : list) {
            if (this.fileProvider.isDirectory(file) && pathPart.matches(file)) {
                list3.add(file);
                findDirs(Arrays.asList(this.fileProvider.listFiles(file, null)), list2, i + 1, list3);
            }
        }
    }

    private List<File> findFiles(List<File> list, List<PathPart> list2, int i) {
        ArrayList arrayList = new ArrayList();
        PathPart pathPart = list2.get(i);
        if (i >= list2.size() - 1) {
            for (File file : list) {
                if (pathPart.matches(file)) {
                    arrayList.add(file);
                }
            }
        } else {
            for (File file2 : list) {
                if (this.fileProvider.isDirectory(file2) && pathPart.matches(file2)) {
                    arrayList.addAll(findFiles(Arrays.asList(this.fileProvider.listFiles(file2, null)), list2, i + 1));
                }
            }
        }
        return arrayList;
    }

    public static String regexEscapePath(String str) {
        if (!str.contains(PATTERN_SEPARATOR)) {
            return d6e.B(REGEX_MARKER_START, str, REGEX_MARKER_END);
        }
        String[] strArrSplit = str.split(PATTERN_SEPARATOR);
        for (int i = 0; i < strArrSplit.length; i++) {
            if (strArrSplit[i].length() > 0) {
                strArrSplit[i] = u.p(new StringBuilder(REGEX_MARKER_START), strArrSplit[i], REGEX_MARKER_END);
            }
        }
        return TextUtils.join(PATTERN_SEPARATOR, strArrSplit);
    }

    private List<String> toAbsolutePaths(List<File> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getAbsolutePath());
        }
        return arrayList;
    }

    public static String unescapePath(String str) {
        return str.replace(REGEX_MARKER_START, "").replace(REGEX_MARKER_END, "");
    }

    public List<PathPart> splitPath(String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : str.split(PATTERN_SEPARATOR)) {
            boolean z = str2.contains(REGEX_MARKER_START) && str2.contains(REGEX_MARKER_END);
            String strReplace = str2.replace(REGEX_MARKER_START, "").replace(REGEX_MARKER_END, "");
            if (z) {
                if (!arrayList2.isEmpty()) {
                    arrayList.add(new LiteralPathPart(TextUtils.join(File.separator, arrayList2)));
                    arrayList2.clear();
                }
                arrayList.add(new RegexPathPart(strReplace));
            } else {
                arrayList2.add(strReplace);
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(new LiteralPathPart(TextUtils.join(File.separator, arrayList2)));
        }
        return arrayList;
    }

    public List<String> findDirs(String str) {
        List<PathPart> listSplitPath = splitPath(str);
        PathPart pathPart = listSplitPath.get(0);
        ArrayList arrayList = new ArrayList();
        findDirs(pathPart.listFiles(this.fileProvider), listSplitPath, 1, arrayList);
        return toAbsolutePaths(arrayList);
    }

    public List<String> findFiles(String str) {
        List<PathPart> listSplitPath = splitPath(str);
        return toAbsolutePaths(findFiles(listSplitPath.get(0).listFiles(this.fileProvider), listSplitPath, 1));
    }
}
