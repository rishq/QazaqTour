package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class xu60 extends pp60 {
    public static final WeakReference f = new WeakReference(null);
    public WeakReference e;

    public xu60(byte[] bArr) {
        super(bArr);
        this.e = f;
    }

    public abstract byte[] a4();

    @Override // defpackage.pp60
    public final byte[] n3() {
        byte[] bArrA4;
        synchronized (this) {
            try {
                bArrA4 = (byte[]) this.e.get();
                if (bArrA4 == null) {
                    bArrA4 = a4();
                    this.e = new WeakReference(bArrA4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrA4;
    }
}
