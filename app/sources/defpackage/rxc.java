package defpackage;

import java.io.File;
import kotlin.io.AccessDeniedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rxc extends oxc {
    public boolean b;
    public File[] c;
    public int d;
    public final /* synthetic */ txc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rxc(txc txcVar, File file) {
        super(file);
        file.getClass();
        this.e = txcVar;
    }

    @Override // defpackage.uxc
    public final File a() {
        Function2 function2;
        vxc vxcVar = this.e.e;
        boolean z = this.b;
        File file = this.a;
        if (z) {
            File[] fileArr = this.c;
            if (fileArr == null || this.d < fileArr.length) {
                if (fileArr == null) {
                    File[] fileArrListFiles = file.listFiles();
                    this.c = fileArrListFiles;
                    if (fileArrListFiles == null && (function2 = vxcVar.e) != null) {
                        File file2 = this.a;
                        function2.invoke(file2, new AccessDeniedException(file2, null, "Cannot list files in a directory", 2, null));
                    }
                    fileArr = this.c;
                    if (fileArr == null || fileArr.length == 0) {
                        Function1 function1 = vxcVar.d;
                        if (function1 != null) {
                            function1.invoke(file);
                        }
                    }
                }
                fileArr.getClass();
                int i = this.d;
                this.d = i + 1;
                return fileArr[i];
            }
            Function1 function3 = vxcVar.d;
            if (function3 != null) {
                function3.invoke(file);
                return null;
            }
        } else {
            Function1 function4 = vxcVar.c;
            if (function4 == null || ((Boolean) function4.invoke(file)).booleanValue()) {
                this.b = true;
                return file;
            }
        }
        return null;
    }
}
