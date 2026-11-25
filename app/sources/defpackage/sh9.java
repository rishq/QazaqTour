package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sh9 {
    public final String a;
    public final long[] b = new long[2];
    public final ArrayList c = new ArrayList(2);
    public final ArrayList d = new ArrayList(2);
    public boolean e;
    public boolean f;
    public oh9 g;
    public int h;
    public final /* synthetic */ zh9 i;

    public sh9(zh9 zh9Var, String str) {
        this.i = zh9Var;
        this.a = str;
        StringBuilder sbT = d6e.t(str, CoreConstants.DOT);
        int length = sbT.length();
        for (int i = 0; i < 2; i++) {
            sbT.append(i);
            this.c.add(this.i.b.d(sbT.toString()));
            sbT.append(DiskFileUpload.postfix);
            this.d.add(this.i.b.d(sbT.toString()));
            sbT.setLength(length);
        }
    }

    public final uh9 a() {
        if (!this.e || this.g != null || this.f) {
            return null;
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            zh9 zh9Var = this.i;
            if (i >= size) {
                this.h++;
                return new uh9(zh9Var, this);
            }
            if (!zh9Var.q.h((oqp) arrayList.get(i))) {
                try {
                    zh9Var.m(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i++;
        }
    }
}
