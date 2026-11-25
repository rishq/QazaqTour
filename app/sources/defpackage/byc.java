package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FileAlreadyExistsException;
import kotlin.io.FileSystemException;
import kotlin.io.FileWalkDirection;
import kotlin.io.NoSuchFileException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class byc extends ayc {
    public static void g(File file, File file2) throws IOException {
        file2.getClass();
        if (!file.exists()) {
            throw new NoSuchFileException(file, null, "The source file doesn't exist.", 2, null);
        }
        if (file2.exists() && !file2.delete()) {
            throw new FileAlreadyExistsException(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new FileSystemException(k4q.u(file, file2, "Failed to create target directory."));
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                jq6.u(fileInputStream, fileOutputStream);
                Unit unit = Unit.a;
                fileOutputStream.close();
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                vbh.o(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static boolean h(File file) {
        file.getClass();
        txc txcVar = new txc(ayc.f(file, FileWalkDirection.BOTTOM_UP));
        while (true) {
            boolean z = true;
            while (txcVar.hasNext()) {
                File file2 = (File) txcVar.next();
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                    }
                }
                z = false;
            }
            return z;
        }
    }

    public static String i(File file) {
        file.getClass();
        String name = file.getName();
        name.getClass();
        return StringsKt.k0(CoreConstants.DOT, name, "");
    }

    public static String j(File file) {
        file.getClass();
        String name = file.getName();
        name.getClass();
        int iV = StringsKt.V(name, ".", 0, 6);
        return iV == -1 ? name : name.substring(0, iV);
    }

    public static File k(File file) {
        file.getClass();
        wwc wwcVarB = yxc.b(file);
        File fileA = wwcVarB.a();
        List<File> listB = wwcVarB.b();
        ArrayList arrayList = new ArrayList(listB.size());
        for (File file2 : listB) {
            String name = file2.getName();
            if (Intrinsics.f(name, ".")) {
                Unit unit = Unit.a;
            } else if (!Intrinsics.f(name, CallerDataConverter.DEFAULT_RANGE_DELIMITER)) {
                arrayList.add(file2);
            } else if (arrayList.isEmpty() || Intrinsics.f(((File) CollectionsKt.d0(arrayList)).getName(), CallerDataConverter.DEFAULT_RANGE_DELIMITER)) {
                arrayList.add(file2);
            }
        }
        String str = File.separator;
        str.getClass();
        return l(fileA, new File(CollectionsKt.b0(arrayList, str, null, null, null, 62)));
    }

    public static File l(File file, File file2) {
        file.getClass();
        file2.getClass();
        String path = file2.getPath();
        path.getClass();
        if (yxc.a(path) > 0) {
            return file2;
        }
        String string = file.toString();
        string.getClass();
        if (string.length() != 0) {
            char c = File.separatorChar;
            if (!StringsKt.N(string, c)) {
                return new File(string + c + file2);
            }
        }
        return new File(rr4.i(file2, string));
    }
}
