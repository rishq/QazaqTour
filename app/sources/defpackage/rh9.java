package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rh9 {
    public final String a;
    public final long[] b;
    public final ArrayList c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public oh9 g;
    public int h;
    public long i;
    public final /* synthetic */ yh9 j;

    public rh9(yh9 yh9Var, String str) {
        str.getClass();
        this.j = yh9Var;
        this.a = str;
        yh9Var.getClass();
        this.b = new long[2];
        this.c = new ArrayList();
        this.d = new ArrayList();
        StringBuilder sbT = d6e.t(str, CoreConstants.DOT);
        int length = sbT.length();
        for (int i = 0; i < 2; i++) {
            sbT.append(i);
            this.c.add(new File(this.j.b, sbT.toString()));
            sbT.append(DiskFileUpload.postfix);
            this.d.add(new File(this.j.b, sbT.toString()));
            sbT.setLength(length);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [d82] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final th9 a() {
        byte[] bArr = ua20.a;
        if (!this.e) {
            return null;
        }
        yh9 yh9Var = this.j;
        if (!yh9Var.l && (this.g != null || this.f)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = (long[]) this.b.clone();
        for (int i = 0; i < 2; i++) {
            try {
                File file = (File) this.c.get(i);
                file.getClass();
                ?? A = t3o.a(file);
                if (!yh9Var.l) {
                    this.h++;
                    A = new ph9(A, yh9Var, this);
                }
                arrayList.add(A);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ua20.d((tsw) it.next());
                }
                try {
                    yh9Var.q(this);
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }
        return new th9(this.j, this.a, this.i, arrayList, jArr);
    }
}
