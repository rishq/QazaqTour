package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class va7 {
    public final Context a;
    public final ofy b;
    public final io6 c;
    public final t9h d;

    public va7(Context context, ofy ofyVar, io6 io6Var) {
        ofyVar.getClass();
        io6Var.getClass();
        this.a = context;
        this.b = ofyVar;
        this.c = io6Var;
        this.d = al6.L(u8h.d, new ys6((byte) 14));
    }

    public final File a(String str) {
        File file = new File(this.a.getNoBackupFilesDir(), "customRouteDraft");
        if (file.exists() || file.mkdirs()) {
            return new File(file, d6e.B("draft_", str, ".bin"));
        }
        tfj.k(this.b.a(), "CustomRouteDraftFileDataSource", rr4.l("Failed to create draft directory: ", file.getAbsolutePath()), null, null, null, 28);
        return null;
    }
}
