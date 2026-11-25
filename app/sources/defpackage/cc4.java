package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cc4 implements wnx {
    public List b;

    public cc4() {
        this.b = Collections.EMPTY_LIST;
    }

    @Override // defpackage.wnx
    public int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // defpackage.wnx
    public List d(long j) {
        return j >= 0 ? this.b : Collections.EMPTY_LIST;
    }

    @Override // defpackage.wnx
    public long j(int i) {
        ln1.w(i == 0);
        return 0L;
    }

    @Override // defpackage.wnx
    public int k() {
        return 1;
    }

    public cc4(List list) {
        this.b = list;
    }
}
