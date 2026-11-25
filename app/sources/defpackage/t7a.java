package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t7a {
    public final Object a(InputStream inputStream, egh eghVar) throws IOException {
        eghVar.getClass();
        try {
            Object objD = k4q.D(c7a.a(), eghVar, inputStream);
            inputStream.close();
            return objD;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(inputStream, th);
                throw th2;
            }
        }
    }

    public final void b(Object obj, egh eghVar, OutputStream outputStream) throws IOException {
        try {
            k4q.H(c7a.a(), eghVar, obj, outputStream);
            Unit unit = Unit.a;
            outputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(outputStream, th);
                throw th2;
            }
        }
    }
}
