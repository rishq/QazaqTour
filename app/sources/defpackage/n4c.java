package defpackage;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n4c {
    public final n030 a;
    public final ofy b;

    public n4c(n030 n030Var, ofy ofyVar) {
        ofyVar.getClass();
        this.a = n030Var;
        this.b = ofyVar;
    }

    public final void a() {
        ofy ofyVar = this.b;
        Object fctVar = null;
        tfj.c(ofyVar.a(), "ExportRoutesCleanupUseCase", "Removing app cache exported route files", null, 12);
        try {
            ect ectVar = gct.c;
            File fileD = this.a.d();
            if (fileD != null) {
                File[] fileArrListFiles = fileD.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        String path = file.getPath();
                        path.getClass();
                        Path path2 = Paths.get(path, new String[0]);
                        path2.getClass();
                        Files.delete(path2);
                    }
                }
                tfj.c(ofyVar.a(), "ExportRoutesCleanupUseCase", "Route export files cleaned successfully", null, 12);
                fctVar = Unit.a;
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.h(ofyVar.a(), "ExportRoutesCleanupUseCase", "Problem while cleaning route export files", thB, null, null, 24);
        }
    }
}
