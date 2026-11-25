package defpackage;

import android.content.Context;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class koe {
    public final Context a;

    public koe(Context context) {
        this.a = context;
    }

    public static Serializable b(koe koeVar, nhy nhyVar) {
        joe joeVar = joe.Png;
        koeVar.getClass();
        nhyVar.getClass();
        joeVar.getClass();
        String str = koeVar.a.getFilesDir() + "/dem/12/" + nhyVar.a + "/";
        String str2 = nhyVar.b + "." + joeVar.getValue();
        try {
            ect ectVar = gct.c;
            Files.createDirectories(Paths.get(str, new String[0]), new FileAttribute[0]);
            return str + "/" + str2;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public final Serializable a(List list, joe joeVar) {
        list.getClass();
        joeVar.getClass();
        String str = this.a.getFilesDir() + "/dem";
        nhy nhyVar = (nhy) CollectionsKt.U(list);
        nhy nhyVar2 = (nhy) CollectionsKt.d0(list);
        nhyVar.getClass();
        int i = nhyVar.b;
        int i2 = nhyVar.a;
        nhyVar2.getClass();
        int i3 = nhyVar2.b;
        int i4 = nhyVar2.a;
        String value = joeVar.getValue();
        StringBuilder sbS = d6e.s(i, i2, "12_", "_", "__12_");
        h18.o(i3, i4, "_", ".", sbS);
        sbS.append(value);
        String string = sbS.toString();
        try {
            ect ectVar = gct.c;
            Files.createDirectories(Paths.get(str, new String[0]), new FileAttribute[0]);
            return str + "/" + string;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
