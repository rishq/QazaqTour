package defpackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f43 implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ i60 c;
    public final /* synthetic */ String d;

    public /* synthetic */ f43(i60 i60Var, String str) {
        this.c = i60Var;
        this.d = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        byte b = this.b;
        String str = this.d;
        i60 i60Var = this.c;
        switch (b) {
            case 0:
                File file = (File) obj;
                file.getClass();
                String strH = oie.H(str);
                File file2 = new File(file, u.k(strH, "_", (String) i60Var.h, "_", ((n030) i60Var.g).k() == vok.Metric ? "metric" : "imperial"));
                String absolutePath = file2.getAbsolutePath();
                if (file2.exists()) {
                    return qgn.u(absolutePath);
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(file, strH)), Charsets.UTF_8), 8192);
                try {
                    String strA = doy.a(bufferedReader);
                    bufferedReader.close();
                    String strL = i60Var.l(strA);
                    FileWriter fileWriter = new FileWriter(file2);
                    try {
                        fileWriter.write(strL);
                        fileWriter.flush();
                        Unit unit = Unit.a;
                        fileWriter.close();
                        return qgn.u(absolutePath);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(fileWriter, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        vbh.o(bufferedReader, th3);
                        throw th4;
                    }
                }
            default:
                String str2 = (String) obj;
                str2.getClass();
                return new bfw(new tew(((tuc) i60Var.f).K(), new m00(new uf(str, str2, (byte) 1), (byte) 2), (byte) 0), new pe(new uk(str2, (byte) 7), (byte) 14), (byte) 1);
        }
    }

    public /* synthetic */ f43(String str, i60 i60Var) {
        this.d = str;
        this.c = i60Var;
    }
}
