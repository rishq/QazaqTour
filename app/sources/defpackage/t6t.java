package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t6t {
    public static final s6t Companion = new s6t();

    public static final t6t create(byte[] bArr) {
        s6t s6tVar = Companion;
        s6tVar.getClass();
        bArr.getClass();
        return s6t.c(s6tVar, bArr, null, 0, 7);
    }

    public long contentLength() {
        return -1L;
    }

    public usk contentType() {
        return iud.c;
    }

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return this instanceof g3o;
    }

    public abstract void writeTo(xm3 xm3Var);

    @v39
    public static final t6t create(usk uskVar, String str) {
        Companion.getClass();
        str.getClass();
        return s6t.b(str, uskVar);
    }

    @v39
    public static final t6t create(usk uskVar, byte[] bArr) {
        Companion.getClass();
        bArr.getClass();
        return s6t.a(uskVar, bArr, 0, bArr.length);
    }

    @v39
    public static final t6t create(usk uskVar, byte[] bArr, int i) {
        Companion.getClass();
        bArr.getClass();
        return s6t.a(uskVar, bArr, i, bArr.length);
    }

    public static final t6t create(String str, usk uskVar) {
        Companion.getClass();
        return s6t.b(str, uskVar);
    }

    @v39
    public static final t6t create(usk uskVar, cs3 cs3Var) {
        Companion.getClass();
        cs3Var.getClass();
        return new q6t(uskVar, cs3Var);
    }

    public static final t6t create(byte[] bArr, usk uskVar) {
        s6t s6tVar = Companion;
        s6tVar.getClass();
        bArr.getClass();
        return s6t.c(s6tVar, bArr, uskVar, 0, 6);
    }

    public static final t6t create(byte[] bArr, usk uskVar, int i) {
        s6t s6tVar = Companion;
        s6tVar.getClass();
        bArr.getClass();
        return s6t.c(s6tVar, bArr, uskVar, i, 4);
    }

    public static final t6t create(byte[] bArr, usk uskVar, int i, int i2) {
        Companion.getClass();
        return s6t.a(uskVar, bArr, i, i2);
    }

    public static final t6t create(cs3 cs3Var, usk uskVar) {
        Companion.getClass();
        cs3Var.getClass();
        return new q6t(uskVar, cs3Var);
    }

    @v39
    public static final t6t create(usk uskVar, File file) {
        Companion.getClass();
        file.getClass();
        return new p6t(uskVar, file);
    }

    public static final t6t create(File file, usk uskVar) {
        Companion.getClass();
        file.getClass();
        return new p6t(uskVar, file);
    }

    @v39
    public static final t6t create(usk uskVar, byte[] bArr, int i, int i2) {
        Companion.getClass();
        bArr.getClass();
        return s6t.a(uskVar, bArr, i, i2);
    }
}
