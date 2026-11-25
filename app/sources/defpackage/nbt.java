package defpackage;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nbt extends Reader {
    public final ym3 b;
    public final Charset c;
    public boolean d;
    public InputStreamReader e;

    public nbt(ym3 ym3Var, Charset charset) {
        ym3Var.getClass();
        charset.getClass();
        this.b = ym3Var;
        this.c = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Unit unit;
        this.d = true;
        InputStreamReader inputStreamReader = this.e;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.b.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i, int i2) throws IOException {
        cArr.getClass();
        if (this.d) {
            k530.n("Stream closed");
            return 0;
        }
        InputStreamReader inputStreamReader = this.e;
        if (inputStreamReader == null) {
            ym3 ym3Var = this.b;
            inputStreamReader = new InputStreamReader(ym3Var.j1(), ua20.s(ym3Var, this.c));
            this.e = inputStreamReader;
        }
        return inputStreamReader.read(cArr, i, i2);
    }
}
