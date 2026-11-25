package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p6t extends t6t {
    public final /* synthetic */ byte a = 1;
    public final usk b;
    public final Object c;

    public p6t(usk uskVar, Function0 function0) {
        function0.getClass();
        this.b = uskVar;
        this.c = function0;
    }

    @Override // defpackage.t6t
    public long contentLength() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((File) obj).length();
            case 1:
                return ((t6t) obj).contentLength();
            default:
                return super.contentLength();
        }
    }

    @Override // defpackage.t6t
    /* JADX INFO: renamed from: contentType */
    public final usk getContentType() {
        byte b = this.a;
        return this.b;
    }

    @Override // defpackage.t6t
    public final void writeTo(xm3 xm3Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                d82 d82VarA = t3o.a((File) obj);
                try {
                    xm3Var.f1(d82VarA);
                    d82VarA.close();
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(d82VarA, th);
                        throw th2;
                    }
                }
            case 1:
                ((t6t) obj).writeTo(xm3Var);
                return;
            default:
                Closeable closeable = (Closeable) ((Function0) obj).invoke();
                try {
                    jq6.u((InputStream) closeable, xm3Var.outputStream());
                    vbh.o(closeable, null);
                    return;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        vbh.o(closeable, th3);
                        throw th4;
                    }
                }
        }
    }

    public p6t(usk uskVar, File file) {
        this.b = uskVar;
        this.c = file;
    }

    public p6t(t6t t6tVar, usk uskVar) {
        this.c = t6tVar;
        this.b = uskVar;
    }
}
