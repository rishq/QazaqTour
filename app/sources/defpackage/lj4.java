package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.net.URI;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lj4 {
    public final ofy a;

    public lj4(ofy ofyVar, byte b) {
        ofyVar.getClass();
        switch (b) {
            case 1:
                this.a = ofyVar;
                break;
            case 2:
                this.a = ofyVar;
                break;
            default:
                this.a = ofyVar;
                break;
        }
    }

    public void a(URI uri, Context context, Function1 function1) {
        uri.getClass();
        context.getClass();
        File file = new File(uri);
        if (!file.exists()) {
            tfj.h(this.a.a(), "GetUriFromFileProviderUseCase", rr4.l("Couldn't find file at uri: ", uri.getPath()), null, null, null, 28);
            return;
        }
        Uri uriC = FileProvider.c(context, context.getPackageName() + ".provider", file);
        if (uriC != null) {
            function1.invoke(uriC);
        }
    }
}
