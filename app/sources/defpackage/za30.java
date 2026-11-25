package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class za30 {
    public static final List c = iz4.j("DateTimeOriginal", "DateTime", "DateTimeDigitized", "OffsetTimeOriginal", "OffsetTime", "OffsetTimeDigitized");
    public final pu10 a = new pu10(24);
    public final vo5 b;

    public za30(vo5 vo5Var) {
        this.b = vo5Var;
    }

    public final ml6 a(File file, Double d, Double d2) throws Throwable {
        Map mapL;
        pu10 pu10Var = this.a;
        try {
            k1b k1bVar = (k1b) pu10Var.invoke(file);
            List<String> list = c;
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                String strE = k1bVar.e(str);
                Pair pair = strE != null ? new Pair(str, strE) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            mapL = sjk.l(arrayList);
        } catch (IOException e) {
            y.b("WriteExifLocationUseCase", "Failed to read EXIF attributes: " + file.getAbsolutePath(), e);
            mapL = aaa.b;
            mapL.getClass();
        }
        File fileH = this.b.h(file, null, 7680, 4320);
        if (fileH == null) {
            y.e("WriteExifLocationUseCase", "file failed to compress");
            return new qm5(file);
        }
        y.e("WriteExifLocationUseCase", "compressed file: " + fileH + " of length " + fileH.length());
        try {
            k1b k1bVar2 = (k1b) pu10Var.invoke(fileH);
            for (Map.Entry entry : mapL.entrySet()) {
                k1bVar2.K((String) entry.getKey(), (String) entry.getValue());
            }
            if (d != null && d2 != null) {
                k1bVar2.M(d.doubleValue(), d2.doubleValue());
            }
            k1bVar2.F();
        } catch (IOException e2) {
            y.b("WriteExifLocationUseCase", "Failed to restore EXIF attributes: " + fileH.getAbsolutePath(), e2);
        }
        return new pm5(fileH);
    }
}
