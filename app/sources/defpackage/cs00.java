package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cs00 extends as00 {
    public final /* synthetic */ byte e;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.e) {
            case 0:
                int i = this.d;
                this.d = i + 2;
                return this.b[i];
            default:
                int i2 = this.d;
                this.d = i2 + 2;
                return this.b[i2 + 1];
        }
    }
}
