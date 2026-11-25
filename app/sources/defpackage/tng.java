package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tng implements w88 {
    public final lwh a;

    public tng(lwh lwhVar) {
        this.a = lwhVar;
    }

    @Override // defpackage.w88
    public final Class a() {
        return InputStream.class;
    }

    @Override // defpackage.w88
    public final x88 b(Object obj) {
        return new mpd((InputStream) obj, this.a);
    }
}
